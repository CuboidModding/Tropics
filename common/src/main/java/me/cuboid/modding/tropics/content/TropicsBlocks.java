package me.cuboid.modding.tropics.content;

import java.util.function.BiFunction;
import java.util.function.Function;

import me.cuboid.modding.tropics.PlatformHelper;
import me.cuboid.modding.tropics.Tropics;
import me.cuboid.modding.tropics.content.block.CoconutBlock;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;

public final class TropicsBlocks {
	public static final Holder<Block> COCONUT = registerWithItem("coconut", CoconutBlock::new, BlockItem::new,
			BlockBehaviour.Properties.of()
					.mapColor(MapColor.WOOD)
					.randomTicks()
					.strength(0.3F, 3.0F)
					.sound(SoundType.WOOD)
					.noOcclusion()
	);

	static <T extends Block> Holder<Block> registerWithItem(
			String name,
			Function<BlockBehaviour.Properties, T> factory,
			BiFunction<Block, Item.Properties, ? extends BlockItem> itemFactory,
			BlockBehaviour.Properties properties
	) {
		Holder<Block> block = register(name, factory, properties);
		TropicsItems.register(name, itemProperties -> itemFactory.apply(block.value(), itemProperties), new Item.Properties().useBlockDescriptionPrefix());
		return block;
	}

	static <T extends Block> Holder<Block> register(String name, Function<BlockBehaviour.Properties, T> factory, BlockBehaviour.Properties properties) {
		Identifier id = Tropics.id(name);
		ResourceKey<Block> key = ResourceKey.create(Registries.BLOCK, id);
		return PlatformHelper.INSTANCE.register(BuiltInRegistries.BLOCK, id, () -> factory.apply(properties.setId(key)));
	}

	public static void init() {
	}
}
