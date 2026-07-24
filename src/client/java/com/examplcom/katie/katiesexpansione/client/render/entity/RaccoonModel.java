package com.examplcom.katie.katiesexpansione.client.render.entity;

import net.minecraft.client.model.QuadrupedModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.util.Mth;

public class RaccoonModel extends QuadrupedModel<RaccoonRenderState> {
    private final ModelPart tail;

    public RaccoonModel(ModelPart root) {
        super(root);
        this.tail = root.getChild("tail");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition meshDefinition = new MeshDefinition();
        PartDefinition root = meshDefinition.getRoot();

        PartDefinition head = root.addOrReplaceChild(
                "head",
                CubeListBuilder.create()
                        .texOffs(0, 0)
                        .addBox(-3.0f, -4.0f, -5.0f, 6.0f, 5.0f, 5.0f),
                PartPose.offset(0.0f, 17.0f, -7.0f)
        );

        head.addOrReplaceChild(
                "snout",
                CubeListBuilder.create()
                        .texOffs(22, 0)
                        .addBox(-2.0f, -1.5f, -3.0f, 4.0f, 2.0f, 3.0f),
                PartPose.offset(0.0f, -0.5f, -5.0f)
        );

        head.addOrReplaceChild(
                "right_ear",
                CubeListBuilder.create()
                        .texOffs(0, 10)
                        .addBox(-1.0f, -2.0f, -0.5f, 2.0f, 2.0f, 1.0f),
                PartPose.offset(-2.25f, -3.5f, -2.0f)
        );

        head.addOrReplaceChild(
                "left_ear",
                CubeListBuilder.create()
                        .texOffs(6, 10)
                        .addBox(-1.0f, -2.0f, -0.5f, 2.0f, 2.0f, 1.0f),
                PartPose.offset(2.25f, -3.5f, -2.0f)
        );

        root.addOrReplaceChild(
                "body",
                CubeListBuilder.create()
                        .texOffs(0, 16)
                        .addBox(-4.0f, -4.0f, -8.0f, 8.0f, 6.0f, 12.0f),
                PartPose.offset(0.0f, 18.0f, 0.0f)
        );

        CubeListBuilder leg = CubeListBuilder.create()
                .texOffs(40, 0)
                .addBox(-1.0f, 0.0f, -1.0f, 2.0f, 5.0f, 2.0f);

        root.addOrReplaceChild("right_hind_leg", leg, PartPose.offset(-2.5f, 19.0f, 3.0f));
        root.addOrReplaceChild("left_hind_leg", leg, PartPose.offset(2.5f, 19.0f, 3.0f));
        root.addOrReplaceChild("right_front_leg", leg, PartPose.offset(-2.5f, 19.0f, -5.0f));
        root.addOrReplaceChild("left_front_leg", leg, PartPose.offset(2.5f, 19.0f, -5.0f));

        root.addOrReplaceChild(
                "tail",
                CubeListBuilder.create()
                        .texOffs(0, 34)
                        .addBox(-2.0f, -2.0f, 0.0f, 4.0f, 4.0f, 11.0f, CubeDeformation.NONE),
                PartPose.offsetAndRotation(0.0f, 16.0f, 4.0f, 0.55f, 0.0f, 0.0f)
        );

        return LayerDefinition.create(meshDefinition, 64, 64);
    }

    @Override
    public void setupAnim(RaccoonRenderState state) {
        super.setupAnim(state);
        this.tail.xRot = 0.55f + Mth.cos(state.walkAnimationPos * 0.6662f) * 0.18f * state.walkAnimationSpeed;
        this.tail.yRot = Mth.cos(state.walkAnimationPos * 0.3331f) * 0.2f * state.walkAnimationSpeed;
    }
}
