package ru.erofeev.itemcomponent.component;

import io.papermc.paper.datacomponent.DataComponentTypes;
import net.kyori.adventure.key.Key;
import org.bukkit.inventory.ItemStack;
import org.jetbrains.annotations.NotNull;

public class ItemModelComponent implements ComponentHandler {

    @Override
    public @NotNull String getName() {
        return "item_model";
    }

    @Override
    public @NotNull String resolve(@NotNull ItemStack item, @NotNull String field) {
        if (!field.isEmpty()) {
            return "";
        }
        Key key = item.getData(DataComponentTypes.ITEM_MODEL);
        return key != null ? key.asString() : "";
    }
}
