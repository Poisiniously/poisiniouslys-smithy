package net.poisiniously.smithy.block;

import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.block.AbstractBlock;
import net.minecraft.block.Block;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroups;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.sound.BlockSoundGroup;
import net.minecraft.util.Identifier;
import net.poisiniously.smithy.PoisiniouslySSmithy;

public class ModBlocks {

    public static final Block ROSE_GOLD_BLOCK = registerBlock("rose_gold_block",
            new Block(AbstractBlock.Settings.create()
                        .strength(4f)
                        .requiresTool()
                        .sounds(BlockSoundGroup.METAL)
            )
    );

    public static final Block RAW_ROSE_GOLD_BLOCK = registerBlock("raw_rose_gold_block",
            new Block(AbstractBlock.Settings.create()
                    .strength(4f)
                    .requiresTool()
                    .sounds(BlockSoundGroup.METAL)
            )
    );

    private static Block registerBlock(String name, Block block) {
        registerBlockItem(name, block);
        return Registry.register(Registries.BLOCK, Identifier.of(PoisiniouslySSmithy.MOD_ID, name), block);
    }

    private static void registerBlockItem(String name, Block block) {
        Registry.register(Registries.ITEM, Identifier.of(PoisiniouslySSmithy.MOD_ID, name),
                new BlockItem(block, new Item.Settings()));
    }

    public static void registerModBlocks() {
        PoisiniouslySSmithy.LOGGER.info("Registering Mod Blocks for " + PoisiniouslySSmithy.MOD_ID);

        ItemGroupEvents.modifyEntriesEvent(ItemGroups.BUILDING_BLOCKS).register(entries -> {
            entries.add(ModBlocks.ROSE_GOLD_BLOCK);
            entries.add(ModBlocks.RAW_ROSE_GOLD_BLOCK);
        });
    }
}
