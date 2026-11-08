package me.cuboid.modding.tropics.content;

import me.cuboid.modding.tropics.Tropics;
import net.minecraft.core.registries.Registries;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;

public final class TropicsItemTags {
	public static final TagKey<Item> PALM_LOGS = create("palm_logs");
	public static final TagKey<Item> PREVENTS_COCONUT_DAMAGE = create("prevents_coconut_damage");

	private static TagKey<Item> create(String name) {
		return TagKey.create(Registries.ITEM, Tropics.id(name));
	}
}
