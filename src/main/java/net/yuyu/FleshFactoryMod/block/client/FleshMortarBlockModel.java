package net.yuyu.FleshFactoryMod.block.client;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.world.entity.Entity;
import net.yuyu.FleshFactoryMod.block.entity.FleshMortarEntity;
import org.joml.Vector3f;

public class FleshMortarBlockModel<T extends Entity> extends EntityModel<T> {
	private final ModelPart fleshMortar;

	public FleshMortarBlockModel(ModelPart root) {
		this.fleshMortar = root.getChild("fleshMortar");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition fleshMortar = partdefinition.addOrReplaceChild("fleshMortar", CubeListBuilder.create(), PartPose.offset(8.0F, 24.0F, -8.0F));

		PartDefinition body = fleshMortar.addOrReplaceChild("body", CubeListBuilder.create().texOffs(0, 0)
						.addBox(-14.0F, -12.0F, 2.0F, 12.0F, 12.0F, 12.0F, new CubeDeformation(0.0F)),
				PartPose.offset(0f, 0f, 0f));

		PartDefinition head = fleshMortar.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 24)
				.addBox(-12.0F, -20.0F, 4.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)),
				PartPose.offset(0f, 0f, 0f));

		return LayerDefinition.create(meshdefinition, 64, 64);
	}

	@Override
	public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
		fleshMortar.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
	}

	@Override
	public void setupAnim(T pEntity, float pLimbSwing, float pLimbSwingAmount, float pAgeInTicks, float pNetHeadYaw, float pHeadPitch) {}

	public void animation(FleshMortarEntity entity, float pAgeInTicks){
		this.root().getAllParts().forEach(ModelPart::resetPose);
		double relativeGameTime = entity.getLevel().getGameTime() + pAgeInTicks + entity.getRenderOffset();
		float scale = (float)Math.sin(relativeGameTime / 10.0d) / 16.0f;
		float pos = scale * 8.0f;
		this.root().getChild("body").offsetScale(new Vector3f(scale, 0f, scale));
		this.root().getChild("body").offsetPos(new Vector3f(pos, 0f, -pos));
		this.root().getChild("head").offsetScale(new Vector3f(scale, 0f, scale));
		this.root().getChild("head").offsetPos(new Vector3f(pos, 0f, -pos));
	}

	public ModelPart root() {
		return fleshMortar;
	}

//	private void applyHeadRotation(FleshMortarEntity pEntity, float pNetHeadYaw, float pHeadPitch, float pAgeInTick) {
//		pNetHeadYaw = Mth.clamp(pNetHeadYaw, -30.0f, 30.0f);
//		pHeadPitch = Mth.clamp(pHeadPitch, -25.0f, 45.0f);
//
//		this.head.yRot = pNetHeadYaw * ((float)Math.PI / 180F);
//		this.heat.xRot = pHeadPitch * ((float)Math.PI / 180F);
//	}
}