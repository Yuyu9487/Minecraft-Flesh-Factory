package net.yuyu.FleshFactoryMod.datagen.loot;

import net.minecraft.data.loot.BlockLootSubProvider;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.functions.ApplyBonusCount;
import net.minecraft.world.level.storage.loot.functions.SetItemCountFunction;
import net.minecraft.world.level.storage.loot.providers.number.UniformGenerator;
import net.minecraftforge.registries.RegistryObject;
import net.yuyu.FleshFactoryMod.block.ModBlocks;
import org.jetbrains.annotations.NotNull;

import java.util.Set;

public class ModBlockLootTables extends BlockLootSubProvider {
    public ModBlockLootTables() {
        super(Set.of(), FeatureFlags.REGISTRY.allFlags());
    }

    @Override
    protected void generate() {
        this.add(ModBlocks.VIRUS_BLOCK.get(), block -> createCustomOreDrops(ModBlocks.VIRUS_BLOCK.get(), Items.POISONOUS_POTATO, 1, 3));
        this.add(ModBlocks.FLESH_MORTAR.get(), block -> createCustomOreDrops(ModBlocks.FLESH_MORTAR.get(), Items.ROTTEN_FLESH, 2, 5));
        this.add(ModBlocks.FLESH_CHEWER.get(), block -> createCustomOreDrops(ModBlocks.FLESH_CHEWER.get(), Items.ROTTEN_FLESH, 2, 5));
        this.add(ModBlocks.FLESH_STORAGE.get(), block -> createCustomOreDrops(ModBlocks.FLESH_STORAGE.get(), Items.ROTTEN_FLESH, 2, 5));
        this.add(ModBlocks.FLESH_DIGESTER.get(), block -> createCustomOreDrops(ModBlocks.FLESH_DIGESTER.get(), Items.ROTTEN_FLESH, 2, 5));
    }

    protected LootTable.Builder createCustomOreDrops(Block block, Item item, float min, float max) {
        return createSilkTouchDispatchTable(block, this.applyExplosionDecay(
                block, LootItem.lootTableItem(item)
                        .apply(SetItemCountFunction.setCount(UniformGenerator.between(min, max)))
                        .apply(ApplyBonusCount.addOreBonusCount(Enchantments.BLOCK_FORTUNE))));
    }

    @Override
    protected @NotNull Iterable<Block> getKnownBlocks() {
        return ModBlocks.BLOCKS.getEntries().stream().map(RegistryObject::get)::iterator;
    }
}
