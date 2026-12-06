package de.melonengolemm.itemlocksprimeextension.mixin;

import com.kirdow.itemlocks.client.LockManager;
import com.kirdow.itemlocks.client.input.KeyBindings;
import com.kirdow.itemlocks.util.Core;
import de.melonengolemm.itemlocksprimeextension.PurseScreenTracker;
import de.melonengolemm.itemlocksprimeextension.PurseShulkerHelper;
import net.minecraft.world.inventory.ContainerInput;
import net.minecraft.world.inventory.Slot;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value = LockManager.class, remap = false)
public class LockManagerMixin {

	@Inject(method = "shouldCancelSlotClick", at = @At("HEAD"), cancellable = true, remap = false)
	private void itemlocksPrimeExtension$allowPurseShulkerRightClick(
			Slot slot,
			int slotId,
			int button,
			ContainerInput input,
			CallbackInfoReturnable<Boolean> cir
	) {
		if (slot == null || input != ContainerInput.PICKUP || button != 1) {
			return;
		}
		if (!PurseScreenTracker.isAllowedScreen(Core.screen())) {
			return;
		}
		if (KeyBindings.isToggle() || Core.isCarryingItem()) {
			return;
		}

		if (PurseShulkerHelper.isPurseShulker(slot.getItem())) {
			PurseScreenTracker.onPurseRightClick();
			cir.setReturnValue(false);
		}
	}
}
