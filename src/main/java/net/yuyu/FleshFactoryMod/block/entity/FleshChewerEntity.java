package net.yuyu.FleshFactoryMod.block.entity;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.Tag;
import net.minecraft.network.protocol.game.ClientboundLevelParticlesPacket;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.AnimationState;
import net.minecraft.world.inventory.ContainerData;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.items.ItemStackHandler;
import net.yuyu.FleshFactoryMod.FleshFactoryMod;
import net.yuyu.FleshFactoryMod.util.ModItemNutrition;

import java.util.ArrayList;
import java.util.List;

public class FleshChewerEntity extends FleshNutritionEntity {
    //itemPackage is used to transfer the data of the item that can be eaten
    private class itemPackage {
        public int slot;
        public ModItemNutrition.ItemNutrition itemNutrition;

        public itemPackage(int slot, ModItemNutrition.ItemNutrition itemNutrition) {
            this.slot = slot;
            this.itemNutrition = itemNutrition;
        }
    }

    private final ContainerData data;

    public AnimationState idleAnimationState = new AnimationState();
    public AnimationState eatingAnimationState = new AnimationState();

    private int eatingTime = 0;
    private int eatingMaxTime = 100;
    private List<Direction> facings = List.of(Direction.NORTH, Direction.EAST, Direction.SOUTH, Direction.WEST);
    private int currentFace = 0;

    public FleshChewerEntity(BlockPos pPos, BlockState pBlockState) {
        super(ModBlockEntities.FLESH_CHEWER_BE.get(), pPos, pBlockState);
        this.itemHandler = new ItemStackHandler(3){};
        this.data = new ContainerData() {
            @Override
            public int get(int pIndex) {
                return switch (pIndex) {
                    case 0 -> FleshChewerEntity.this.eatingTime;
                    case 1 -> FleshChewerEntity.this.eatingMaxTime;
                    default -> 0;
                };
            }

            @Override
            public void set(int pIndex, int pValue) {
                switch (pIndex){
                    case 0 -> FleshChewerEntity.this.eatingTime = pValue;
                    case 1 -> FleshChewerEntity.this.eatingMaxTime = pValue;
                }
            }

            @Override
            public int getCount() {
                return 2;
            }
        };
    }

    private void setupAnimationStates(){
        if(this.isEating()){
            this.idleAnimationState.stop();
            if(!this.eatingAnimationState.isStarted()){
                this.eatingAnimationState.start((int)this.level.getGameTime());
            }
        }else{
            this.eatingAnimationState.stop();
            if(!this.idleAnimationState.isStarted()){
                this.idleAnimationState.start((int)this.level.getGameTime());
            }
        }
    }

    @Override
    protected void saveAdditional(CompoundTag nbt) {
        super.saveAdditional(nbt);
        if(nbt.contains(FleshFactoryMod.MOD_ID, Tag.TAG_COMPOUND)){
            nbt.getCompound(FleshFactoryMod.MOD_ID).putInt("eatingTime", eatingTime);
        }
    }

    @Override
    public void load(CompoundTag nbt) {
        super.load(nbt);
        CompoundTag data = nbt.getCompound(FleshFactoryMod.MOD_ID);
        if(data.contains("eatingTime", Tag.TAG_INT)){
            eatingTime = data.getInt("eatingTime");
        }
    }

    public void serverTick(Level pLevel, BlockPos pPos, BlockState pState){
        if(hasEnergy()){
            changeFacing();
            tryGivePeripheryEnergy(pLevel, pPos);
        }
        generateEnergy(pLevel, pPos);
        sendUpdate();
    }

    public void clientTick(Level pLevel, BlockPos pPos, BlockState pState){
        setupAnimationStates();
    }

    public static <T extends FleshChewerEntity> void tick(Level pLevel, BlockPos pPos, BlockState pState, T pEntity) {
        if(!pLevel.isClientSide()){
            pEntity.serverTick(pLevel, pPos, pState);
        }else{
            pEntity.clientTick(pLevel, pPos, pState);
        }
    }

    private void tryGivePeripheryEnergy(Level pLevel, BlockPos pPos) {
        BlockEntity blockEntity = pLevel.getBlockEntity(pPos.relative(getFacing()));
        if(blockEntity instanceof FleshMortarEntity){
            if(((FleshMortarEntity) blockEntity).getEnergyStorage().canReceiveEnergy(1)){
                ((FleshMortarEntity) blockEntity).changeEnergy(1);
                changeEnergy(-1);
            }
        }
    }

