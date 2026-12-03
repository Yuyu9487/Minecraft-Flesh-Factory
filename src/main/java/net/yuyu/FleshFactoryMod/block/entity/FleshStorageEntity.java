package net.yuyu.FleshFactoryMod.block.entity;

import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.Tag;
import net.minecraft.world.inventory.ContainerData;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraftforge.items.ItemStackHandler;
import net.yuyu.FleshFactoryMod.FleshFactoryMod;

public class FleshStorageEntity extends FleshContainerEntity{
    private final ContainerData data;

    public FleshStorageEntity(BlockPos pPos, BlockState pBlockState) {
        super(ModBlockEntities.FLESH_STORAGE_BE.get(), pPos, pBlockState);
        this.itemHandler = new ItemStackHandler(9){};
        this.data = new ContainerData() {
            @Override
            public int get(int pIndex) {
                return switch (pIndex) {
                    default -> 0;
                };
            }

            @Override
            public void set(int pIndex, int pValue) {
                switch (pIndex){
                }
            }

            @Override
            public int getCount() {
                return 0;
            }
        };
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

    public static <T extends FleshStorageEntity> void tick(Level pLevel, BlockPos pPos, BlockState pState, T pEntity) {
        if(!pLevel.isClientSide()){
            pEntity.serverTick(pLevel, pPos, pState);
        }else{
            pEntity.clientTick(pLevel, pPos, pState);
        }
    }
}
