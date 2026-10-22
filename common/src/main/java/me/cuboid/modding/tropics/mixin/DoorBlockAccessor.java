package me.cuboid.modding.tropics.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

import net.minecraft.world.level.block.DoorBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.properties.BlockSetType;

@Mixin(DoorBlock.class)
public interface DoorBlockAccessor {
	@Invoker("<init>")
	static DoorBlock tropics$create(BlockSetType type, BlockBehaviour.Properties properties) {
		throw new AbstractMethodError();
	}
}
