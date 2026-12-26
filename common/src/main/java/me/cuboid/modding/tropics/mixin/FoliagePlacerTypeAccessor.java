package me.cuboid.modding.tropics.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

import com.mojang.serialization.MapCodec;

import net.minecraft.world.level.levelgen.feature.foliageplacers.FoliagePlacer;
import net.minecraft.world.level.levelgen.feature.foliageplacers.FoliagePlacerType;

@Mixin(FoliagePlacerType.class)
public interface FoliagePlacerTypeAccessor {
	@Invoker("<init>")
	static <P extends FoliagePlacer> FoliagePlacerType<P> tropics$create(MapCodec<P> codec) {
		throw new AbstractMethodError();
	}
}
