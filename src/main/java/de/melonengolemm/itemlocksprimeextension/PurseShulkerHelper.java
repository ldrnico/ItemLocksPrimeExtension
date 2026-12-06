package de.melonengolemm.itemlocksprimeextension;

import net.minecraft.core.Holder;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.ItemLore;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.ItemEnchantments;
import net.minecraft.world.level.block.ShulkerBoxBlock;

import java.util.regex.Pattern;

public final class PurseShulkerHelper {
	private static final Pattern PURSE_KEYWORD_PATTERN =
			Pattern.compile("(?i)(?:^|\\b)(purse|handtasche)(?:\\b|$)");

	private PurseShulkerHelper() {
	}

	/**
	 * Returns true if the given stack is a Shulker Box with the Purse / Handtasche
	 * enchantment (either as a data-driven enchantment or via plugin lore).
	 */
	public static boolean isPurseShulker(ItemStack stack) {
		if (stack == null || stack.isEmpty()) {
			return false;
		}
		if (!(stack.getItem() instanceof BlockItem blockItem)
				|| !(blockItem.getBlock() instanceof ShulkerBoxBlock)) {
			return false;
		}

		if (hasPurseEnchantment(stack)) {
			return true;
		}

		return hasPurseLore(stack);
	}

	private static boolean hasPurseEnchantment(ItemStack stack) {
		ItemEnchantments enchantments = stack.get(DataComponents.ENCHANTMENTS);
		if (enchantments == null || enchantments.isEmpty()) {
			return false;
		}

		for (Holder<Enchantment> holder : enchantments.keySet()) {
			if (holder.unwrapKey().map(key -> containsKeyword(key.identifier().getPath())).orElse(false)) {
				return true;
			}
			String description = holder.value().description().getString();
			if (containsKeyword(description)) {
				return true;
			}
		}

		return false;
	}

	private static boolean hasPurseLore(ItemStack stack) {
		ItemLore lore = stack.get(DataComponents.LORE);
		if (lore == null) {
			return false;
		}

		for (Component line : lore.lines()) {
			if (containsKeyword(line.getString())) {
				return true;
			}
		}

		return false;
	}

	private static boolean containsKeyword(String text) {
		return text != null && !text.isEmpty() && PURSE_KEYWORD_PATTERN.matcher(text).find();
	}
}
