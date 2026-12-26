package ru.erofeev.itemcomponent.component;

import io.papermc.paper.datacomponent.DataComponentTypes;
import io.papermc.paper.datacomponent.item.SeededContainerLoot;
import org.bukkit.inventory.ItemStack;
import org.jetbrains.annotations.NotNull;

public class ContainerLootComponent implements ComponentHandler {

    @Override
    public @NotNull String getName() {
        return "container_loot";
    }

    @Override
    public @NotNull String resolve(@NotNull ItemStack item, @NotNull String field) {
        SeededContainerLoot data = item.getData(DataComponentTypes.CONTAINER_LOOT);
        if (data == null) {
            return "";
        }

        return switch (field) {
            case "loot_table" -> data.lootTable().asString();
            case "seed" -> String.valueOf(data.seed());
            default -> "";
        };
    }
}
