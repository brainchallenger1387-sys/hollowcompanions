package net.romcat.hollowcompanions;

import net.fabricmc.api.ModInitializer;

import net.minecraft.util.Identifier;

import net.romcat.hollowcompanions.block.ModBlocks;
import net.romcat.hollowcompanions.item.ModItems;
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
	}

	public static Identifier id(String path) {
		return Identifier.of(MOD_ID, path);
	}
}
