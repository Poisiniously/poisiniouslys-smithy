package net.poisiniously.smithy;

import net.fabricmc.api.ModInitializer;

import net.minecraft.util.Identifier;

import net.poisiniously.smithy.block.ModBlocks;
import net.poisiniously.smithy.item.ModItems;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class PoisiniouslySSmithy implements ModInitializer {
	public static final String MOD_ID = "poisiniouslys-smithy";

	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		LOGGER.info("poisiniouslys-smithy initialized");
		ModItems.registerModItems();
		ModBlocks.registerModBlocks();
	}

	public static Identifier id(String path) {
		return Identifier.of(MOD_ID, path);
	}
}
