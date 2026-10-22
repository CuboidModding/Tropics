package me.cuboid.modding.tropics;

import me.cuboid.modding.tropics.content.TropicsBlocks;
import me.cuboid.modding.tropics.content.TropicsItems;
import me.cuboid.modding.tropics.content.TropicsMisc;
import net.minecraft.resources.Identifier;

public final class Tropics {
	public static final String ID = "tropics";

	public static void init() {
		TropicsMisc.init();
		TropicsItems.init();
		TropicsBlocks.init();
	}

	public static Identifier id(String path) {
		return Identifier.fromNamespaceAndPath(ID, path);
	}
}
