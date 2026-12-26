package me.cuboid.modding.tropics.content.palm;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;

import me.cuboid.modding.tropics.PlatformHelper;
import me.cuboid.modding.tropics.Tropics;
import me.cuboid.modding.tropics.mixin.FoliagePlacerTypeAccessor;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.util.RandomSource;
import net.minecraft.util.valueproviders.IntProvider;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.levelgen.feature.TreeFeature;
import net.minecraft.world.level.levelgen.feature.foliageplacers.FoliagePlacer;
import net.minecraft.world.level.levelgen.feature.foliageplacers.FoliagePlacerType;

public class PalmFoliagePlacer extends FoliagePlacer {
	public static final MapCodec<PalmFoliagePlacer> CODEC = RecordCodecBuilder.mapCodec(instance -> foliagePlacerParts(instance).apply(instance, PalmFoliagePlacer::new));
	public static final Holder<FoliagePlacerType<?>> TYPE = PlatformHelper.INSTANCE.register(
			BuiltInRegistries.FOLIAGE_PLACER_TYPE,
			Tropics.id("palm_foliage_placer"),
			() -> FoliagePlacerTypeAccessor.tropics$create(CODEC)
	);

	public PalmFoliagePlacer(IntProvider radius, IntProvider offset) {
		super(radius, offset);
	}

	@Override
	protected FoliagePlacerType<?> type() {
		return TYPE.value();
	}

	@Override
	protected void createFoliage(
			WorldGenLevel level,
			FoliageSetter foliageSetter,
			RandomSource random,
			TreeFeature tree,
			int treeHeight,
			FoliageAttachment foliageAttachment,
			int foliageHeight,
			int leafRadius,
			int offset
	) {
		BlockPos hub = foliageAttachment.pos().above(offset);
		tryPlaceLeaf(level, foliageSetter, random, tree, hub);
		for (Direction direction : Direction.Plane.HORIZONTAL) {
			placeFrond(level, foliageSetter, random, tree, hub, direction, leafRadius + foliageAttachment.radiusOffsetXZ());
		}

		BlockPos apex = hub.above();
		boolean hasApex = tryPlaceLeaf(level, foliageSetter, random, tree, apex);
		for (Direction direction : Direction.Plane.HORIZONTAL) {
			if (hasApex) {
				tryPlaceLeaf(level, foliageSetter, random, tree, apex.relative(direction));
			}
			tryPlaceLeaf(level, foliageSetter, random, tree, hub.relative(direction).relative(direction.getClockWise()));
		}
	}

	private static void placeFrond(
			WorldGenLevel level,
			FoliageSetter foliageSetter,
			RandomSource random,
			TreeFeature tree,
			BlockPos hub,
			Direction direction,
			int length
	) {
		for (int i = 1; i < length; i++) {
			if (!tryPlaceLeaf(level, foliageSetter, random, tree, hub.relative(direction, i))) {
				return;
			}
		}

		BlockPos aboveTip = hub.relative(direction, length);
		if (TreeFeature.validTreePos(level, aboveTip)) {
			BlockPos tip = aboveTip.below();
			tryPlaceLeaf(level, foliageSetter, random, tree, tip.relative(direction.getOpposite()));
			tryPlaceLeaf(level, foliageSetter, random, tree, tip);
		}
	}

	@Override
	public int foliageHeight(RandomSource random, int treeHeight, TreeFeature tree) {
		return 0;
	}

	@Override
	protected boolean shouldSkipLocation(RandomSource random, int dx, int y, int dz, int currentRadius, boolean doubleTrunk) {
		return false;
	}

	public static void init() {
	}
}
