package com.examplcom.katie.katiesexpansione.client.render.entity;

import com.examplcom.katie.katiesexpansione.KatieSMinecraftExpansion;
import com.examplcom.katie.katiesexpansione.entity.RaccoonEntity;

import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.Identifier;

public class RaccoonRenderer extends MobRenderer<RaccoonEntity, RaccoonRenderState, RaccoonModel> {
    private static final Identifier TEXTURE = KatieSMinecraftExpansion.id("textures/entity/raccoon/raccoon.png");

    public RaccoonRenderer(EntityRendererProvider.Context context) {
        super(context, new RaccoonModel(context.bakeLayer(RaccoonModelLayers.RACCOON)), 0.35f);
    }

    @Override
    public RaccoonRenderState createRenderState() {
        return new RaccoonRenderState();
    }

    @Override
    public Identifier getTextureLocation(RaccoonRenderState renderState) {
        return TEXTURE;
    }
}
