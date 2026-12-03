package net.yuyu.FleshFactoryMod.util;

import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;

import java.util.List;

public final class ModItemNutrition {
    public static class ItemNutrition{
        private Item item = null;
        private int carbohydrate = 0;
        private int protein = 0;
        private int mineral = 0;
        public ItemNutrition(Item item, int carbohydrate, int protein, int mineral){
            this.item = item;
            this.carbohydrate = carbohydrate;
            this.protein = protein;
            this.mineral = mineral;
        }
        public Item getItem() { return this.item; }
        public int getCarbohydrate() { return this.carbohydrate; }
        public int getProtein() { return this.protein; }
        public int getMineral() { return this.mineral; }
    }
    
    private static final List<ItemNutrition> items = List.of(
            new ItemNutrition(Items.SUGAR, 100, 0, 0),
            new ItemNutrition(Items.APPLE, 100, 0, 0),
            new ItemNutrition(Items.POTATO, 50, 0, 0),
            new ItemNutrition(Items.BEETROOT, 50, 0, 0),
            new ItemNutrition(Items.BREAD, 100, 0, 0),
            new ItemNutrition(Items.CARROT, 50, 0, 0),
            new ItemNutrition(Items.ROTTEN_FLESH, 0, 20, 0),
            new ItemNutrition(Items.PORKCHOP, 0, 100, 0),
            new ItemNutrition(Items.BEEF, 0, 100, 0),
            new ItemNutrition(Items.CHICKEN, 0, 50, 0),
            new ItemNutrition(Items.MUTTON, 0, 50, 0),
            new ItemNutrition(Items.COD, 0, 50, 0),
            new ItemNutrition(Items.RAW_COPPER, 0, 0, 20),
            new ItemNutrition(Items.RAW_IRON, 0, 0, 100),
            new ItemNutrition(Items.RAW_GOLD, 0, 0, 150)
    );

    public static List<ItemNutrition> getItems() {
        return items;
    }
}
