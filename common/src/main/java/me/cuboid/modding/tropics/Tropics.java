package me.cuboid.modding.tropics;

import me.cuboid.modding.tropics.content.TropicsBlocks;
import me.cuboid.modding.tropics.content.TropicsEntities;
import me.cuboid.modding.tropics.content.TropicsFeatures;
import me.cuboid.modding.tropics.content.TropicsItems;
import me.cuboid.modding.tropics.content.TropicsMisc;
import me.cuboid.modding.tropics.content.TropicsSounds;
import net.minecraft.resources.Identifier;

public final class Tropics {
	public static final String ID = "tropics";

	public static void init() {
		TropicsMisc.init();
		TropicsSounds.init();
		TropicsItems.init();
		TropicsEntities.init();
		TropicsBlocks.init();
		TropicsFeatures.init();
	}

	public static Identifier id(String path) {
		return Identifier.fromNamespaceAndPath(ID, path);
	}
}
