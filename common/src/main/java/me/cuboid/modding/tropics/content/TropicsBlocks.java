package me.cuboid.modding.tropics.content;

import java.util.Optional;
import java.util.Set;
import java.util.function.Function;

import me.cuboid.modding.tropics.PlatformHelper;
import me.cuboid.modding.tropics.Tropics;
import me.cuboid.modding.tropics.content.coconut.CoconutBlock;
import me.cuboid.modding.tropics.content.palm.PalmSaplingBlock;
import me.cuboid.modding.tropics.mixin.ButtonBlockAccessor;
import me.cuboid.modding.tropics.mixin.DoorBlockAccessor;
import me.cuboid.modding.tropics.mixin.PressurePlateBlockAccessor;
import me.cuboid.modding.tropics.mixin.StairBlockAccessor;
import me.cuboid.modding.tropics.mixin.TrapDoorBlockAccessor;
import net.minecraft.core.Holder;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.particles.ColorParticleOption;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.component.ItemContainerContents;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.CeilingHangingSignBlock;
import net.minecraft.world.level.block.FenceBlock;
import net.minecraft.world.level.block.FenceGateBlock;
import net.minecraft.world.level.block.FlowerPotBlock;
import net.minecraft.world.level.block.RotatedPillarBlock;
import net.minecraft.world.level.block.ShelfBlock;
import net.minecraft.world.level.block.SlabBlock;
import net.minecraft.world.level.block.StandingSignBlock;
import net.minecraft.world.level.block.UntintedParticleLeavesBlock;
import net.minecraft.world.level.block.WallHangingSignBlock;
import net.minecraft.world.level.block.WallSignBlock;
import net.minecraft.world.level.block.entity.BlockEntityTypes;
import net.minecraft.world.level.block.sounds.BlockSoundSets;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.storage.loot.providers.number.ints.ContextIntProviders;

