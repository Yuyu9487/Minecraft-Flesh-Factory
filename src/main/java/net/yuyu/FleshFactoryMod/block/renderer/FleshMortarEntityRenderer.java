package net.yuyu.FleshFactoryMod.block.renderer;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.entity.ItemRenderer;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.phys.Vec3;
import net.yuyu.FleshFactoryMod.FleshFactoryMod;
import net.yuyu.FleshFactoryMod.block.client.FleshMortarBlockModel;
import net.yuyu.FleshFactoryMod.block.client.ModBlockModelLayers;
import net.yuyu.FleshFactoryMod.block.entity.FleshMortarEntity;

public class FleshMortarEntityRenderer implements BlockEntityRenderer<FleshMortarEntity> {
    private static final ResourceLocation Texture1 =
            new ResourceLocation(FleshFactoryMod.MOD_ID, "textures/block/flesh_mortar_block.png");

    private final FleshMortarBlockModel model;
    private final BlockEntityRendererProvider.Context context;

    public FleshMortarEntityRenderer(BlockEntityRendererProvider.Context context){
        this.context = context;
        this.model = new FleshMortarBlockModel(context.bakeLayer(ModBlockModelLayers.FLESH_MORTAR_BLOCK));
    }

    @Override
    public void render(FleshMortarEntity pBlockEntity, float pPartialTick, PoseStack pPoseStack, MultiBufferSource pBuffer, int pPackedLight, int pPackedOverlay) {
//        this.context.getBlockRenderDispatcher().renderSingleBlock(
//                pBlockEntity.getBlockState(),
//                pPoseStack,
//                pBuffer,
//                LightTexture.pack(
//                        pBlockEntity.getLevel().getBrightness(LightLayer.BLOCK, pBlockEntity.getBlockPos()),
//                        pBlockEntity.getLevel().getBrightness(LightLayer.SKY, pBlockEntity.getBlockPos())
//                ),
//                OverlayTexture.NO_OVERLAY
//        );
        this.model.animation(pBlockEntity, pPartialTick);
        pPoseStack.pushPose();
        pPoseStack.translate(0.5,1.5,0.5);
        pPoseStack.mulPose(Axis.XP.rotationDegrees(180f));
        VertexConsumer vertexconsumer = ItemRenderer.getFoilBufferDirect(pBuffer, this.model.renderType(this.getTextureLocation(pBlockEntity)), true, false);
        this.model.renderToBuffer(pPoseStack, vertexconsumer, pPackedLight, OverlayTexture.NO_OVERLAY, 1.0F, 1.0F, 1.0F, 1.0F);
        pPoseStack.popPose();
    }

    @Override
    public boolean shouldRenderOffScreen(FleshMortarEntity pBlockEntity) {
        return BlockEntityRenderer.super.shouldRenderOffScreen(pBlockEntity);
    }

    @Override
    public int getViewDistance() {
        return BlockEntityRenderer.super.getViewDistance();
    }

    @Override
    public boolean shouldRender(FleshMortarEntity pBlockEntity, Vec3 pCameraPos) {
        return BlockEntityRenderer.super.shouldRender(pBlockEntity, pCameraPos);
    }

    public ResourceLocation getTextureLocation(FleshMortarEntity pEntity) {
        return Texture1;
    }
}
