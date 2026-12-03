package net.yuyu.FleshFactoryMod.block.util;

import net.minecraftforge.energy.EnergyStorage;

public class FleshEnergyStorage extends EnergyStorage {
    public FleshEnergyStorage(int capacity) {super(capacity);}
    public FleshEnergyStorage(int capacity, int maxTransfer) {super(capacity, maxTransfer);}
    public FleshEnergyStorage(int capacity, int maxReceive, int maxExtract) {super(capacity, maxReceive, maxExtract);}
    public FleshEnergyStorage(int capacity, int maxReceive, int maxExtract, int energy) {super(capacity, maxReceive, maxExtract, energy);}

    public void setEnergy(int energy) {
        if(energy < 0){
            energy = 0;
        }else if(energy == this.capacity){
            energy = this.capacity;
        }
        this.energy = energy;
    }

    public void changeEnergy(int energy) {
        if(this.energy + energy > this.capacity){
            this.energy = this.capacity;
        }else if(this.energy + energy < 0){
            this.energy = 0;
        }else{
            this.energy += energy;
        }
    }

    public boolean canReceiveEnergy(int energy) {
        return this.energy + energy < this.capacity;
    }

    public boolean canExtractEnergy(int energy) {
        return this.energy > energy;
    }
}
