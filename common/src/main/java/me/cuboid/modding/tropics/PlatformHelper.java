package me.cuboid.modding.tropics;

import java.util.ServiceLoader;
import java.util.function.Supplier;

import net.minecraft.core.Holder;
import net.minecraft.core.Registry;
import net.minecraft.resources.Identifier;

public interface PlatformHelper {
	PlatformHelper INSTANCE = ServiceLoader.load(PlatformHelper.class)
			.findFirst()
			.orElseThrow(() -> new NullPointerException("Failed to load platform helper"));

	<T, V extends T> Holder<T> register(Registry<T> registry, Identifier id, Supplier<V> valueSupplier);
}
