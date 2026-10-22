package me.cuboid.modding.tropics.fabric;

import me.cuboid.modding.tropics.Tropics;
import net.fabricmc.api.ModInitializer;

public final class TropicsFabric implements ModInitializer {
	@Override
	public void onInitialize() {
		Tropics.init();
	}
}
