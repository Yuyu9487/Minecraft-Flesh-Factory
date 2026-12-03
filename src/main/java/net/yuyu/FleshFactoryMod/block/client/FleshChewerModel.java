package net.yuyu.FleshFactoryMod.block.client;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.world.entity.Entity;
import net.yuyu.FleshFactoryMod.block.animation.FleshChewerAnimation;
import net.yuyu.FleshFactoryMod.block.entity.FleshChewerEntity;

public class FleshChewerModel<T extends Entity> extends HierarchicalModel<T> {
	private final ModelPart body;
	private final ModelPart teeth1;
	private final ModelPart teeth2;

	public FleshChewerModel(ModelPart root) {
		this.body = root.getChild("body");
		this.teeth1 = this.body.getChild("teeth1");
		this.teeth2 = this.body.getChild("teeth2");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition body = partdefinition.addOrReplaceChild("body", CubeListBuilder.create().addBox(0,0,0,0,0,0, new CubeDeformation(0.0F)), PartPose.offset(8.0F, 23.0F, 8.0F));

		PartDefinition teeth1 = body.addOrReplaceChild("teeth1", CubeListBuilder.create().texOffs(0, 32).addBox(-5.5F, -1.5F, -2.0F, 11.0F, 3.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -7.5F, 4.0F));

		PartDefinition teeth2 = body.addOrReplaceChild("teeth2", CubeListBuilder.create().texOffs(30, 32).addBox(-5.5F, -1.5F, -2.0F, 11.0F, 3.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -7.5F, -4.0F));

		return LayerDefinition.create(meshdefinition, 64, 64);
	}

	@Override
	public void setupAnim(T pEntity, float pLimbSwing, float pLimbSwingAmount, float pAgeInTicks, float pNetHeadYaw, float pHeadPitch) {}

	public void animation(FleshChewerEntity pEntity, float pAgeInTicks) {
		this.root().getAllParts().forEach(ModelPart::resetPose);
		float relativeGameTime = pEntity.getLevel().getGameTime() + pAgeInTicks;
		this.animate(pEntity.idleAnimationState, FleshChewerAnimation.IDLE, relativeGameTime, 1f);
		this.animate(pEntity.eatingAnimationState, FleshChewerAnimation.EATING, relativeGameTime, 1f);
	}

	@Override
	public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
		root().render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
	}

	@Override
	public ModelPart root() {
		return body;
	}
}