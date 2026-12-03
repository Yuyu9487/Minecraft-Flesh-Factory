package net.yuyu.FleshFactoryMod.entity.client;

import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.resources.ResourceLocation;
import net.yuyu.FleshFactoryMod.FleshFactoryMod;

public class ModEntityModelLayers {
    public static final ModelLayerLocation FLESH_BOMB = new ModelLayerLocation(
            new ResourceLocation(FleshFactoryMod.MOD_ID, "flesh_bomb_layer"), "main");
    public static final ModelLayerLocation LIVING_FLESH = new ModelLayerLocation(
            new ResourceLocation(FleshFactoryMod.MOD_ID, "living_flesh_layer"), "main");
}
