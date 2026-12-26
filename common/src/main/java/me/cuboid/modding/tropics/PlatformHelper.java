package me.cuboid.modding.tropics;

import java.util.Collection;
import java.util.ServiceLoader;
import java.util.function.Supplier;

import net.minecraft.core.Holder;
import net.minecraft.core.Registry;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntityType;

public interface PlatformHelper {
	PlatformHelper INSTANCE = ServiceLoader.load(PlatformHelper.class)
			.findFirst()
			.orElseThrow(() -> new NullPointerException("Failed to load platform helper"));

	<T, V extends T> Holder<T> register(Registry<T> registry, Identifier id, Supplier<V> valueSupplier);

	CreativeModeTab.Builder creativeTabBuilder();

	void addValidBlocks(BlockEntityType<?> type, Collection<Holder<Block>> blocks);
}
