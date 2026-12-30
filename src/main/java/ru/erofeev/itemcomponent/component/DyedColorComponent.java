package ru.erofeev.itemcomponent.component;

import io.papermc.paper.datacomponent.DataComponentTypes;
import io.papermc.paper.datacomponent.item.DyedItemColor;
import org.bukkit.inventory.ItemStack;
import org.jetbrains.annotations.NotNull;

public class DyedColorComponent implements ComponentHandler {

    @Override
    public @NotNull String getName() {
        return "dyed_color";
    }

    @Override
    public @NotNull String resolve(@NotNull ItemStack item, @NotNull String field) {
        if (!field.isEmpty()) {
            return "";
        }

        DyedItemColor dyed = item.getData(DataComponentTypes.DYED_COLOR);
        if (dyed == null) {
            return "";
        }

        return String.valueOf(dyed.color().asRGB());
    }
}