    private void generateEnergy(Level pLevel, BlockPos pPos){
        itemPackage itemPackage = hasValidItem();
        if(itemPackage != null){
            if(eatingFinish()){
//                changeCarbohydrate(itemPackage.itemNutrition.getCarbohydrate());
//                changeProtein(itemPackage.itemNutrition.getProtein());
//                changeMineral(itemPackage.itemNutrition.getMineral());
                changeEnergy(100);
                removeItem(itemPackage.slot, 1);
                resetEatingTime();
                playFinishEatingEffects(pLevel, pPos);
            }else{
                increaseEatingTime();
                playChewingSound(pLevel, pPos);
            }
        }else{
//            if(pLevel.getGameTime() % 20 == 0) {
//                Player player = pLevel.getNearestPlayer(0, -59, 0, 200, false);
//                if(player != null)player.sendSystemMessage(Component.literal("have not valid item!"));
//            }
            resetEatingTime();
        }
    }

    private void playChewingSound(Level pLevel, BlockPos pPos) {
        if(this.eatingTime % 15 == 0){
            Vec3 pos = pPos.getCenter();
            pLevel.playSound(null, pos.x, pos.y, pos.z, SoundEvents.BONE_BLOCK_STEP, SoundSource.BLOCKS, 1.0F, 0.5F + pLevel.random.nextFloat() * 0.3f);
            pLevel.playSound(null, pos.x, pos.y, pos.z, SoundEvents.COMPOSTER_FILL, SoundSource.BLOCKS, 1.1F, 1.0F);
            pLevel.playSound(null, pos.x, pos.y, pos.z, SoundEvents.LAVA_POP, SoundSource.BLOCKS, 0.7F, 1.1F);
        }
    }

    private void playFinishEatingEffects(Level level, BlockPos pos) {
        Vec3 center = pos.getCenter().add(0,0.51f,0);
        AABB aabb = new AABB(pos).inflate(32d);
        List<ClientboundLevelParticlesPacket> packets = new ArrayList<>();
        for (int i = 0; i < 4; i++) {
            double offsetX = level.random.nextDouble() * 0.5 - 0.25;
            double offsetZ = level.random.nextDouble() * 0.5 - 0.25;
            packets.add(new ClientboundLevelParticlesPacket(
                    ParticleTypes.SMOKE, false,
                    center.x + offsetX, center.y, center.z + offsetZ,
                    (float)offsetX/5, 0.1F, (float)offsetZ/5, 0.0F, 1));
        }
        for (ServerPlayer player : level.getEntitiesOfClass(ServerPlayer.class, aabb)) {
            for (ClientboundLevelParticlesPacket packet : packets){
                player.connection.send(packet);
            }
        }
        level.playSound(null, pos, SoundEvents.SLIME_SQUISH, SoundSource.BLOCKS, 1.0F, 1.5F);
        level.playSound(null, pos, SoundEvents.PLAYER_BURP, SoundSource.BLOCKS, 0.7F, 1.2F);
    }

    private void changeFacing() {
        this.currentFace++;
        if(this.currentFace >= this.facings.size()){
            this.currentFace = 0;
        }
    }

    private Direction getFacing(){
        return this.facings.get(this.currentFace);
    }

    public boolean hasEnergy() {
        return this.getEnergyStorage().getEnergyStored() > 0;
    }

    private itemPackage hasValidItem() {
        for(int i = 0; i < getContainerSize(); i++){
            if(!this.getItem(i).isEmpty() && this.getItem(i).getCount() > 0){
                for(ModItemNutrition.ItemNutrition itemNutrition : ModItemNutrition.getItems()){
                    if(this.getItem(i).is(itemNutrition.getItem()) &&
                        getCarbohydrateStorage().getMaxEnergyStored() - getCarbohydrateStorage().getEnergyStored() >= itemNutrition.getCarbohydrate() &&
                        getProteinStorage().getMaxEnergyStored() - getProteinStorage().getEnergyStored() >= itemNutrition.getProtein() &&
                        getMineralStorage().getMaxEnergyStored() - getMineralStorage().getEnergyStored() >= itemNutrition.getMineral()) {
                        return new itemPackage(i, itemNutrition);
                    }
                }
            }
        }
        return null;
    }

    private void increaseEatingTime() {this.eatingTime++;}

    private void resetEatingTime() {this.eatingTime = 0;}

    public boolean isEating() {return this.eatingTime > 0;}

    private boolean eatingFinish() {return this.eatingTime >= this.eatingMaxTime;}
}