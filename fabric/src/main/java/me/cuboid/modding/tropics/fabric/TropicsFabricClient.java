package me.cuboid.modding.tropics.fabric;

import me.cuboid.modding.tropics.TropicsClient;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.ModelLayerRegistry;
import net.minecraft.client.model.object.boat.BoatModel;

public final class TropicsFabricClient implements ClientModInitializer {
	@Override
	public void onInitializeClient() {
		TropicsClient.init();

		ModelLayerRegistry.registerModelLayer(TropicsClient.PALM_BOAT_LAYER, BoatModel::createBoatModel);
		ModelLayerRegistry.registerModelLayer(TropicsClient.PALM_CHEST_BOAT_LAYER, BoatModel::createChestBoatModel);
	}
}
