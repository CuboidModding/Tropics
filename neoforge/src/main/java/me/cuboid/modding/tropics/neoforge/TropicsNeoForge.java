package me.cuboid.modding.tropics.neoforge;

import me.cuboid.modding.tropics.Tropics;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;

@Mod(Tropics.ID)
public final class TropicsNeoForge {
	public TropicsNeoForge(IEventBus modBus) {
		modBus.register(NeoForgePlatformHelper.class);
		Tropics.init();
	}
}
