package net.yuyu.FleshFactoryMod.block.entity;

import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.Tag;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientGamePacketListener;
import net.minecraft.network.protocol.game.ClientboundBlockEntityDataPacket;
import net.minecraft.world.Container;
import net.minecraft.world.Containers;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.common.capabilities.ForgeCapabilities;
import net.minecraftforge.common.util.LazyOptional;
import net.minecraftforge.items.IItemHandler;
import net.minecraftforge.items.ItemStackHandler;
import net.yuyu.FleshFactoryMod.FleshFactoryMod;
import net.yuyu.FleshFactoryMod.block.util.FleshEnergyStorage;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public abstract class FleshContainerEntity extends BlockEntity implements Container {
    protected ItemStackHandler itemHandler = new ItemStackHandler(1){};
    protected LazyOptional<IItemHandler> lazyItemHandler = LazyOptional.empty();

    protected FleshEnergyStorage energyStorage = new FleshEnergyStorage(1000, 0, 0, 0);
    protected LazyOptional<FleshEnergyStorage> lazyEnergyStorage = LazyOptional.empty();

    protected int baseConsumption = 1;

    public FleshContainerEntity(BlockEntityType<?> pType, BlockPos pPos, BlockState pBlockState) {
        super(pType, pPos, pBlockState);
    }

    @Override
    public @NotNull <T> LazyOptional<T> getCapability(@NotNull Capability<T> cap) {
        if(cap == ForgeCapabilities.ITEM_HANDLER){
            return lazyItemHandler.cast();
        }else if(cap == ForgeCapabilities.ENERGY){
            return lazyEnergyStorage.cast();
        }else{
            return super.getCapability(cap);
        }
    }

    @Override
    public void onLoad() {
        super.onLoad();
        lazyItemHandler = LazyOptional.of(() -> itemHandler);
        lazyEnergyStorage = LazyOptional.of(() -> energyStorage);
    }

    @Override
    public void invalidateCaps() {
        super.invalidateCaps();
        lazyItemHandler.invalidate();
        lazyEnergyStorage.invalidate();
    }

    public void drops() {
        SimpleContainer inventory = new SimpleContainer(itemHandler.getSlots());
        for(int i = 0; i < itemHandler.getSlots(); i++){
            inventory.setItem(i, itemHandler.getStackInSlot(i));
        }
        Containers.dropContents(this.level, this.worldPosition, inventory);
    }

    @Override
    protected void saveAdditional(CompoundTag nbt) {
        super.saveAdditional(nbt);
        CompoundTag data = new CompoundTag();
        data.put("inventory", itemHandler.serializeNBT());
        data.put("energy", energyStorage.serializeNBT());
        nbt.put(FleshFactoryMod.MOD_ID, data);
    }

    @Override
    public void load(CompoundTag nbt) {
        super.load(nbt);
        CompoundTag data = nbt.getCompound(FleshFactoryMod.MOD_ID);
        if(!data.isEmpty()) {
            if (data.contains("inventory", Tag.TAG_COMPOUND)) {
                itemHandler.deserializeNBT(data.getCompound("inventory"));
            }
            if (data.contains("energy", Tag.TAG_INT)) {
                energyStorage.setEnergy(data.getInt("energy"));
            }
        }
    }

    @Override
    public @Nullable Packet<ClientGamePacketListener> getUpdatePacket() {
        return ClientboundBlockEntityDataPacket.create(this);
    }

    @Override
    public CompoundTag getUpdateTag() {
        return saveWithoutMetadata();
    }

    public void sendUpdate() {
        setChanged();
        if(this.level != null){
            this.level.sendBlockUpdated(this.worldPosition, getBlockState(), getBlockState(), Block.UPDATE_ALL);
        }
    }

    public void doBaseConsume() { getEnergyStorage().changeEnergy(-baseConsumption); }
    public boolean canBaseConsume() { return getEnergyStorage().getEnergyStored() >= baseConsumption; }

    //functions of container

    public LazyOptional<IItemHandler> getLazyItemHandler() {return this.lazyItemHandler;}
    public ItemStackHandler getItemHandler() {return this.itemHandler;}
    public LazyOptional<FleshEnergyStorage> getLazyEnergyStorage() {return this.lazyEnergyStorage;}
    public FleshEnergyStorage getEnergyStorage() {return this.energyStorage;}

    @Override
    public int getContainerSize() { return this.itemHandler.getSlots(); }

    @Override
    public boolean isEmpty() {
        for(int i = 0; i < getItemHandler().getSlots(); i++){
            if(!getItemHandler().getStackInSlot(i).isEmpty()) return false;
        }
        return true;
    }

    public int hasPlace(ItemStack pItemStack){
        for(int i = 0; i < getItemHandler().getSlots(); i++){
            if(!getItemHandler().insertItem(i, pItemStack, true).equals(pItemStack, true)){
                return i;
            }
        }
        return -1;
    }

    public boolean addItem(ItemStack pItemStack){
        int slot = hasPlace(pItemStack);
        if(slot != -1){
            getItemHandler().insertItem(slot, pItemStack, false);
            return true;
        }
        return false;
    }

    @Override
    public ItemStack getItem(int pSlot) { return this.itemHandler.getStackInSlot(pSlot); }

    @Override
    public ItemStack removeItem(int pSlot, int pAmount) { return this.itemHandler.extractItem(pSlot, pAmount, false); }

    @Override
    public ItemStack removeItemNoUpdate(int pSlot) {
        ItemStack removedItem = this.itemHandler.getStackInSlot(pSlot);
        this.itemHandler.setStackInSlot(pSlot, ItemStack.EMPTY);
        return removedItem;
    }

    @Override
    public void setItem(int pSlot, ItemStack pStack) { this.itemHandler.setStackInSlot(pSlot, pStack); }

    @Override
    public boolean stillValid(Player pPlayer) { return pPlayer.position().distanceTo(getBlockPos().getCenter()) < 8f; }

    @Override
    public void clearContent() {
        for(int x = 0; x < getContainerSize(); x++){
            setItem(x, ItemStack.EMPTY);
        }
    }

    public void changeEnergy(int energy) {
        this.getEnergyStorage().changeEnergy(energy);
    }
}
