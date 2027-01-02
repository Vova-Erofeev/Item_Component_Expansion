package ru.erofeev.itemcomponent.component;

import io.papermc.paper.datacomponent.DataComponentTypes;
import io.papermc.paper.datacomponent.item.ItemAdventurePredicate;
import org.bukkit.inventory.ItemStack;
import org.jetbrains.annotations.NotNull;

public class CanBreakComponent implements ComponentHandler {

    @Override
    public @NotNull String getName() {
        return "can_break";
    }

    @Override
    public @NotNull String resolve(@NotNull ItemStack item, @NotNull String field) {
        if (!field.equals("count")) {
            return "";
        }

        ItemAdventurePredicate data = item.getData(DataComponentTypes.CAN_BREAK);
        if (data == null) {
            return "";
        }

        return String.valueOf(data.predicates().size());
    }
}
