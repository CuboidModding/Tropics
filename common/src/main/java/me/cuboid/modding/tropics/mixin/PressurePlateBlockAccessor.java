package me.cuboid.modding.tropics.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

import net.minecraft.world.level.block.PressurePlateBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.properties.BlockSetType;

@Mixin(PressurePlateBlock.class)
public interface PressurePlateBlockAccessor {
	@Invoker("<init>")
	static PressurePlateBlock tropics$create(BlockSetType type, BlockBehaviour.Properties properties) {
		throw new AbstractMethodError();
	}
}
