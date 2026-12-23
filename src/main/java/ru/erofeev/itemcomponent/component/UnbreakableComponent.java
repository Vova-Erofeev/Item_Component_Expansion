package ru.erofeev.itemcomponent.component;

import io.papermc.paper.datacomponent.DataComponentTypes;
import org.bukkit.inventory.ItemStack;
import org.jetbrains.annotations.NotNull;

public class UnbreakableComponent implements ComponentHandler {

    @Override
    public @NotNull String getName() {
        return "unbreakable";
    }

    @Override
    public @NotNull String resolve(@NotNull ItemStack item, @NotNull String field) {
        if (!field.isEmpty()) {
            return "";
        }
        return item.hasData(DataComponentTypes.UNBREAKABLE) ? "true" : "";
    }
}
