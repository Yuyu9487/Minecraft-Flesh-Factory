package net.yuyu.FleshFactoryMod.block.entity;

import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.Tag;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.yuyu.FleshFactoryMod.FleshFactoryMod;

public class FleshDigesterEntity extends FleshNutritionEntity{
    public FleshDigesterEntity(BlockPos pPos, BlockState pBlockState) {
        super(ModBlockEntities.FLESH_DIGESTER_BE.get(), pPos, pBlockState);
    }

    @Override
    protected void saveAdditional(CompoundTag nbt) {
        super.saveAdditional(nbt);
        if(nbt.contains(FleshFactoryMod.MOD_ID, Tag.TAG_COMPOUND)){
        }
    }

    @Override
    public void load(CompoundTag nbt) {
        super.load(nbt);
        CompoundTag data = nbt.getCompound(FleshFactoryMod.MOD_ID);
        if(data.contains("", Tag.TAG_INT)){
        }
    }

    public void serverTick(Level pLevel, BlockPos pPos, BlockState pState){
        sendUpdate();
    }

    public void clientTick(Level pLevel, BlockPos pPos, BlockState pState){
    }

    public static <T extends FleshDigesterEntity> void tick(Level pLevel, BlockPos pPos, BlockState pState, T pEntity) {
        if(!pLevel.isClientSide()){
            pEntity.serverTick(pLevel, pPos, pState);
        }else{
            pEntity.clientTick(pLevel, pPos, pState);
        }
    }
}
