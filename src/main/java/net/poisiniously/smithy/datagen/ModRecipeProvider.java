package net.poisiniously.smithy.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricRecipeProvider;
import net.minecraft.data.server.recipe.RecipeExporter;
import net.minecraft.data.server.recipe.ShapedRecipeJsonBuilder;
import net.minecraft.data.server.recipe.ShapelessRecipeJsonBuilder;
import net.minecraft.item.ItemConvertible;
import net.minecraft.item.Items;
import net.minecraft.recipe.book.RecipeCategory;
import net.minecraft.registry.RegistryWrapper;
import net.poisiniously.smithy.block.ModBlocks;
import net.poisiniously.smithy.item.ModItems;

import java.util.List;
import java.util.concurrent.CompletableFuture;

public class ModRecipeProvider extends FabricRecipeProvider {
    public ModRecipeProvider(FabricDataOutput output, CompletableFuture<RegistryWrapper.WrapperLookup> registriesFuture) {
        super(output, registriesFuture);
    }

    @Override
    public void generate(RecipeExporter exporter) {
        List<ItemConvertible> ROSE_GOLD_BLOCK_SMELTABLES =List.of(ModBlocks.RAW_ROSE_GOLD_BLOCK);

        offerSmelting(exporter, ROSE_GOLD_BLOCK_SMELTABLES, RecipeCategory.MISC, ModBlocks.ROSE_GOLD_BLOCK, 0.25f,200, "rose_gold_block");
        offerBlasting(exporter, ROSE_GOLD_BLOCK_SMELTABLES, RecipeCategory.MISC, ModBlocks.ROSE_GOLD_BLOCK, 0.5f,100, "rose_gold_block");

        offerReversibleCompactingRecipes(exporter, RecipeCategory.BUILDING_BLOCKS, ModItems.ROSE_GOLD_INGOT, RecipeCategory.DECORATIONS, ModBlocks.ROSE_GOLD_BLOCK);

        ShapedRecipeJsonBuilder.create(RecipeCategory.MISC, ModItems.ROSE_GOLD_APPLE)
                .pattern("III")
                .pattern("IAI")
                .pattern("III")
                .input('I', ModItems.ROSE_GOLD_INGOT)
                .input('A', Items.APPLE)
                .criterion(hasItem(ModItems.ROSE_GOLD_INGOT), conditionsFromItem(ModItems.ROSE_GOLD_INGOT))
                .offerTo(exporter);

        ShapedRecipeJsonBuilder.create(RecipeCategory.MISC, ModBlocks.ROSE_GOLD_BLOCK)
                .pattern("III")
                .pattern("III")
                .pattern("III")
                .input('I', ModItems.ROSE_GOLD_INGOT)
                .criterion(hasItem(ModItems.ROSE_GOLD_INGOT), conditionsFromItem(ModItems.ROSE_GOLD_INGOT))
                .offerTo(exporter);

        ShapelessRecipeJsonBuilder.create(RecipeCategory.MISC, ModItems.ROSE_GOLD_INGOT, 9)
                .input(ModBlocks.ROSE_GOLD_BLOCK)
                .criterion(hasItem(ModBlocks.ROSE_GOLD_BLOCK), conditionsFromItem(ModBlocks.ROSE_GOLD_BLOCK))
                .offerTo(exporter);
    }
}
