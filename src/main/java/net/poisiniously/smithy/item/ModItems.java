package net.poisiniously.smithy.item;

import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.item.ItemGroups;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;
import net.poisiniously.smithy.PoisiniouslySSmithy;
import net.minecraft.item.Item;

public class ModItems {

    public static final Item ROSE_GOLD_INGOT = registerItem("rose_gold_ingot", new Item(new Item.Settings()));
    public static final Item ROSE_GOLD_PICKAXE = registerItem("rose_gold_pickaxe", new Item(new Item.Settings()));

    private static Item registerItem(String name, Item item) {
        return Registry.register(Registries.ITEM, Identifier.of(PoisiniouslySSmithy.MOD_ID, name), item);
    }

    public static void registerModItems() {
        PoisiniouslySSmithy.LOGGER.info("Registering Mod Items for " + PoisiniouslySSmithy.MOD_ID);

        ItemGroupEvents.modifyEntriesEvent(ItemGroups.INGREDIENTS).register(entries -> {
            entries.add(ROSE_GOLD_INGOT);
        });
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.TOOLS).register(entries -> {
            entries.add(ROSE_GOLD_PICKAXE);
        });
    }
}
