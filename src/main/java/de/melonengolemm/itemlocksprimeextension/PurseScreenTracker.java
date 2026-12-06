package de.melonengolemm.itemlocksprimeextension;

import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.gui.screens.inventory.InventoryScreen;

public final class PurseScreenTracker {
	private static final long OPEN_WINDOW_MS = 2000L;

	private static Screen lastSeenScreen = null;
	private static Screen activePurseScreen = null;
	private static long pendingPurseOpenUntilMs = 0L;

	private PurseScreenTracker() {
	}

	public static void onPurseRightClick() {
		pendingPurseOpenUntilMs = System.currentTimeMillis() + OPEN_WINDOW_MS;
	}

	public static void syncScreen(Screen current) {
		if (current == lastSeenScreen) {
			return;
		}
		lastSeenScreen = current;

		if (current == null || current instanceof InventoryScreen) {
			activePurseScreen = null;
			return;
		}

		if (current instanceof AbstractContainerScreen<?> && System.currentTimeMillis() <= pendingPurseOpenUntilMs) {
			activePurseScreen = current;
			pendingPurseOpenUntilMs = 0L;
		} else {
			activePurseScreen = null;
		}
	}

	public static boolean isAllowedScreen(Screen current) {
		syncScreen(current);
		if (current instanceof InventoryScreen) {
			return true;
		}
		return current != null && current == activePurseScreen;
	}
}
