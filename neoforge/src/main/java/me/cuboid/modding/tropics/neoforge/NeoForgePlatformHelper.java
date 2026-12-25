package me.cuboid.modding.tropics.neoforge;

import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.function.Supplier;

import me.cuboid.modding.tropics.PlatformHelper;
import net.minecraft.core.Holder;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.FireBlock;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.event.BlockEntityTypeAddBlocksEvent;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.RegisterEvent;

public class NeoForgePlatformHelper implements PlatformHelper {
	private static final Map<ResourceKey<? extends Registry<?>>, Collection<Runnable>> DEFERRED_REGISTRATIONS = new ConcurrentHashMap<>();
	private static final Map<BlockEntityType<?>, Collection<Holder<Block>>> ADDITIONAL_VALID_BLOCKS = new ConcurrentHashMap<>();

	@Override
	public <T, V extends T> Holder<T> register(Registry<T> registry, Identifier id, Supplier<V> valueSupplier) {
		ResourceKey<T> key = ResourceKey.create(registry.key(), id);
		DEFERRED_REGISTRATIONS.computeIfAbsent(registry.key(), _ -> new ConcurrentLinkedQueue<>())
				.add(() -> Registry.register(registry, id, valueSupplier.get()));
		return DeferredHolder.create(key);
	}

	@Override
	public void addValidBlocks(BlockEntityType<?> type, List<Holder<Block>> blocks) {
		ADDITIONAL_VALID_BLOCKS.computeIfAbsent(type, _ -> new ConcurrentLinkedQueue<>()).addAll(blocks);
	}

	@Override
	public void setFlammable(Holder<Block> block, int igniteOdds, int burnOdds) {
		DEFERRED_REGISTRATIONS.computeIfAbsent(Registries.BLOCK, _ -> new ConcurrentLinkedQueue<>())
				.add(() -> ((FireBlock) Blocks.FIRE).setFlammable(block.value(), igniteOdds, burnOdds));
	}

	@SubscribeEvent
	private static void onRegister(RegisterEvent event) {
		DEFERRED_REGISTRATIONS.getOrDefault(event.getRegistry().key(), Collections.emptyList()).forEach(Runnable::run);
	}

	@SubscribeEvent
	private static void onAddBlocksToBlockEntityTypes(BlockEntityTypeAddBlocksEvent event) {
		ADDITIONAL_VALID_BLOCKS.forEach((type, blocks) -> event.modify(type, blocks.stream().map(Holder::value).toArray(Block[]::new)));
	}
}
