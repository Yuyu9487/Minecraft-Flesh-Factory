package net.yuyu.FleshFactoryMod.block.client;

import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.resources.ResourceLocation;
import net.yuyu.FleshFactoryMod.FleshFactoryMod;

public class ModBlockModelLayers {
    public static final ModelLayerLocation FLESH_MORTAR_BLOCK = new ModelLayerLocation(
            new ResourceLocation(FleshFactoryMod.MOD_ID, "flesh_mortar_layer"), "main");
    public static final ModelLayerLocation FLESH_CHEWER = new ModelLayerLocation(
            new ResourceLocation(FleshFactoryMod.MOD_ID, "flesh_chewer_layer"), "main");
}
