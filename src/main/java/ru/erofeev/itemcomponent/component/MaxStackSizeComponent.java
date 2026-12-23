package ru.erofeev.itemcomponent.component;

import io.papermc.paper.datacomponent.DataComponentTypes;
import org.bukkit.inventory.ItemStack;
import org.jetbrains.annotations.NotNull;

public class MaxStackSizeComponent implements ComponentHandler {

    @Override
    public @NotNull String getName() {
        return "max_stack_size";
    }

    @Override
    public @NotNull String resolve(@NotNull ItemStack item, @NotNull String field) {
        if (!field.isEmpty()) {
            return "";
        }
        Integer val = item.getData(DataComponentTypes.MAX_STACK_SIZE);
        return val != null ? String.valueOf(val) : "";
    }
}
