package ru.erofeev.itemcomponent.component;

import io.papermc.paper.datacomponent.DataComponentTypes;
import io.papermc.paper.datacomponent.item.ItemAttributeModifiers;
import org.bukkit.inventory.ItemStack;
import org.jetbrains.annotations.NotNull;

public class AttributeModifiersComponent implements ComponentHandler {

    @Override
    public @NotNull String getName() {
        return "attribute_modifiers";
    }

    @Override
    public @NotNull String resolve(@NotNull ItemStack item, @NotNull String field) {
        if (!field.equals("count")) {
            return "";
        }

        ItemAttributeModifiers data = item.getData(DataComponentTypes.ATTRIBUTE_MODIFIERS);
        if (data == null) {
            return "";
        }

        return String.valueOf(data.modifiers().size());
    }
}
