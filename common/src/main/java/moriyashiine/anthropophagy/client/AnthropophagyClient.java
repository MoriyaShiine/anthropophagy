package moriyashiine.anthropophagy.client;

import moriyashiine.anthropophagy.client.event.CannibalNightVisionEvent;
import moriyashiine.anthropophagy.client.renderer.entity.PigluttonRenderer;
import moriyashiine.anthropophagy.client.renderer.entity.model.PigluttonModel;
import moriyashiine.anthropophagy.common.init.AnthropophagyEntityTypes;
import moriyashiine.strawberrylib.api.event.client.AddNightVisionScaleEvent;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.ModelLayerRegistry;

import static moriyashiine.strawberrylib.api.module.SLibClientRegistries.registerEntityRenderer;

public class AnthropophagyClient implements ClientModInitializer {
	@Override
	public void onInitializeClient() {
		initEntities();
		initEvents();
	}

	private void initEntities() {
		ModelLayerRegistry.registerModelLayer(PigluttonModel.MODEL_LAYER, PigluttonModel::createBodyLayer);
		registerEntityRenderer(AnthropophagyEntityTypes.PIGLUTTON, PigluttonRenderer::new);
	}

	private void initEvents() {
		AddNightVisionScaleEvent.EVENT.register(new CannibalNightVisionEvent());
	}
}
