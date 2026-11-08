package me.cuboid.modding.tropics.content;

import me.cuboid.modding.tropics.Tropics;
import me.cuboid.modding.tropics.mixin.BlockSetTypeAccessor;
import me.cuboid.modding.tropics.mixin.WoodTypeAccessor;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.damagesource.DamageType;
import net.minecraft.world.level.block.state.properties.BlockSetType;
import net.minecraft.world.level.block.state.properties.WoodType;

public final class TropicsMisc {
	private static final Identifier palmTypeId = Tropics.id("palm");
	public static final BlockSetType PALM_BLOCK_SET_TYPE = BlockSetTypeAccessor.callRegister(new BlockSetType(palmTypeId.toString()));
	public static final WoodType PALM_WOOD_TYPE = WoodTypeAccessor.callRegister(new WoodType(palmTypeId.toString(), PALM_BLOCK_SET_TYPE));

	public static final ResourceKey<DamageType> COCONUT_DAMAGE_TYPE = ResourceKey.create(Registries.DAMAGE_TYPE, Tropics.id("coconut"));

	public static void init() {
	}
}
