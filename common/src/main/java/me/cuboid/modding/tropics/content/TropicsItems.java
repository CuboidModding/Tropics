package me.cuboid.modding.tropics.content;

import java.util.function.Function;

import me.cuboid.modding.tropics.PlatformHelper;
import me.cuboid.modding.tropics.Tropics;
import net.minecraft.core.Direction;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.HangingSignItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.StandingAndWallBlockItem;

public final class TropicsItems {
	public static final Holder<Item> PALM_SIGN = register(
			"palm_sign",
			p -> new StandingAndWallBlockItem(TropicsBlocks.PALM_SIGN.value(), TropicsBlocks.PALM_WALL_SIGN.value(), Direction.DOWN, p),
			new Item.Properties()
					.useBlockDescriptionPrefix()
					.stacksTo(16)
	);
	public static final Holder<Item> PALM_HANGING_SIGN = register(
			"palm_hanging_sign",
			p -> new HangingSignItem(TropicsBlocks.PALM_HANGING_SIGN.value(), TropicsBlocks.PALM_WALL_HANGING_SIGN.value(), p),
			new Item.Properties()
					.useBlockDescriptionPrefix()
					.stacksTo(16)
	);

	public static final Holder<Item> COCONUT_SHELL = register("coconut_shell", Item::new, new Item.Properties());
	public static final Holder<Item> CRACKED_COCONUT = register(
			"cracked_coconut", p -> new Item(p.usingConvertsTo(COCONUT_SHELL.value())),
			new Item.Properties().food(new FoodProperties.Builder().nutrition(3).saturationModifier(1.2F).build())
	);

	static <T extends Item> Holder<Item> register(String name, Function<Item.Properties, T> factory, Item.Properties properties) {
		Identifier id = Tropics.id(name);
		ResourceKey<Item> key = ResourceKey.create(Registries.ITEM, id);
		return PlatformHelper.INSTANCE.register(BuiltInRegistries.ITEM, id, () -> factory.apply(properties.setId(key)));
	}

	public static void init() {
	}
}
