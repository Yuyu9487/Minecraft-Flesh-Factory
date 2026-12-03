package net.yuyu.FleshFactoryMod.entity.renderer;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.ItemRenderer;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.yuyu.FleshFactoryMod.FleshFactoryMod;
import net.yuyu.FleshFactoryMod.entity.client.FleshBombModel;
import net.yuyu.FleshFactoryMod.entity.client.ModEntityModelLayers;
import net.yuyu.FleshFactoryMod.entity.custom.FleshBombEntity;
import net.minecraft.client.renderer.entity.EntityRenderer;

public class FleshBombEntityRenderer extends EntityRenderer<FleshBombEntity> {
    private static final ResourceLocation Texture1 =
            new ResourceLocation(FleshFactoryMod.MOD_ID, "textures/entity/flesh_bomb.png");
    private final FleshBombModel model;

    public FleshBombEntityRenderer(EntityRendererProvider.Context pContext) {
        super(pContext);
        this.model = new FleshBombModel(pContext.bakeLayer(ModEntityModelLayers.FLESH_BOMB));
    }

    @Override
    public void render(FleshBombEntity pEntity, float pEntityYaw, float pPartialTicks, PoseStack pPoseStack, MultiBufferSource pBuffer, int pPackedLight) {
        pPoseStack.pushPose();
        pPoseStack.mulPose(Axis.YP.rotationDegrees(Mth.lerp(pPartialTicks, pEntity.yRotO, pEntity.getYRot()) - 90.0F));
        pPoseStack.mulPose(Axis.ZP.rotationDegrees(Mth.lerp(pPartialTicks, pEntity.xRotO, pEntity.getXRot()) + 90.0F));
        pPoseStack.translate(0, -1, 0);
        VertexConsumer vertexconsumer = ItemRenderer.getFoilBufferDirect(pBuffer, this.model.renderType(this.getTextureLocation(pEntity)), true, false);
        this.model.renderToBuffer(pPoseStack, vertexconsumer, pPackedLight, OverlayTexture.NO_OVERLAY, 1.0F, 1.0F, 1.0F, 1.0F);
        pPoseStack.popPose();
        super.render(pEntity, pEntityYaw, pPartialTicks, pPoseStack, pBuffer, pPackedLight);
    }

    @Override
    public ResourceLocation getTextureLocation(FleshBombEntity pEntity) {
        return Texture1;
    }
}
