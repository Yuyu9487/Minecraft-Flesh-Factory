package net.yuyu.FleshFactoryMod.util;

import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.Item;
import net.yuyu.FleshFactoryMod.FleshFactoryMod;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.block.Block;

public class ModTags {
    public static class Blocks{
        public static final TagKey<Block> VIRUS = tag("virus");

        private static TagKey<Block> tag(String name){
            return BlockTags.create(new ResourceLocation(FleshFactoryMod.MOD_ID, name));
        }
    }

    public static class Items{
        private static TagKey<Item> tag(String name){
            return ItemTags.create(new ResourceLocation(FleshFactoryMod.MOD_ID, name));
        }
    }
}
