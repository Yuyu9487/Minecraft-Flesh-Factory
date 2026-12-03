package net.yuyu.FleshFactoryMod.block.entity;

import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import net.yuyu.FleshFactoryMod.FleshFactoryMod;
import net.yuyu.FleshFactoryMod.block.ModBlocks;

public class ModBlockEntities {
    public static final DeferredRegister<BlockEntityType<?>>  BLOCK_ENTITIES =
            DeferredRegister.create(ForgeRegistries.BLOCK_ENTITY_TYPES, FleshFactoryMod.MOD_ID);

    public static final RegistryObject<BlockEntityType<FleshMortarEntity>> FLESH_MORTAR_BE =
            BLOCK_ENTITIES.register("flesh_mortar_be", () ->
                    BlockEntityType.Builder.of(FleshMortarEntity::new,
                            ModBlocks.FLESH_MORTAR.get()).build(null));

    public static final RegistryObject<BlockEntityType<FleshChewerEntity>> FLESH_CHEWER_BE =
            BLOCK_ENTITIES.register("flesh_chewer_be", () ->
                    BlockEntityType.Builder.of(FleshChewerEntity::new,
                            ModBlocks.FLESH_CHEWER.get()).build(null));

    public static final RegistryObject<BlockEntityType<FleshStorageEntity>> FLESH_STORAGE_BE =
            BLOCK_ENTITIES.register("flesh_storage_be", () ->
                    BlockEntityType.Builder.of(FleshStorageEntity::new,
                            ModBlocks.FLESH_STORAGE.get()).build(null));

    public static final RegistryObject<BlockEntityType<FleshDigesterEntity>> FLESH_DIGESTER_BE =
            BLOCK_ENTITIES.register("flesh_digester_be", () ->
                    BlockEntityType.Builder.of(FleshDigesterEntity::new,
                            ModBlocks.FLESH_DIGESTER.get()).build(null));

    public static void regiter(IEventBus eventBus){
        BLOCK_ENTITIES.register(eventBus);
    }
}
