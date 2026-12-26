package me.cuboid.modding.tropics.content.coconut;

import com.mojang.serialization.MapCodec;

import me.cuboid.modding.tropics.PlatformHelper;
import me.cuboid.modding.tropics.Tropics;
import me.cuboid.modding.tropics.content.TropicsBlocks;
import me.cuboid.modding.tropics.mixin.TreeDecoratorTypeAccessor;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.levelgen.feature.treedecorators.TreeDecorator;
import net.minecraft.world.level.levelgen.feature.treedecorators.TreeDecoratorType;

public class CoconutDecorator extends TreeDecorator {
	public static final CoconutDecorator INSTANCE = new CoconutDecorator();
	public static final MapCodec<CoconutDecorator> CODEC = MapCodec.unit(INSTANCE);

	public static final Holder<TreeDecoratorType<?>> TYPE = PlatformHelper.INSTANCE.register(
			BuiltInRegistries.TREE_DECORATOR_TYPE,
			Tropics.id("coconut"),
			() -> TreeDecoratorTypeAccessor.tropics$create(CODEC)
	);

	private CoconutDecorator() {
	}

	@Override
	protected TreeDecoratorType<?> type() {
		return TYPE.value();
	}

	@Override
	public void place(Context context) {
		if (context.logs().isEmpty()) {
			return;
		}

		BlockPos topLog = context.logs().getLast();
		for (Direction direction : Direction.Plane.HORIZONTAL) {
			BlockPos pos = topLog.relative(direction);
			if (context.isReplaceable(pos)) {
				context.setBlock(pos, TropicsBlocks.COCONUT.value().defaultBlockState()
						.setValue(CoconutBlock.ATTACHED, true)
						.setValue(CoconutBlock.FACING, direction));
			}
		}
	}

	public static void init() {
	}
}
