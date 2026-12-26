package me.cuboid.modding.tropics.content;

import me.cuboid.modding.tropics.Tropics;
import me.cuboid.modding.tropics.content.coconut.CoconutDecorator;
import me.cuboid.modding.tropics.content.palm.PalmFoliagePlacer;
import me.cuboid.modding.tropics.content.palm.PalmTrunkPlacer;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.util.random.WeightedList;
import net.minecraft.world.level.block.grower.TreeGrower;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.placement.PlacedFeature;

public final class TropicsFeatures {
	public static final ResourceKey<Feature> PALM = key("palm");
	public static final TreeGrower PALM_TREE_GROWER = new TreeGrower(WeightedList.of(PALM), WeightedList.of(), WeightedList.of(), PALM);
	public static final ResourceKey<PlacedFeature> PALM_BEACH = placedKey("palm_beach");

	public static ResourceKey<Feature> key(String name) {
		return ResourceKey.create(Registries.FEATURE, Tropics.id(name));
	}

	public static ResourceKey<PlacedFeature> placedKey(String name) {
		return ResourceKey.create(Registries.PLACED_FEATURE, Tropics.id(name));
	}

	public static void init() {
		PalmTrunkPlacer.init();
		PalmFoliagePlacer.init();
		CoconutDecorator.init();
	}
}
