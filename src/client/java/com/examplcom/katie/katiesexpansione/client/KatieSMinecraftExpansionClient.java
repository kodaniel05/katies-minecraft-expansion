package com.examplcom.katie.katiesexpansione.client;

import com.examplcom.katie.katiesexpansione.client.render.entity.RaccoonModel;
import com.examplcom.katie.katiesexpansione.client.render.entity.RaccoonModelLayers;
import com.examplcom.katie.katiesexpansione.client.render.entity.RaccoonRenderer;
import com.examplcom.katie.katiesexpansione.entity.ModEntityTypes;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.ModelLayerRegistry;

public class KatieSMinecraftExpansionClient implements ClientModInitializer {
	@Override
	public void onInitializeClient() {
		ModelLayerRegistry.registerModelLayer(RaccoonModelLayers.RACCOON, RaccoonModel::createBodyLayer);
		EntityRendererRegistry.register(ModEntityTypes.RACCOON, RaccoonRenderer::new);
	}
}
