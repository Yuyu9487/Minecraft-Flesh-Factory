package net.yuyu.FleshFactoryMod.entity.custom;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.ThrowableItemProjectile;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.HitResult;
import net.yuyu.FleshFactoryMod.entity.ModEntities;
import net.yuyu.FleshFactoryMod.item.ModItems;

public class FleshBombEntity extends ThrowableItemProjectile {
    public FleshBombEntity(EntityType<? extends ThrowableItemProjectile> pEntityType, Level pLevel) {
        super(pEntityType, pLevel);
    }

    public FleshBombEntity(Level pLevel){
        super(ModEntities.FLESH_BOMB.get(), pLevel);

    }

    public FleshBombEntity(Level pLevel, LivingEntity livingEntity){
        super(ModEntities.FLESH_BOMB.get(), livingEntity, pLevel);
    }

    @Override
    protected Item getDefaultItem() {
        return ModItems.FLESH_BOMB.get();
    }

    @Override
    protected void onHit(HitResult pResult) {
        if(!this.level().isClientSide()){
            this.level().broadcastEntityEvent(this, ((byte) 3));
            this.level().explode(null, this.getX(), this.getY(), this.getZ(), 2, Level.ExplosionInteraction.NONE);
            this.discard();
        }
        super.onHit(pResult);
    }
}
