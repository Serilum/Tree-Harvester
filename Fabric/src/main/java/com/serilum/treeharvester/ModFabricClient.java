package com.serilum.treeharvester;

import com.serilum.collective.fabric.callbacks.CollectiveClientEvents;
import com.serilum.collective.fabric.callbacks.CollectiveSoundEvents;
import com.serilum.treeharvester.events.SoundEvents;
import com.serilum.treeharvester.events.WorldEvents;
import net.fabricmc.api.ClientModInitializer;
import com.serilum.treeharvester.util.Reference;
import com.serilum.collective.check.ShouldLoadCheck;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.resources.sounds.SoundInstance;
import net.minecraft.client.sounds.SoundEngine;

public class ModFabricClient implements ClientModInitializer {
	@Override
	public void onInitializeClient() { 
		if (!ShouldLoadCheck.shouldLoad(Reference.MOD_ID)) {
			return;
		}

		ModCommon.registerPackets();

		registerEvents();
	}
	
	private void registerEvents() {
		CollectiveClientEvents.CLIENT_WORLD_LOAD.register((ClientLevel clientLevel) -> {
			WorldEvents.onWorldLoad(clientLevel);
		});

		CollectiveSoundEvents.SOUND_PLAY.register((SoundEngine soundEngine, SoundInstance soundInstance) -> {
			return SoundEvents.onSoundEvent(soundEngine, soundInstance);
		});
	}
}
