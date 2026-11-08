package me.cuboid.modding.tropics.content;

import me.cuboid.modding.tropics.PlatformHelper;
import me.cuboid.modding.tropics.Tropics;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.sounds.SoundEvent;

public final class TropicsSounds {
	public static final Holder<SoundEvent> BONK = register("bonk");

	private static Holder<SoundEvent> register(String name) {
		Identifier id = Tropics.id(name);
		return PlatformHelper.INSTANCE.register(BuiltInRegistries.SOUND_EVENT, id, () -> SoundEvent.createVariableRangeEvent(id));
	}

	public static void init() {
	}
}
