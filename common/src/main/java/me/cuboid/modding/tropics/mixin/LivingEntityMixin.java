package me.cuboid.modding.tropics.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import me.cuboid.modding.tropics.content.TropicsMisc;
import me.cuboid.modding.tropics.content.TropicsSounds;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.LivingEntity;

@Mixin(LivingEntity.class)
public class LivingEntityMixin {
	@Inject(method = "playSecondaryHurtSound", at = @At("TAIL"))
	private void playBonkSound(DamageSource source, CallbackInfo ci) {
		if (source.is(TropicsMisc.COCONUT_DAMAGE_TYPE)) {
			LivingEntity self = (LivingEntity) (Object) this;
			self.level().playSound(null, self.position().x, self.position().y, self.position().z, TropicsSounds.BONK, SoundSource.BLOCKS, 1.5F, 1.0F);
		}
	}
}
