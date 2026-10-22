package me.cuboid.modding.tropics.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

import net.minecraft.world.level.block.ButtonBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.properties.BlockSetType;

@Mixin(ButtonBlock.class)
public interface ButtonBlockAccessor {
	@Invoker("<init>")
	static ButtonBlock tropics$create(BlockSetType type, int ticksToStayPressed, BlockBehaviour.Properties properties) {
		throw new AbstractMethodError();
	}
}
