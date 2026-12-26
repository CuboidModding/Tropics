package me.cuboid.modding.tropics;

import net.minecraft.client.core.registries.BuiltInClientRegistries;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.renderer.entity.BoatRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.world.entity.vehicle.boat.AbstractBoat;

public final class TropicsClient {
	public static final ModelLayerLocation PALM_BOAT_LAYER = new ModelLayerLocation(Tropics.id("boat/palm"), "main");
	public static final ModelLayerLocation PALM_CHEST_BOAT_LAYER = new ModelLayerLocation(Tropics.id("chest_boat/palm"), "main");

	public static void init() {
		registerBoatRenderer("palm_boat", PALM_BOAT_LAYER);
		registerBoatRenderer("palm_chest_boat", PALM_CHEST_BOAT_LAYER);
	}

	private static void registerBoatRenderer(String name, ModelLayerLocation layer) {
		PlatformHelper.INSTANCE.register(
				BuiltInClientRegistries.ENTITY_RENDERER,
				Tropics.id(name),
				() -> (EntityRendererProvider<AbstractBoat>) context -> new BoatRenderer(context, layer)
		);
	}
}
