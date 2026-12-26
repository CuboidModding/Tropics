package me.cuboid.modding.tropics.fabric;

import me.cuboid.modding.tropics.Tropics;
import me.cuboid.modding.tropics.content.TropicsBlocks;
import me.cuboid.modding.tropics.content.TropicsFeatures;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.biome.v1.BiomeModifications;
import net.fabricmc.fabric.api.biome.v1.BiomeSelectors;
import net.fabricmc.fabric.api.item.v1.BlockTransformerHelper;
import net.fabricmc.fabric.api.registry.FlammableBlockRegistry;
import net.minecraft.tags.BiomeTags;
import net.minecraft.world.level.levelgen.GenerationStep;
import net.minecraft.world.level.levelgen.feature.stateproviders.CopyPropertiesProvider;

public final class TropicsFabric implements ModInitializer {
	@Override
	public void onInitialize() {
		Tropics.init();

		BlockTransformerHelper.registerStripping(TropicsBlocks.PALM_LOG.value(), new CopyPropertiesProvider(TropicsBlocks.STRIPPED_PALM_LOG.value()));
		BlockTransformerHelper.registerStripping(TropicsBlocks.PALM_WOOD.value(), new CopyPropertiesProvider(TropicsBlocks.STRIPPED_PALM_WOOD.value()));

		FlammableBlockRegistry flammables = FlammableBlockRegistry.getDefaultInstance();
		flammables.add(TropicsBlocks.PALM_PLANKS.value(), 5, 20);
		flammables.add(TropicsBlocks.PALM_SLAB.value(), 5, 20);
		flammables.add(TropicsBlocks.PALM_STAIRS.value(), 5, 20);
		flammables.add(TropicsBlocks.PALM_FENCE.value(), 5, 20);
		flammables.add(TropicsBlocks.PALM_FENCE_GATE.value(), 5, 20);
		flammables.add(TropicsBlocks.PALM_LOG.value(), 5, 5);
		flammables.add(TropicsBlocks.STRIPPED_PALM_LOG.value(), 5, 5);
		flammables.add(TropicsBlocks.PALM_WOOD.value(), 5, 5);
		flammables.add(TropicsBlocks.STRIPPED_PALM_WOOD.value(), 5, 5);
		flammables.add(TropicsBlocks.PALM_LEAVES.value(), 30, 60);
		flammables.add(TropicsBlocks.PALM_SHELF.value(), 30, 20);

		BiomeModifications.addFeature(BiomeSelectors.tag(BiomeTags.IS_BEACH), GenerationStep.Decoration.VEGETAL_DECORATION, TropicsFeatures.PALM_BEACH);
	}
}
