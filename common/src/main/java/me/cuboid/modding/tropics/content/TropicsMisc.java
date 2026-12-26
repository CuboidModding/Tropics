package me.cuboid.modding.tropics.content;

import me.cuboid.modding.tropics.Tropics;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.damagesource.DamageType;
import net.minecraft.world.level.block.state.properties.BlockSetType;
import net.minecraft.world.level.block.state.properties.WoodType;

public final class TropicsMisc {
	public static final BlockSetType PALM_BLOCK_SET_TYPE = BlockSetType.DEFAULT_WOOD;
	public static final WoodType PALM_WOOD_TYPE = new WoodType(Tropics.id("palm").toString(), PALM_BLOCK_SET_TYPE);

	public static final ResourceKey<DamageType> COCONUT_DAMAGE_TYPE = ResourceKey.create(Registries.DAMAGE_TYPE, Tropics.id("coconut"));

	public static void init() {
	}
}
