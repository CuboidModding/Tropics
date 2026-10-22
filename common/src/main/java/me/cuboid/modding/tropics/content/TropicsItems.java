package me.cuboid.modding.tropics.content;

import java.util.function.Function;

import me.cuboid.modding.tropics.PlatformHelper;
import me.cuboid.modding.tropics.Tropics;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;

public final class TropicsItems {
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
