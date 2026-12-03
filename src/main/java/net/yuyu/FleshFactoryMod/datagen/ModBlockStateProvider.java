package net.yuyu.FleshFactoryMod.datagen;

import net.minecraft.data.PackOutput;
import net.minecraft.world.level.block.Block;
import net.minecraftforge.client.model.generators.BlockStateProvider;
import net.minecraftforge.client.model.generators.ModelFile;
import net.minecraftforge.common.data.ExistingFileHelper;
import net.minecraftforge.registries.RegistryObject;
import net.yuyu.FleshFactoryMod.FleshFactoryMod;
import net.yuyu.FleshFactoryMod.block.ModBlocks;

public class ModBlockStateProvider extends BlockStateProvider {
    public ModBlockStateProvider(PackOutput output, ExistingFileHelper exFileHelper) {
        super(output, FleshFactoryMod.MOD_ID, exFileHelper);
    }

    @Override
    protected void registerStatesAndModels() {
        blockWithItem(ModBlocks.VIRUS_BLOCK);
        blockWithItem(ModBlocks.FLESH_DIGESTER);
        simpleBlockWithItem(ModBlocks.FLESH_STORAGE.get(),
                new ModelFile.UncheckedModelFile(modLoc("block/flesh_storage")));
        simpleBlockWithItem(ModBlocks.FLESH_MORTAR.get(),
                new ModelFile.UncheckedModelFile(modLoc("block/flesh_mortar_block")));
        simpleBlockWithItem(ModBlocks.FLESH_CHEWER.get(),
                new ModelFile.UncheckedModelFile(modLoc("block/flesh_chewer")));
    }

    private void blockWithItem(RegistryObject<Block> blockRegistryObject){
        simpleBlockWithItem(blockRegistryObject.get(), cubeAll(blockRegistryObject.get()));
    }
}
