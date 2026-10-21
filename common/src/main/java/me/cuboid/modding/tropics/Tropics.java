package me.cuboid.modding.tropics;

import net.minecraft.resources.Identifier;

public final class Tropics {
	public static final String ID = "tropics";

	private Tropics() {
	}

	public static Identifier id(String path) {
		return Identifier.fromNamespaceAndPath(ID, path);
	}
}
