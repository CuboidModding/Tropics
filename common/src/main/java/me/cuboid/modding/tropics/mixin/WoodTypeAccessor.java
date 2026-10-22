package me.cuboid.modding.tropics.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

import net.minecraft.world.level.block.state.properties.WoodType;

@Mixin(WoodType.class)
public interface WoodTypeAccessor {
	@Invoker
	static WoodType callRegister(WoodType type) {
		throw new AbstractMethodError();
	}
}
