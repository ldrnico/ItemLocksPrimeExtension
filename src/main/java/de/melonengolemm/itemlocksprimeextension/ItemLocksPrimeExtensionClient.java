package de.melonengolemm.itemlocksprimeextension;

import com.kirdow.itemlocks.util.Core;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;

public final class ItemLocksPrimeExtensionClient implements ClientModInitializer {
	@Override
	public void onInitializeClient() {
		ClientTickEvents.END_CLIENT_TICK.register(client -> PurseScreenTracker.syncScreen(Core.screen()));
	}
}
