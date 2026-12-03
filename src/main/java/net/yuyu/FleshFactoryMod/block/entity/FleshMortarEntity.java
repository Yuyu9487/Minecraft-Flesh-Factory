package net.yuyu.FleshFactoryMod.block.entity;

import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.Tag;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.ContainerData;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.items.ItemStackHandler;
import net.yuyu.FleshFactoryMod.FleshFactoryMod;
import net.yuyu.FleshFactoryMod.entity.ModEntities;
import net.yuyu.FleshFactoryMod.entity.custom.FleshBombEntity;
import net.yuyu.FleshFactoryMod.item.ModItems;
import org.jetbrains.annotations.NotNull;
import org.joml.Vector2d;
import org.joml.Vector3d;

import java.util.List;

public class FleshMortarEntity extends FleshContainerEntity {
    private static final int AMMO_SLOT = 0;
    private int reloadTime = 0;
    private int reloadMaxTime = 100;
    private final float attackRange = 48f;
    private final int shootEnergyConsumption = 10;

    private final ContainerData data;

    private float renderOffset = (this.getBlockPos().getX() * 17.4f + this.getBlockPos().getY() * 27.2f + this.getBlockPos().getZ() * 13.7f) % 1000;

    public FleshMortarEntity(BlockPos pPos, BlockState pBlockState) {
        super(ModBlockEntities.FLESH_MORTAR_BE.get() , pPos, pBlockState);
        this.itemHandler = new ItemStackHandler(1){
            @Override
            protected int getStackLimit(int slot, @NotNull ItemStack stack) {
                return 1;
            }
        };

        this.data = new ContainerData() {
            @Override
            public int get(int pIndex) {
                return switch (pIndex) {
                    case 0 -> FleshMortarEntity.this.reloadTime;
                    case 1 -> FleshMortarEntity.this.reloadMaxTime;
                    default -> 0;
                };
            }

            @Override
            public void set(int pIndex, int pValue) {
                switch (pIndex){
                    case 0 -> FleshMortarEntity.this.reloadTime = pValue;
                    case 1 -> FleshMortarEntity.this.reloadMaxTime = pValue;
                }
            }

            @Override
            public int getCount() {
                return 2;
            }
        };
    }

    @Override
    protected void saveAdditional(CompoundTag nbt) {
        super.saveAdditional(nbt);
        if(nbt.contains(FleshFactoryMod.MOD_ID, Tag.TAG_COMPOUND)){
            nbt.getCompound(FleshFactoryMod.MOD_ID).putInt("reloadTime", reloadTime);;
        }
    }

    @Override
    public void load(CompoundTag nbt) {
        super.load(nbt);
        CompoundTag data = nbt.getCompound(FleshFactoryMod.MOD_ID);
        if(data.contains("reloadTime", Tag.TAG_INT)){
            reloadTime = data.getInt("reloadTime");
        }
    }

    public void serverTick(Level pLevel, BlockPos pPos, BlockState pState){
        if(reloadFinish() && hasAmmo() && hasEnergy()){
            shoot(pLevel, pPos);
            sendUpdate();
        }else if(!reloadFinish()){
            increaseReloadTime();
            sendUpdate();
        }
    }

    public static <T extends FleshMortarEntity> void tick(Level pLevel, BlockPos pPos, BlockState pState, T pEntity) {
        if(!pLevel.isClientSide()){
            pEntity.serverTick(pLevel, pPos, pState);
        }
    }

    private void shoot(Level pLevel, BlockPos pPos) {
        Entity target = findNearestTarget(pLevel, pPos);
        if(target != null){
            boolean shooted = shootProjectile(pLevel, pPos.getCenter(), target.position());
            if(shooted){
                resetReloadTime();
                reduceAmmo();
                changeEnergy(-this.shootEnergyConsumption);
            }
        }
    }

    private boolean shootProjectile(Level pLevel, Vec3 pos, Vec3 target){
        Vec3 shootPoint = pos.add(0, 1, 0);
        double dx = target.x - shootPoint.x;
        double dy = target.y - shootPoint.y;
        double dz = target.z - shootPoint.z;
        double d = Math.sqrt(dx * dx + dz * dz);
        double thetaRad = Math.atan2(dx, dz);
        double rotationY = Math.toDegrees(thetaRad);
        float velocity = (float)(Math.sqrt(0.009d*d*d/(d-dy)) + 0.0002d * d * Math.sqrt(d));
        rotationY = -rotationY;
        FleshBombEntity projectile = ModEntities.FLESH_BOMB.get().create(pLevel);
        projectile.setPos(shootPoint);
        projectile.shootFromRotation(projectile, -45f, (float)rotationY, 0f, velocity, 3.0f);
        pLevel.addFreshEntity(projectile);
        playSootSound(pLevel, pos);
        return true;
    }

    private void playSootSound(Level pLevel, Vec3 pPos){
        pLevel.playSound(null, pPos.x, pPos.y, pPos.z, SoundEvents.SLIME_ATTACK, SoundSource.BLOCKS, 1.0F, 1.0F);
        pLevel.playSound(null, pPos.x, pPos.y, pPos.z, SoundEvents.FIREWORK_ROCKET_LAUNCH, SoundSource.BLOCKS, 0.7F, 1.2F);
    }

    private Entity findNearestTarget(Level pLevel, BlockPos pPos) {
        List<Entity> entities = pLevel.getEntities(
                (Entity) null,
                new AABB(pPos.getX() + attackRange, pPos.getY() + attackRange, pPos.getZ() + attackRange,
                        pPos.getX() - attackRange, pPos.getY() - attackRange, pPos.getZ() - attackRange),
                EntitySelector.LIVING_ENTITY_STILL_ALIVE);
        if(entities.isEmpty()) return null;
        float distance = attackRange;
        Entity target = null;
        float currentDistance = attackRange;
        for(Entity entity : entities){
            if(entity instanceof Player){
                if(((Player) entity).isCreative() || entity.isSpectator()) continue;
            }
            if(Vector2d.distance(entity.xo, entity.zo, pPos.getCenter().x, pPos.getCenter().z) < entity.yo - pPos.getCenter().y){
                continue;
            }
            currentDistance = (float) Vector3d.distance(entity.position().x, entity.position().y, entity.position().z, pPos.getX(), pPos.getY(), pPos.getZ());
            if(currentDistance < distance){
                target = entity;
                distance = currentDistance;
            }
        }
        return target;
    }

    private void reduceAmmo() {
        this.itemHandler.extractItem(AMMO_SLOT, 1, false);
    }

    public boolean hasEnergy() {
        return this.getEnergyStorage().getEnergyStored() >= this.shootEnergyConsumption;
    }

    public boolean hasAmmo() {
        return this.getItem(AMMO_SLOT).is(ModItems.FLESH_BOMB.get()) && this.getItem(AMMO_SLOT).getCount() > 0;
    }

    private void increaseReloadTime() {reloadTime++;}

    private void resetReloadTime() {reloadTime = 0;}

    private boolean reloadFinish() {return reloadTime >= reloadMaxTime;}

    public long getRenderOffset() {
        return (long)this.renderOffset;
    }
}
