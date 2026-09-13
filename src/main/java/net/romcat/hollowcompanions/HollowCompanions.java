package net.romcat.hollowcompanions;

import net.fabricmc.api.ModInitializer;

import net.fabricmc.fabric.api.event.player.PlayerBlockBreakEvents;
import net.minecraft.client.render.item.ItemRenderer;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.enchantment.Enchantments;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.util.Identifier;

import net.romcat.hollowcompanions.block.ModBlocks;
import net.romcat.hollowcompanions.block.custom.ShatteredMaskBlock;
import net.romcat.hollowcompanions.component.ModDataComponents;
import net.romcat.hollowcompanions.entity.ModEntities;
import net.romcat.hollowcompanions.item.ModItemGroups;
import net.romcat.hollowcompanions.item.ModItems;
import net.romcat.hollowcompanions.sound.ModSounds;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class HollowCompanions implements ModInitializer {
	public static final String MOD_ID = "hollowcompanions";

	// This logger is used to write text to the console and the log file.
	// It is considered best practice to use your mod id as the logger's name.
	// That way, it's clear which mod wrote info, warnings, and errors.
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		ModBlocks.registerModBlocks();
		ModItems.registerModItems();
		ModDataComponents.registerModDataComponents();
		ModItemGroups.registerModItemGroups();
		ModEntities.registerModEntities();
		ModSounds.registerModSounds();
	}

	public static Identifier id(String path) {
		return Identifier.of(MOD_ID, path);
	}
}
