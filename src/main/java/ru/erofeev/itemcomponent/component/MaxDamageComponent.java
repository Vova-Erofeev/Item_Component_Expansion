package ru.erofeev.itemcomponent.component;

import io.papermc.paper.datacomponent.DataComponentTypes;
import org.bukkit.inventory.ItemStack;
import org.jetbrains.annotations.NotNull;

public class MaxDamageComponent implements ComponentHandler {

    @Override
    public @NotNull String getName() {
        return "max_damage";
    }

    @Override
    public @NotNull String resolve(@NotNull ItemStack item, @NotNull String field) {
        if (!field.isEmpty()) {
            return "";
        }
        Integer val = item.getData(DataComponentTypes.MAX_DAMAGE);
        return val != null ? String.valueOf(val) : "";
    }
}
