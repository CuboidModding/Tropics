package me.cuboid.modding.tropics.fabric;

import me.cuboid.modding.tropics.Tropics;
import me.cuboid.modding.tropics.content.TropicsBlocks;
import me.cuboid.modding.tropics.content.TropicsItems;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.registry.CompostableRegistry;
import net.fabricmc.fabric.api.registry.StrippableBlockRegistry;

public final class TropicsFabric implements ModInitializer {
	@Override
	public void onInitialize() {
		Tropics.init();

		StrippableBlockRegistry.register(TropicsBlocks.PALM_LOG.value(), TropicsBlocks.STRIPPED_PALM_LOG.value());
		StrippableBlockRegistry.register(TropicsBlocks.PALM_WOOD.value(), TropicsBlocks.STRIPPED_PALM_WOOD.value());
		CompostableRegistry.INSTANCE.add(TropicsBlocks.PALM_LEAVES.value(), 0.3F);
		CompostableRegistry.INSTANCE.add(TropicsItems.COCONUT_SHELL.value(), 0.3F);
		CompostableRegistry.INSTANCE.add(TropicsItems.CRACKED_COCONUT.value(), 0.5F);
		CompostableRegistry.INSTANCE.add(TropicsBlocks.COCONUT.value(), 0.65F);
	}
}
