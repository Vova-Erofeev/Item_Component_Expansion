package ru.erofeev.itemcomponent.component;

import io.papermc.paper.datacomponent.DataComponentTypes;
import org.bukkit.DyeColor;
import org.bukkit.inventory.ItemStack;
import org.jetbrains.annotations.NotNull;

import java.util.Locale;

public class DyeComponent implements ComponentHandler {

    @Override
    public @NotNull String getName() {
        return "dye";
    }

    @Override
    public @NotNull String resolve(@NotNull ItemStack item, @NotNull String field) {
        if (!field.isEmpty()) {
            return "";
        }
        DyeColor color = item.getData(DataComponentTypes.DYE);
        return color != null ? color.name().toLowerCase(Locale.ROOT) : "";
    }
}
