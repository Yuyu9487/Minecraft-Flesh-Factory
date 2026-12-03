package net.yuyu.FleshFactoryMod.entity.client;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.world.entity.Entity;
import net.yuyu.FleshFactoryMod.entity.animations.LivingFleshAnimation;
import net.yuyu.FleshFactoryMod.entity.custom.LivingFlesh;

public class LivingFleshModel<T extends Entity> extends HierarchicalModel<T> {
	private final ModelPart livingFlesh;
	private final ModelPart body;
	private final ModelPart head;
	private final ModelPart tail;

	public LivingFleshModel(ModelPart root) {
		this.livingFlesh = root.getChild("livingFlesh");
		this.body = this.livingFlesh.getChild("body");
		this.head = this.livingFlesh.getChild("head");
		this.tail = this.livingFlesh.getChild("tail");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition livingFlesh = partdefinition.addOrReplaceChild("livingFlesh", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition body = livingFlesh.addOrReplaceChild("body", CubeListBuilder.create().texOffs(0, 0).addBox(-5.0F, -4.0F, -5.0F, 10.0F, 8.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 4.0F, 0.0F));

		PartDefinition head = livingFlesh.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 18).addBox(-3.0F, -3.0F, -2.0F, 6.0F, 6.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 4.0F, -5.0F));

		PartDefinition tail = livingFlesh.addOrReplaceChild("tail", CubeListBuilder.create().texOffs(20, 18).addBox(-3.0F, -3.0F, -2.0F, 6.0F, 6.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 4.0F, 5.0F));

		return LayerDefinition.create(meshdefinition, 64, 64);
	}

	@Override
	public void setupAnim(Entity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
		this.root().getAllParts().forEach(ModelPart::resetPose);

		this.animateWalk(LivingFleshAnimation.LIVINGFLESHWALK, limbSwing, limbSwingAmount, 2f, 2.5f);
		this.animate(((LivingFlesh) entity).idleAnimationState, LivingFleshAnimation.LIVINGFLESHIDLE, ageInTicks, 1f);
	}

	@Override
	public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
		livingFlesh.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
	}

	@Override
	public ModelPart root() {
		return this.livingFlesh;
	}
}