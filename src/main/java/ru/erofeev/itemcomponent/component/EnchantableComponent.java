package ru.erofeev.itemcomponent.component;

import io.papermc.paper.datacomponent.DataComponentTypes;
import io.papermc.paper.datacomponent.item.Enchantable;
import org.bukkit.inventory.ItemStack;
import org.jetbrains.annotations.NotNull;

public class EnchantableComponent implements ComponentHandler {

    @Override
    public @NotNull String getName() {
        return "enchantable";
    }

    @Override
    public @NotNull String resolve(@NotNull ItemStack item, @NotNull String field) {
        Enchantable data = item.getData(DataComponentTypes.ENCHANTABLE);
        if (data == null) {
            return "";
        }

        return switch (field) {
            case "value" -> String.valueOf(data.value());
            default -> "";
        };
    }
}
