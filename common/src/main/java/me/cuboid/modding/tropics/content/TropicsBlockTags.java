package me.cuboid.modding.tropics.content;

import me.cuboid.modding.tropics.Tropics;
import net.minecraft.core.registries.Registries;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.block.Block;

public final class TropicsBlockTags {
	public static final TagKey<Block> PALM_LOGS = create("palm_logs");
	public static final TagKey<Block> PREVENTS_COCONUT_CRACK = create("prevents_coconut_crack");

	private static TagKey<Block> create(String name) {
		return TagKey.create(Registries.BLOCK, Tropics.id(name));
	}
}
