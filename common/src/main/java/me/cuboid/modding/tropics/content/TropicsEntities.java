package me.cuboid.modding.tropics.content;

import me.cuboid.modding.tropics.PlatformHelper;
import me.cuboid.modding.tropics.Tropics;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.entity.vehicle.boat.Boat;
import net.minecraft.world.entity.vehicle.boat.ChestBoat;

public final class TropicsEntities {
	public static final Holder<EntityType<?>> PALM_BOAT = TropicsEntities.<Boat>registerBoat(
			"palm_boat",
			(type, level) -> new Boat(type, level, TropicsItems.PALM_BOAT::value)
	);
	public static final Holder<EntityType<?>> PALM_CHEST_BOAT = TropicsEntities.<ChestBoat>registerBoat(
			"palm_chest_boat",
			(type, level) -> new ChestBoat(type, level, TropicsItems.PALM_CHEST_BOAT::value)
	);

	private static <T extends Entity> Holder<EntityType<?>> registerBoat(String name, EntityType.EntityFactory<T> factory) {
		Identifier id = Tropics.id(name);
		ResourceKey<EntityType<?>> key = ResourceKey.create(Registries.ENTITY_TYPE, id);
		return PlatformHelper.INSTANCE.register(BuiltInRegistries.ENTITY_TYPE, id, () -> EntityType.Builder.of(factory, MobCategory.MISC)
				.noLootTable()
				.sized(1.375F, 0.5625F)
				.eyeHeight(0.5625F)
				.clientTrackingRange(10)
				.build(key));
	}

	public static void init() {
	}
}
