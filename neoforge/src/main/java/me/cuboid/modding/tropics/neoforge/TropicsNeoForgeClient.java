package me.cuboid.modding.tropics.neoforge;

import me.cuboid.modding.tropics.Tropics;
import me.cuboid.modding.tropics.TropicsClient;
import net.minecraft.client.model.object.boat.BoatModel;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;

@Mod(value = Tropics.ID, dist = Dist.CLIENT)
public final class TropicsNeoForgeClient {
	public TropicsNeoForgeClient(IEventBus modBus) {
		TropicsClient.init();

		modBus.addListener((EntityRenderersEvent.RegisterLayerDefinitions event) -> {
			event.registerLayerDefinition(TropicsClient.PALM_BOAT_LAYER, BoatModel::createBoatModel);
			event.registerLayerDefinition(TropicsClient.PALM_CHEST_BOAT_LAYER, BoatModel::createChestBoatModel);
		});
	}
}
