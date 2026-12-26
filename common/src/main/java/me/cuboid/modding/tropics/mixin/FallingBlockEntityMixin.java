package me.cuboid.modding.tropics.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;

import me.cuboid.modding.tropics.content.coconut.CoconutBlock;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.item.FallingBlockEntity;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;

@Mixin(FallingBlockEntity.class)
public class FallingBlockEntityMixin {
	@Shadow
	private BlockState blockState;

	@ModifyExpressionValue(
			method = "tick",
			at = @At(
					value = "INVOKE",
					target = "Lnet/minecraft/world/level/block/state/BlockState;canSurvive(Lnet/minecraft/world/level/LevelReader;Lnet/minecraft/core/BlockPos;)Z"
			)
	)
	private boolean checkCoconutBreak(boolean original) {
		if (this.blockState.getBlock() instanceof CoconutBlock coconut) {
			FallingBlockEntity entity = (FallingBlockEntity) (Object) this;
			return !coconut.shouldBreak(entity.level(), entity.blockPosition());
		}
		return original;
	}

	@WrapOperation(
			method = "tick",
			at = @At(
					value = "INVOKE",
					target = "Lnet/minecraft/world/entity/item/FallingBlockEntity;spawnAtLocation(Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/world/level/ItemLike;)Lnet/minecraft/world/entity/item/ItemEntity;"
			)
	)
	private ItemEntity dropCoconutLoot(FallingBlockEntity instance, ServerLevel level, ItemLike item, Operation<ItemEntity> original) {
		if (this.blockState.getBlock() instanceof CoconutBlock) {
			this.blockState.getSounds(level).breakSound().ifPresent(sound -> instance.playSound(sound.value(), 0.4F, 1.3F));
			Block.dropResources(this.blockState, level, instance.blockPosition());
			return null;
		}
		return original.call(instance, level, item);
	}
}
