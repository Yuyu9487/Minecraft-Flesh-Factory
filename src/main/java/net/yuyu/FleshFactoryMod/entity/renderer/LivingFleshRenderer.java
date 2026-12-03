package net.yuyu.FleshFactoryMod.entity.renderer;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.ItemRenderer;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;
import net.yuyu.FleshFactoryMod.FleshFactoryMod;
import net.yuyu.FleshFactoryMod.entity.client.LivingFleshModel;
import net.yuyu.FleshFactoryMod.entity.client.ModEntityModelLayers;
import net.yuyu.FleshFactoryMod.entity.custom.LivingFlesh;

public class LivingFleshRenderer extends EntityRenderer<LivingFlesh> {
    private static final ResourceLocation Texture1 =
            new ResourceLocation(FleshFactoryMod.MOD_ID, "textures/entity/living_flesh.png");
    private final LivingFleshModel model;

    public LivingFleshRenderer(EntityRendererProvider.Context pContext) {
        super(pContext);
        this.model = new LivingFleshModel(pContext.bakeLayer(ModEntityModelLayers.LIVING_FLESH));
    }

    @Override
    public void render(LivingFlesh pEntity, float pEntityYaw, float pPartialTicks, PoseStack pPoseStack, MultiBufferSource pBuffer, int pPackedLight) {
        VertexConsumer vertexconsumer = ItemRenderer.getFoilBufferDirect(pBuffer, this.model.renderType(this.getTextureLocation(pEntity)), true, false);
        this.model.renderToBuffer(pPoseStack, vertexconsumer, pPackedLight, OverlayTexture.NO_OVERLAY, 1.0F, 1.0F, 1.0F, 1.0F);
        super.render(pEntity, pEntityYaw, pPartialTicks, pPoseStack, pBuffer, pPackedLight);
    }

    @Override
    public ResourceLocation getTextureLocation(LivingFlesh pEntity) {
        return Texture1;
    }
}
