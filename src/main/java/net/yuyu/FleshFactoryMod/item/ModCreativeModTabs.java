package net.yuyu.FleshFactoryMod.item;

import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;
import net.yuyu.FleshFactoryMod.FleshFactoryMod;
import net.yuyu.FleshFactoryMod.block.ModBlocks;

public class ModCreativeModTabs {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, FleshFactoryMod.MOD_ID);

    public static final RegistryObject<CreativeModeTab> CREATE_TEST_TAB = CREATIVE_MODE_TABS.register("flesh_factory_mod_tab",
            () -> CreativeModeTab.builder().icon(() -> new ItemStack(ModBlocks.FLESH_MORTAR.get()))
                    .title(Component.translatable("creativetab.flesh_factory_mod_tab"))
                    .displayItems((itemDisplayParameters, output) -> {
                        output.accept(ModBlocks.VIRUS_BLOCK.get());
                        output.accept(ModBlocks.FLESH_MORTAR.get());
                        output.accept(ModBlocks.FLESH_CHEWER.get());
                        output.accept(ModBlocks.FLESH_STORAGE.get());
                        output.accept(ModBlocks.FLESH_DIGESTER.get());
                        output.accept(ModItems.FLESH_BOMB.get());
                        output.accept(ModItems.LIVING_FLESH_EGG.get());
                    })
                    .build());

    public static void register(IEventBus eventBus) {
        CREATIVE_MODE_TABS.register(eventBus);
    }
}
