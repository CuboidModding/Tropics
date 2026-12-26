package me.cuboid.modding.tropics.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

import com.mojang.serialization.MapCodec;

import net.minecraft.world.level.levelgen.feature.treedecorators.TreeDecorator;
import net.minecraft.world.level.levelgen.feature.treedecorators.TreeDecoratorType;

@Mixin(TreeDecoratorType.class)
public interface TreeDecoratorTypeAccessor {
	@Invoker("<init>")
	static <P extends TreeDecorator> TreeDecoratorType<P> tropics$create(MapCodec<P> codec) {
		throw new AbstractMethodError();
	}
}
