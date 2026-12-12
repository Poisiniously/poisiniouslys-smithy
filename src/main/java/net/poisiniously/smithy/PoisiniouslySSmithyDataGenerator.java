package net.poisiniously.smithy;

import net.fabricmc.fabric.api.datagen.v1.DataGeneratorEntrypoint;
import net.fabricmc.fabric.api.datagen.v1.FabricDataGenerator;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagProvider;
import net.poisiniously.smithy.datagen.*;

public class PoisiniouslySSmithyDataGenerator implements DataGeneratorEntrypoint {

	@Override
	public void onInitializeDataGenerator(FabricDataGenerator fabricDataGenerator) {

		FabricDataGenerator.Pack pack = fabricDataGenerator.createPack();

		FabricTagProvider.BlockTagProvider blockTagProvider =
				pack.addProvider(ModBlockTagProvider::new);

		pack.addProvider((output, registriesFuture) ->
				new ModItemTagProvider(output, registriesFuture, blockTagProvider)
		);

		pack.addProvider(ModLootTableProvider::new);
		pack.addProvider(ModModelProvider::new);
		pack.addProvider(ModRecipeProvider::new);
	}
}