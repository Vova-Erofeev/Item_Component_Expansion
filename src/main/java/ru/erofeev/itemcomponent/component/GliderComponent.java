package ru.erofeev.itemcomponent.component;

import io.papermc.paper.datacomponent.DataComponentTypes;
import org.bukkit.inventory.ItemStack;
import org.jetbrains.annotations.NotNull;

public class GliderComponent implements ComponentHandler {

    @Override
    public @NotNull String getName() {
        return "glider";
    }

    @Override
    public @NotNull String resolve(@NotNull ItemStack item, @NotNull String field) {
        if (!field.isEmpty()) {
            return "";
        }
        return item.hasData(DataComponentTypes.GLIDER) ? "true" : "";
    }
}
