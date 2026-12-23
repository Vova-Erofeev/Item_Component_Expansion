package ru.erofeev.itemcomponent.component;

import io.papermc.paper.datacomponent.DataComponentTypes;
import io.papermc.paper.datacomponent.item.DyedItemColor;
import org.bukkit.Color;
import org.bukkit.inventory.ItemStack;
import org.jetbrains.annotations.NotNull;

public class DyedColorComponent implements ComponentHandler {

    @Override
    public @NotNull String getName() {
        return "dyed_color";
    }

    @Override
    public @NotNull String resolve(@NotNull ItemStack item, @NotNull String field) {
        DyedItemColor dyed = item.getData(DataComponentTypes.DYED_COLOR);
        if (dyed == null) {
            return "";
        }

        Color color = dyed.color();
        return switch (field) {
            case "", "rgb" -> String.valueOf(color.asRGB());
            case "hex" -> String.format("#%06X", (0xFFFFFF & color.asRGB()));
            default -> "";
        };
    }
}
