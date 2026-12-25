package me.cuboid.modding.tropics.fabric;

import java.util.List;
import java.util.function.Supplier;

import me.cuboid.modding.tropics.PlatformHelper;
import net.fabricmc.fabric.api.registry.FlammableBlockRegistry;
import net.minecraft.core.Holder;
import net.minecraft.core.Registry;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntityType;

public class FabricPlatformHelper implements PlatformHelper {
	@Override
	public <T, V extends T> Holder<T> register(Registry<T> registry, Identifier id, Supplier<V> valueSupplier) {
		return Registry.registerForHolder(registry, id, valueSupplier.get());
	}

	@Override
	public void addValidBlocks(BlockEntityType<?> type, List<Holder<Block>> blocks) {
		blocks.forEach(block -> type.addValidBlock(block.value()));
	}

	@Override
	public void setFlammable(Holder<Block> block, int igniteOdds, int burnOdds) {
		FlammableBlockRegistry.getDefaultInstance().add(block.value(), igniteOdds, burnOdds);
	}
}
