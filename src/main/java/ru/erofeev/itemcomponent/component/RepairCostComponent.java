package ru.erofeev.itemcomponent.component;

import io.papermc.paper.datacomponent.DataComponentTypes;
import org.bukkit.inventory.ItemStack;
import org.jetbrains.annotations.NotNull;

public class RepairCostComponent implements ComponentHandler {

    @Override
    public @NotNull String getName() {
        return "repair_cost";
    }

    @Override
    public @NotNull String resolve(@NotNull ItemStack item, @NotNull String field) {
        if (!field.isEmpty()) {
            return "";
        }
        Integer val = item.getData(DataComponentTypes.REPAIR_COST);
        return val != null ? String.valueOf(val) : "";
    }
}
