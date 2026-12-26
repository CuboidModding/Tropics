package me.cuboid.modding.tropics.content.palm;

import java.util.List;
import java.util.function.BiConsumer;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;

import me.cuboid.modding.tropics.PlatformHelper;
import me.cuboid.modding.tropics.Tropics;
import me.cuboid.modding.tropics.mixin.TrunkPlacerTypeAccessor;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.feature.TreeFeature;
import net.minecraft.world.level.levelgen.feature.foliageplacers.FoliagePlacer;
import net.minecraft.world.level.levelgen.feature.trunkplacers.TrunkPlacer;
import net.minecraft.world.level.levelgen.feature.trunkplacers.TrunkPlacerType;

public class PalmTrunkPlacer extends TrunkPlacer {
	public static final MapCodec<PalmTrunkPlacer> CODEC = RecordCodecBuilder.mapCodec(instance -> trunkPlacerParts(instance).apply(instance, PalmTrunkPlacer::new));
	public static final Holder<TrunkPlacerType<?>> TYPE = PlatformHelper.INSTANCE.register(
			BuiltInRegistries.TRUNK_PLACER_TYPE,
			Tropics.id("palm_trunk_placer"),
			() -> TrunkPlacerTypeAccessor.tropics$create(CODEC)
	);

	public PalmTrunkPlacer(int baseHeight, int heightRandA, int heightRandB) {
		super(baseHeight, heightRandA, heightRandB);
	}

	@Override
	protected TrunkPlacerType<?> type() {
		return TYPE.value();
	}

	@Override
	public List<FoliagePlacer.FoliageAttachment> placeTrunk(
			WorldGenLevel level,
			BiConsumer<BlockPos, BlockState> trunkSetter,
			RandomSource random,
			int treeHeight,
			BlockPos origin,
			TreeFeature tree
	) {
		placeBelowTrunkBlock(level, trunkSetter, random, origin.below(), tree);

		Direction leanDirection = Direction.Plane.HORIZONTAL.getRandomDirection(random);
		boolean leaning = false;
		BlockPos.MutableBlockPos logPos = origin.mutable();

		for (int y = 0; y < treeHeight; y++) {
			int yy = origin.getY() + y;
			if (y > 0 && random.nextInt(leaning ? 2 : 3) == 0) {
				logPos.set(logPos.getX() + leanDirection.getStepX(), yy, logPos.getZ() + leanDirection.getStepZ());
				leaning = true;
			} else {
				logPos.setY(yy);
			}

			this.placeLog(level, trunkSetter, random, logPos, tree);
		}

		return List.of(new FoliagePlacer.FoliageAttachment(logPos.above(), 0, false));
	}

	public static void init() {
	}
}
