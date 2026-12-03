package net.yuyu.FleshFactoryMod.event;

import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.yuyu.FleshFactoryMod.FleshFactoryMod;
import net.yuyu.FleshFactoryMod.block.client.FleshChewerModel;
import net.yuyu.FleshFactoryMod.block.client.FleshMortarBlockModel;
import net.yuyu.FleshFactoryMod.block.client.ModBlockModelLayers;
import net.yuyu.FleshFactoryMod.block.entity.ModBlockEntities;
import net.yuyu.FleshFactoryMod.block.renderer.FleshChewerEntityRenderer;
import net.yuyu.FleshFactoryMod.block.renderer.FleshMortarEntityRenderer;
import net.yuyu.FleshFactoryMod.entity.ModEntities;
import net.yuyu.FleshFactoryMod.entity.client.FleshBombModel;
import net.yuyu.FleshFactoryMod.entity.client.LivingFleshModel;
import net.yuyu.FleshFactoryMod.entity.client.ModEntityModelLayers;
import net.yuyu.FleshFactoryMod.entity.renderer.FleshBombEntityRenderer;
import net.yuyu.FleshFactoryMod.entity.renderer.LivingFleshRenderer;

@Mod.EventBusSubscriber(modid = FleshFactoryMod.MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public class ModEventBusClientEvent {
    @SubscribeEvent
    public static void registerLayer(EntityRenderersEvent.RegisterLayerDefinitions event){
        event.registerLayerDefinition(ModEntityModelLayers.FLESH_BOMB, FleshBombModel::createBodyLayer);
        event.registerLayerDefinition(ModEntityModelLayers.LIVING_FLESH, LivingFleshModel::createBodyLayer);
        event.registerLayerDefinition(ModBlockModelLayers.FLESH_MORTAR_BLOCK, FleshMortarBlockModel::createBodyLayer);
        event.registerLayerDefinition(ModBlockModelLayers.FLESH_CHEWER, FleshChewerModel::createBodyLayer);
    }

    @SubscribeEvent
    public static void registerRenderers(EntityRenderersEvent.RegisterRenderers event){
        event.registerEntityRenderer(ModEntities.FLESH_BOMB.get(), FleshBombEntityRenderer::new);
        event.registerEntityRenderer(ModEntities.LIVING_FLESH.get(), LivingFleshRenderer::new);
        event.registerBlockEntityRenderer(ModBlockEntities.FLESH_MORTAR_BE.get(), FleshMortarEntityRenderer::new);
        event.registerBlockEntityRenderer(ModBlockEntities.FLESH_CHEWER_BE.get(), FleshChewerEntityRenderer::new);
    }

    @SubscribeEvent
    public static void registerLayerDefinitions(EntityRenderersEvent.RegisterLayerDefinitions event){

    }
}
