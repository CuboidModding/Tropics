package me.cuboid.modding.tropics.content.block;

import java.util.Map;

import com.google.common.collect.ImmutableMap;
import com.mojang.serialization.MapCodec;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.RandomSource;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.item.FallingBlockEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.ScheduledTickAccess;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.Fallable;
import net.minecraft.world.level.block.FallingBlock;
import net.minecraft.world.level.block.SimpleWaterloggedBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.block.state.properties.EnumProperty;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.level.material.Fluids;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

// import me.maximumpower55.tropics.duck.FallingBlockEntityExtensions;
// import me.maximumpower55.tropics.init.TItems;
// import me.maximumpower55.tropics.init.TTags;
// import me.maximumpower55.tropics.mechanics.CoconutDamageSource;

public class CoconutBlock extends FallingBlock implements SimpleWaterloggedBlock, Fallable {
	public static final BooleanProperty ATTACHED = BlockStateProperties.ATTACHED;
	public static final BooleanProperty WATERLOGGED = BlockStateProperties.WATERLOGGED;
	public static final EnumProperty<Direction> FACING = BlockStateProperties.FACING;
	public static final MapCodec<CoconutBlock> CODEC = simpleCodec(CoconutBlock::new);
	private static final VoxelShape SHAPE = Block.box(4.0D, 0.0D, 4.0D, 12.0D, 8.0D, 12.0D);

	private static final Map<Direction, VoxelShape> ATTACHED_SHAPES = ImmutableMap.<Direction, VoxelShape>builder()
			.put(Direction.UP, Block.box(4.0D, 8.0D, 4.0D, 12.0D, 16.0D, 12.0D))
			.put(Direction.DOWN, Block.box(4.0D, 0.0D, 4.0D, 12.0D, 8.0D, 12.0D))
			.put(Direction.NORTH, Block.box(4.0D, 4.0D, 0.0D, 12.0D, 12.0D, 8.0D))
			.put(Direction.SOUTH, Block.box(4.0D, 4.0D, 8.0D, 12.0D, 12.0D, 16.0D))
			.put(Direction.EAST, Block.box(8.0D, 4.0D, 4.0D, 16.0D, 12.0D, 12.0D))
			.put(Direction.WEST, Block.box(0.0D, 4.0D, 4.0D, 8.0D, 12.0D, 12.0D))
			.build();

	public CoconutBlock(Properties properties) {
		super(properties);
		this.registerDefaultState(this.stateDefinition.any()
				.setValue(FACING, Direction.UP)
				.setValue(ATTACHED, false)
				.setValue(WATERLOGGED, false));
	}

	@Override
	protected MapCodec<CoconutBlock> codec() {
		return CODEC;
	}

	@Override
	protected void onProjectileHit(Level level, BlockState state, BlockHitResult hit, Projectile projectile) {
		if (!level.isClientSide()) {
			if (state.getValue(ATTACHED)) {
				FallingBlockEntity entity = FallingBlockEntity.fall(level, hit.getBlockPos(), state.setValue(ATTACHED, false));
				this.falling(entity);
			}
		}
	}

	@Override
	protected InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player, BlockHitResult hit) {
		if (!level.isClientSide() && player.isCrouching() && player.getMainHandItem().isEmpty() && !state.getValue(ATTACHED)) {
			ItemStack itemStack = new ItemStack(this);

			if (player.getInventory().add(itemStack)) {
				level.setBlock(pos, Blocks.AIR.defaultBlockState(), Block.UPDATE_ALL);
				level.playSound(
						null,
						player.getX(),
						player.getY(),
						player.getZ(),
						SoundEvents.ITEM_PICKUP,
						SoundSource.PLAYERS,
						0.2F,
						(player.getRandom().nextFloat() - player.getRandom().nextFloat()) * 1.4F + 2.0F
				);
				return InteractionResult.SUCCESS_SERVER;
			} else {
				return InteractionResult.CONSUME;
			}
		}
		return InteractionResult.TRY_WITH_EMPTY_HAND;
	}

	@Override
	protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
		builder.add(ATTACHED, FACING, WATERLOGGED);
	}

	@Override
	protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
		return state.getValue(ATTACHED) ? ATTACHED_SHAPES.get(state.getValue(FACING)) : SHAPE;
	}

	@Override
	protected VoxelShape getCollisionShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
		return Shapes.empty();
	}

	@Override
	protected BlockState updateShape(BlockState state, LevelReader level, ScheduledTickAccess ticks, BlockPos pos, Direction directionToNeighbour, BlockPos neighbourPos, BlockState neighbourState, RandomSource random) {
		if (state.getValue(WATERLOGGED)) {
			ticks.scheduleTick(pos, Fluids.WATER, Fluids.WATER.getTickDelay(level));
		}
		return super.updateShape(state, level, ticks, pos, directionToNeighbour, neighbourPos, neighbourState, random);
	}

	@Override
	protected void tick(BlockState state, ServerLevel level, BlockPos pos, RandomSource random) {
		BlockPos attachedPos = state.getValue(ATTACHED) ? pos.relative(state.getValue(FACING).getOpposite()) : pos.below();
		if (isFree(level.getBlockState(attachedPos)) && pos.getY() >= level.getMinY()) {
			FallingBlockEntity entity = FallingBlockEntity.fall(level, pos, state.setValue(ATTACHED, false));
			this.falling(entity);
		}
	}

	@Override
	public int getDustColor(BlockState blockState, BlockGetter level, BlockPos pos) {
		return 0;
	}

	@Override
	protected void falling(FallingBlockEntity entity) {
		entity.setHurtsEntities(2.5F, 60);
	}

	@Override
	public DamageSource getFallDamageSource(Entity entity) {
		// return ((CoconutDamageSource.Getter) entity.damageSources()).tropics$instance();
		return entity.damageSources().fallingBlock(entity); // Fallback
	}

	@Override
	public BlockState getStateForPlacement(BlockPlaceContext ctx) {
		Direction direction = ctx.getClickedFace().getAxis() == Direction.Axis.Y ? Direction.UP : ctx.getClickedFace();
		BlockPos blockPos = ctx.getClickedPos().relative(direction.getOpposite());

		boolean canAttach = false;
		if (ctx.getPlayer() != null && ctx.getPlayer().getAbilities().instabuild) {
			canAttach = !FallingBlock.isFree(ctx.getLevel().getBlockState(blockPos));
		}

		return this.defaultBlockState()
				.setValue(ATTACHED, canAttach)
				.setValue(FACING, direction)
				.setValue(WATERLOGGED, ctx.getLevel().getFluidState(ctx.getClickedPos()).is(Fluids.WATER));
	}

	@Override
	protected FluidState getFluidState(BlockState state) {
		return state.getValue(WATERLOGGED) ? Fluids.WATER.getSource(false) : super.getFluidState(state);
	}

	public boolean shouldBreak(BlockGetter level, BlockPos pos) {
		// boolean shouldBreak = !level.getBlockState(pos.below()).is(TTags.Block.PREVENTS_COCONUT_CRACK);
		boolean shouldBreak = true; // Fallback

		if (level.getFluidState(pos).is(Fluids.WATER)) {
			shouldBreak = false;
		}
		return shouldBreak;
	}

	@Override
	public void onBrokenAfterFall(Level level, BlockPos pos, FallingBlockEntity fallingBlockEntity) {
		if (this.shouldBreak(level, pos)) {
			// ((FallingBlockEntityExtensions) fallingBlockEntity).tropics$crack();
			level.playSound(null, pos, this.soundType.getBreakSound(), SoundSource.BLOCKS, 0.4F, 1.3F);
		}
	}
}
