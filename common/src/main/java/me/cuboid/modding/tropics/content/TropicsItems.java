package me.cuboid.modding.tropics.content;

import java.util.function.Function;
import java.util.function.Supplier;

import me.cuboid.modding.tropics.PlatformHelper;
import me.cuboid.modding.tropics.Tropics;
import net.minecraft.core.Direction;
import net.minecraft.core.Holder;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.dispenser.DispenseBehaviorIds;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.BoatItem;
import net.minecraft.world.item.HangingSignItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.StandingAndWallBlockItem;
import net.minecraft.world.item.component.TypedEntityData;
import net.minecraft.world.level.storage.loot.providers.number.ints.ContextIntProviders;

public final class TropicsItems {
	public static final Holder<Item> PALM_SIGN = register(
			"palm_sign",
			p -> new StandingAndWallBlockItem(TropicsBlocks.PALM_SIGN.value(), TropicsBlocks.PALM_WALL_SIGN.value(), Direction.DOWN, p),
			new Item.Properties()
					.useBlockDescriptionPrefix()
					.cookingFuel(ContextIntProviders.COOKING_TIME_WOOD_ITEMS_LARGE)
					.stacksTo(16)
					.signText()
	);
	public static final Holder<Item> PALM_HANGING_SIGN = register(
			"palm_hanging_sign",
			p -> new HangingSignItem(TropicsBlocks.PALM_HANGING_SIGN.value(), TropicsBlocks.PALM_WALL_HANGING_SIGN.value(), p),
			new Item.Properties()
					.useBlockDescriptionPrefix()
					.cookingFuel(ContextIntProviders.COOKING_TIME_HANGING_SIGNS)
					.stacksTo(16)
					.signText()
	);

	public static final Holder<Item> PALM_BOAT = register("palm_boat", BoatItem::new, boatProperties(() -> TropicsEntities.PALM_BOAT));
	public static final Holder<Item> PALM_CHEST_BOAT = register("palm_chest_boat", BoatItem::new, boatProperties(() -> TropicsEntities.PALM_CHEST_BOAT));

	private static Item.Properties boatProperties(Supplier<Holder<EntityType<?>>> type) {
		return new Item.Properties()
				.cookingFuel(ContextIntProviders.COOKING_TIME_BOATS)
				.stacksTo(1)
				.dispensed(DispenseBehaviorIds.BOAT)
				.delayedComponent(DataComponents.ENTITY_DATA, _ -> TypedEntityData.of(type.get().value(), new CompoundTag()));
	}

	public static final Holder<Item> COCONUT_SHELL = register("coconut_shell", Item::new, new Item.Properties().compostable(ContextIntProviders.COMPOSTABLE_LOW));
	public static final Holder<Item> CRACKED_COCONUT = register(
			"cracked_coconut", p -> new Item(p.usingConvertsTo(COCONUT_SHELL.value())),
			new Item.Properties()
					.food(new FoodProperties.Builder().nutrition(3).saturationModifier(1.2F).build())
					.compostable(ContextIntProviders.COMPOSTABLE_LOW_MEDIUM)
	);

	static <T extends Item> Holder<Item> register(String name, Function<Item.Properties, T> factory, Item.Properties properties) {
		Identifier id = Tropics.id(name);
		ResourceKey<Item> key = ResourceKey.create(Registries.ITEM, id);
		return PlatformHelper.INSTANCE.register(BuiltInRegistries.ITEM, id, () -> factory.apply(properties.setId(key)));
	}

	public static void init() {
	}
}
