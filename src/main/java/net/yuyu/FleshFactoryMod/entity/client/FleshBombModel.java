package net.yuyu.FleshFactoryMod.entity.client;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.world.entity.Entity;

public class FleshBombModel<T extends Entity> extends HierarchicalModel<T> {
	private final ModelPart flesh_bomb;

	public FleshBombModel(ModelPart root) {
		this.flesh_bomb = root.getChild("flesh_bomb");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition flesh_bomb = partdefinition.addOrReplaceChild("flesh_bomb",
				CubeListBuilder.create().texOffs(4, 0)
						.mirror()
						.addBox(-2.9329F, -2.2565F, -3.5404F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F))
						.mirror(false),
				PartPose.offset(-0.0671F, 14.7565F, 0.5404F));

		PartDefinition flesh_bomb2 = flesh_bomb.addOrReplaceChild("flesh_bomb2",
				CubeListBuilder.create().texOffs(8, 16)
						.addBox(-2.0F, -2.0F, -2.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-0.4758F, 0.2435F, 1.0809F, 0.0F, 0.7854F, 0.0F));

		PartDefinition flesh_bomb3 = flesh_bomb.addOrReplaceChild("flesh_bomb3",
				CubeListBuilder.create().texOffs(0, 8)
						.addBox(-2.0F, -2.0F, -2.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(1.4086F, 0.013F, 0.4596F, 0.0F, 0.0F, 0.3927F));

		return LayerDefinition.create(meshdefinition, 32, 32);
	}

	@Override
	public void setupAnim(Entity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {

	}

	@Override
	public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
		flesh_bomb.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
	}

	@Override
	public ModelPart root() {
		return flesh_bomb;
	}

}