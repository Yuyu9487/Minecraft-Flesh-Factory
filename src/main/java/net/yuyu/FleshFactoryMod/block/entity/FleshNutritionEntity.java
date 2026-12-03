package net.yuyu.FleshFactoryMod.block.entity;

import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.Tag;
import net.minecraft.world.Containers;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraftforge.common.util.LazyOptional;
import net.yuyu.FleshFactoryMod.FleshFactoryMod;
import net.yuyu.FleshFactoryMod.block.util.FleshEnergyStorage;

public abstract class FleshNutritionEntity extends FleshContainerEntity{
    protected FleshEnergyStorage carbohydrateStorage = new FleshEnergyStorage(1000, 0, 0, 0);
    protected LazyOptional<FleshEnergyStorage> lazyCarbohydrateStorage = LazyOptional.empty();
    protected FleshEnergyStorage proteinStorage = new FleshEnergyStorage(1000, 0, 0, 0);
    protected LazyOptional<FleshEnergyStorage> lazyProteinStorage = LazyOptional.empty();
    protected FleshEnergyStorage mineralStorage = new FleshEnergyStorage(1000, 0, 0, 0);
    protected LazyOptional<FleshEnergyStorage> lazyMineralStorage = LazyOptional.empty();

    public FleshNutritionEntity(BlockEntityType<?> pType, BlockPos pPos, BlockState pBlockState) {
        super(pType, pPos, pBlockState);
    }

    @Override
    public void onLoad() {
        super.onLoad();
        lazyCarbohydrateStorage = LazyOptional.of(() -> carbohydrateStorage);
        lazyProteinStorage = LazyOptional.of(() -> proteinStorage);
        lazyMineralStorage = LazyOptional.of(() -> mineralStorage);
    }

    @Override
    public void invalidateCaps() {
        super.invalidateCaps();
        lazyCarbohydrateStorage.invalidate();
        lazyProteinStorage.invalidate();
        lazyMineralStorage.invalidate();
    }

    @Override
    public void drops() {
        super.drops();
        SimpleContainer inventory = new SimpleContainer(3);
        for(int i = 99; i < getCarbohydrateStorage().getEnergyStored(); i += 100){
            if (this.level.random.nextFloat() < 0.5f) {inventory.addItem(Items.SUGAR.getDefaultInstance());}
        }
        for(int i = 99; i < getProteinStorage().getEnergyStored(); i += 100){
            if (this.level.random.nextFloat() < 0.5f) {inventory.addItem(Items.BEEF.getDefaultInstance());}
        }
        for(int i = 99; i < getMineralStorage().getEnergyStored(); i += 100){
            if (this.level.random.nextFloat() < 0.5f) {inventory.addItem(Items.RAW_IRON.getDefaultInstance());}
        }
        Containers.dropContents(this.level, this.worldPosition, inventory);
    }

    @Override
    protected void saveAdditional(CompoundTag nbt) {
        super.saveAdditional(nbt);
        if(nbt.contains(FleshFactoryMod.MOD_ID, CompoundTag.TAG_COMPOUND)){
            nbt.getCompound(FleshFactoryMod.MOD_ID).put("carbohydrate", this.carbohydrateStorage.serializeNBT());
            nbt.getCompound(FleshFactoryMod.MOD_ID).put("protein", this.proteinStorage.serializeNBT());
            nbt.getCompound(FleshFactoryMod.MOD_ID).put("mineral", this.mineralStorage.serializeNBT());
        }
    }

    @Override
    public void load(CompoundTag nbt) {
        super.load(nbt);
        CompoundTag data = nbt.getCompound(FleshFactoryMod.MOD_ID);
        if(!data.isEmpty()) {
            if(data.contains("carbohydrate", Tag.TAG_INT)){
                this.carbohydrateStorage.setEnergy(data.getInt("carbohydrate"));
            }
            if(data.contains("protein", Tag.TAG_INT)){
                this.proteinStorage.setEnergy(data.getInt("protein"));
            }
            if(data.contains("mineral", Tag.TAG_INT)){
                this.mineralStorage.setEnergy(data.getInt("mineral"));
            }
        }
    }

    //functions of container

    public FleshEnergyStorage getCarbohydrateStorage() { return this.carbohydrateStorage; }
    public LazyOptional<FleshEnergyStorage> getLazyCarbohydrateStorage() { return this.lazyCarbohydrateStorage; }
    public FleshEnergyStorage getProteinStorage() { return this.proteinStorage; }
    public LazyOptional<FleshEnergyStorage> getLazyProteinStorage() { return this.lazyProteinStorage; }
    public FleshEnergyStorage getMineralStorage() { return this.mineralStorage; }
    public LazyOptional<FleshEnergyStorage> getLazyMineralStorage() { return this.lazyMineralStorage; }

    public void changeCarbohydrate(int amount) {
        this.getCarbohydrateStorage().changeEnergy(amount);
    }
    public void changeProtein(int amount) {
        this.getProteinStorage().changeEnergy(amount);
    }
    public void changeMineral(int amount) {
        this.getMineralStorage().changeEnergy(amount);
    }
}
