package me.cuboid.modding.tropics.neoforge;

import java.util.Collection;
import java.util.Collections;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.function.Supplier;

import me.cuboid.modding.tropics.PlatformHelper;
import net.minecraft.core.Holder;
import net.minecraft.core.Registry;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.RegisterEvent;

public class NeoForgePlatformHelper implements PlatformHelper {
	private static final Map<ResourceKey<? extends Registry<?>>, Collection<Runnable>> DEFERRED_REGISTRATIONS = new ConcurrentHashMap<>();

	@Override
	public <T, V extends T> Holder<T> register(Registry<T> registry, Identifier id, Supplier<V> valueSupplier) {
		ResourceKey<T> key = ResourceKey.create(registry.key(), id);
		DEFERRED_REGISTRATIONS.computeIfAbsent(registry.key(), _ -> new ConcurrentLinkedQueue<>())
				.add(() -> Registry.register(registry, id, valueSupplier.get()));
		return DeferredHolder.create(key);
	}

	@SubscribeEvent
	private static void onRegister(RegisterEvent event) {
		DEFERRED_REGISTRATIONS.getOrDefault(event.getRegistry().key(), Collections.emptyList()).forEach(Runnable::run);
	}
}