public final class TropicsBlocks {
	public static final Holder<Block> PALM_PLANKS = registerWithItem(
			"palm_planks",
			Block::new,
			BlockBehaviour.Properties.ofFullCopy(Blocks.BIRCH_PLANKS),
			new Item.Properties().cookingFuel(ContextIntProviders.COOKING_TIME_WOOD_BLOCKS)
	);
	public static final Holder<Block> PALM_SAPLING = registerWithItem(
			"palm_sapling",
			p -> new PalmSaplingBlock(TropicsFeatures.PALM_TREE_GROWER, p),
			BlockBehaviour.Properties.ofFullCopy(Blocks.BIRCH_SAPLING),
			new Item.Properties().compostable(ContextIntProviders.COMPOSTABLE_LOW).cookingFuel(ContextIntProviders.COOKING_TIME_DRY_PLANTS)
	);
	public static final Holder<Block> POTTED_PALM_SAPLING = register(
			"potted_palm_sapling",
			p -> new FlowerPotBlock(PALM_SAPLING.value(), p),
			BlockBehaviour.Properties.ofFullCopy(Blocks.POTTED_BIRCH_SAPLING)
	);
	public static final Holder<Block> PALM_LOG = registerWithItem(
			"palm_log",
			RotatedPillarBlock::new,
			BlockBehaviour.Properties.ofFullCopy(Blocks.BIRCH_LOG),
			new Item.Properties().cookingFuel(ContextIntProviders.COOKING_TIME_WOOD_BLOCKS)
	);
	public static final Holder<Block> STRIPPED_PALM_LOG = registerWithItem(
			"stripped_palm_log",
			RotatedPillarBlock::new,
			BlockBehaviour.Properties.ofFullCopy(Blocks.STRIPPED_BIRCH_LOG),
			new Item.Properties().cookingFuel(ContextIntProviders.COOKING_TIME_WOOD_BLOCKS)
	);
	public static final Holder<Block> PALM_WOOD = registerWithItem(
			"palm_wood",
			RotatedPillarBlock::new,
			BlockBehaviour.Properties.ofFullCopy(Blocks.BIRCH_WOOD),
			new Item.Properties().cookingFuel(ContextIntProviders.COOKING_TIME_WOOD_BLOCKS)
	);
	public static final Holder<Block> STRIPPED_PALM_WOOD = registerWithItem(
			"stripped_palm_wood",
			RotatedPillarBlock::new,
			BlockBehaviour.Properties.ofFullCopy(Blocks.STRIPPED_BIRCH_WOOD),
			new Item.Properties().cookingFuel(ContextIntProviders.COOKING_TIME_WOOD_BLOCKS)
	);
	// TODO: Palm leaves shouldn't fall
	public static final Holder<Block> PALM_LEAVES = registerWithItem(
			"palm_leaves",
			p -> new UntintedParticleLeavesBlock(0.01F, ColorParticleOption.create(ParticleTypes.TINTED_LEAVES, -9399763), Optional.empty(), p),
			BlockBehaviour.Properties.ofFullCopy(Blocks.AZALEA_LEAVES),
			new Item.Properties().compostable(ContextIntProviders.COMPOSTABLE_LOW)
	);
	public static final Holder<Block> PALM_SHELF = registerWithItem(
			"palm_shelf",
			ShelfBlock::new,
			BlockBehaviour.Properties.ofFullCopy(Blocks.BIRCH_SHELF),
			new Item.Properties()
					.component(DataComponents.CONTAINER, ItemContainerContents.EMPTY)
					.cookingFuel(ContextIntProviders.COOKING_TIME_WOOD_BLOCKS)
	);
	public static final Holder<Block> PALM_SIGN = register(
			"palm_sign",
			p -> new StandingSignBlock(TropicsMisc.PALM_WOOD_TYPE, p),
			BlockBehaviour.Properties.ofFullCopy(Blocks.BIRCH_SIGN)
	);
	public static final Holder<Block> PALM_WALL_SIGN = register(
			"palm_wall_sign",
			p -> new WallSignBlock(TropicsMisc.PALM_WOOD_TYPE, p
					.overrideLootTable(PALM_SIGN.value().getLootTable())
					.overrideDescription(PALM_SIGN.value().getDescriptionId())),
			BlockBehaviour.Properties.ofFullCopy(Blocks.BIRCH_WALL_SIGN)
	);
	public static final Holder<Block> PALM_DOOR = registerWithItem(
			"palm_door",
			p -> DoorBlockAccessor.tropics$create(TropicsMisc.PALM_BLOCK_SET_TYPE, p),
			BlockBehaviour.Properties.ofFullCopy(Blocks.BIRCH_DOOR),
			new Item.Properties().cookingFuel(ContextIntProviders.COOKING_TIME_WOOD_ITEMS_LARGE)
	);
	public static final Holder<Block> PALM_HANGING_SIGN = register(
			"palm_hanging_sign",
			p -> new CeilingHangingSignBlock(TropicsMisc.PALM_WOOD_TYPE, p),
			BlockBehaviour.Properties.ofFullCopy(Blocks.BIRCH_HANGING_SIGN)
	);
	public static final Holder<Block> PALM_WALL_HANGING_SIGN = register(
			"palm_wall_hanging_sign",
			p -> new WallHangingSignBlock(TropicsMisc.PALM_WOOD_TYPE, p
					.overrideLootTable(PALM_HANGING_SIGN.value().getLootTable())
					.overrideDescription(PALM_HANGING_SIGN.value().getDescriptionId())),
			BlockBehaviour.Properties.ofFullCopy(Blocks.BIRCH_WALL_HANGING_SIGN)
	);
	public static final Holder<Block> PALM_PRESSURE_PLATE = registerWithItem(
			"palm_pressure_plate",
			p -> PressurePlateBlockAccessor.tropics$create(TropicsMisc.PALM_BLOCK_SET_TYPE, p),
			BlockBehaviour.Properties.ofFullCopy(Blocks.BIRCH_PRESSURE_PLATE),
			new Item.Properties().cookingFuel(ContextIntProviders.COOKING_TIME_WOOD_BLOCKS)
	);
	public static final Holder<Block> PALM_FENCE = registerWithItem(
			"palm_fence",
			FenceBlock::new,
			BlockBehaviour.Properties.ofFullCopy(Blocks.BIRCH_FENCE),
			new Item.Properties().cookingFuel(ContextIntProviders.COOKING_TIME_WOOD_BLOCKS)
	);
	public static final Holder<Block> PALM_TRAPDOOR = registerWithItem(
			"palm_trapdoor",
			p -> TrapDoorBlockAccessor.tropics$create(TropicsMisc.PALM_BLOCK_SET_TYPE, p),
			BlockBehaviour.Properties.ofFullCopy(Blocks.BIRCH_TRAPDOOR),
			new Item.Properties().cookingFuel(ContextIntProviders.COOKING_TIME_WOOD_BLOCKS)
	);
	public static final Holder<Block> PALM_FENCE_GATE = registerWithItem(
			"palm_fence_gate",
			p -> new FenceGateBlock(TropicsMisc.PALM_WOOD_TYPE, p),
			BlockBehaviour.Properties.ofFullCopy(Blocks.BIRCH_FENCE_GATE),
			new Item.Properties().cookingFuel(ContextIntProviders.COOKING_TIME_WOOD_BLOCKS)
	);
	public static final Holder<Block> PALM_BUTTON = registerWithItem(
			"palm_button",
			p -> ButtonBlockAccessor.tropics$create(TropicsMisc.PALM_BLOCK_SET_TYPE, 30, p),
			BlockBehaviour.Properties.ofFullCopy(Blocks.BIRCH_BUTTON),
			new Item.Properties().cookingFuel(ContextIntProviders.COOKING_TIME_WOOD_ITEMS_EXTRA_SMALL)
	);
	public static final Holder<Block> PALM_SLAB = registerWithItem(
			"palm_slab",
			SlabBlock::new,
			BlockBehaviour.Properties.ofFullCopy(Blocks.BIRCH_SLAB),
			new Item.Properties().cookingFuel(ContextIntProviders.COOKING_TIME_WOOD_SLABS)
	);
	public static final Holder<Block> PALM_STAIRS = registerWithItem(
			"palm_stairs",
			p -> StairBlockAccessor.tropics$create(PALM_PLANKS.value().defaultBlockState(), p),
			BlockBehaviour.Properties.ofFullCopy(Blocks.BIRCH_STAIRS),
			new Item.Properties().cookingFuel(ContextIntProviders.COOKING_TIME_WOOD_BLOCKS)
	);

