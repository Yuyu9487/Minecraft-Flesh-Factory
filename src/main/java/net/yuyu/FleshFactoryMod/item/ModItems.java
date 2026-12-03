package net.yuyu.FleshFactoryMod.item;

import net.minecraft.world.item.Item;
import net.minecraftforge.common.ForgeSpawnEggItem;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import net.yuyu.FleshFactoryMod.FleshFactoryMod;
import net.yuyu.FleshFactoryMod.entity.ModEntities;
import net.yuyu.FleshFactoryMod.item.custom.FleshBomb;

public class ModItems {
    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(ForgeRegistries.ITEMS, FleshFactoryMod.MOD_ID);

    public static final RegistryObject<Item> FLESH_BOMB = ITEMS.register("flesh_bomb",
            () -> new FleshBomb(new Item.Properties()));

    public static final RegistryObject<Item> LIVING_FLESH_EGG = ITEMS.register("living_flesh_egg",
            () -> new ForgeSpawnEggItem(ModEntities.LIVING_FLESH, 0x7e9680, 0x0e0600,
                    new Item.Properties()));

    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }
}