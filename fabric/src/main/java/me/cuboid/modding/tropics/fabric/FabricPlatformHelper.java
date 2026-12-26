package me.cuboid.modding.tropics.fabric;

import java.util.Collection;
import java.util.function.Supplier;

import me.cuboid.modding.tropics.PlatformHelper;
import net.fabricmc.fabric.api.creativetab.v1.FabricCreativeModeTab;
import net.minecraft.core.Holder;
import net.minecraft.core.Registry;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntityType;

public class FabricPlatformHelper implements PlatformHelper {
	@Override
	public <T, V extends T> Holder<T> register(Registry<T> registry, Identifier id, Supplier<V> valueSupplier) {
		return Registry.registerForHolder(registry, id, valueSupplier.get());
	}

	@Override
	public CreativeModeTab.Builder creativeTabBuilder() {
		return FabricCreativeModeTab.builder();
	}

	@Override
	public void addValidBlocks(BlockEntityType<?> type, Collection<Holder<Block>> blocks) {
		for (Holder<Block> block : blocks) {
			type.addValidBlock(block.value());
		}
	}
}
