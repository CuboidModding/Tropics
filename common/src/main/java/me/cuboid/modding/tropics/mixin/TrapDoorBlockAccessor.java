package me.cuboid.modding.tropics.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

import net.minecraft.world.level.block.TrapDoorBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.properties.BlockSetType;

@Mixin(TrapDoorBlock.class)
public interface TrapDoorBlockAccessor {
	@Invoker("<init>")
	static TrapDoorBlock tropics$create(BlockSetType type, BlockBehaviour.Properties properties) {
		throw new AbstractMethodError();
	}
}
