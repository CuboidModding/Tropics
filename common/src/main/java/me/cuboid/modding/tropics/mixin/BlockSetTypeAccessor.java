package me.cuboid.modding.tropics.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

import net.minecraft.world.level.block.state.properties.BlockSetType;

@Mixin(BlockSetType.class)
public interface BlockSetTypeAccessor {
	@Invoker
	static BlockSetType callRegister(BlockSetType type) {
		throw new AbstractMethodError();
	}
}
