package me.cuboid.modding.tropics.fabric;

import java.util.function.Supplier;

import me.cuboid.modding.tropics.PlatformHelper;
import net.minecraft.core.Holder;
import net.minecraft.core.Registry;
import net.minecraft.resources.Identifier;

public class FabricPlatformHelper implements PlatformHelper {
	@Override
	public <T, V extends T> Holder<T> register(Registry<T> registry, Identifier id, Supplier<V> valueSupplier) {
		return Registry.registerForHolder(registry, id, valueSupplier.get());
	}
}