	public static final Holder<Block> COCONUT = registerWithItem("coconut", CoconutBlock::new,
			BlockBehaviour.Properties.of()
					.mapColor(MapColor.WOOD)
					.randomTicks()
					.strength(0.3F, 3.0F)
					.sound(BlockSoundSets.WOOD)
					.noOcclusion(),
			new Item.Properties().compostable(ContextIntProviders.COMPOSTABLE_MEDIUM)
	);

	static <T extends Block> Holder<Block> registerWithItem(
			String name,
			Function<BlockBehaviour.Properties, T> factory,
			BlockBehaviour.Properties properties,
			Item.Properties itemProperties
	) {
		Holder<Block> block = register(name, factory, properties);
		TropicsItems.register(name, p -> new BlockItem(block.value(), p), itemProperties.useBlockDescriptionPrefix());
		return block;
	}

	static <T extends Block> Holder<Block> register(String name, Function<BlockBehaviour.Properties, T> factory, BlockBehaviour.Properties properties) {
		Identifier id = Tropics.id(name);
		ResourceKey<Block> key = ResourceKey.create(Registries.BLOCK, id);
		return PlatformHelper.INSTANCE.register(BuiltInRegistries.BLOCK, id, () -> factory.apply(properties.setId(key)));
	}

	public static void init() {
		PlatformHelper.INSTANCE.addValidBlocks(BlockEntityTypes.SHELF, Set.of(PALM_SHELF));
		PlatformHelper.INSTANCE.addValidBlocks(BlockEntityTypes.SIGN, Set.of(PALM_SIGN, PALM_WALL_SIGN));
		PlatformHelper.INSTANCE.addValidBlocks(BlockEntityTypes.HANGING_SIGN, Set.of(PALM_HANGING_SIGN, PALM_WALL_HANGING_SIGN));
	}
}
