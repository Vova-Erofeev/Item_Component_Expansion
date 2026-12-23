package ru.erofeev.itemcomponent.component;

import io.papermc.paper.datacomponent.DataComponentTypes;
import org.bukkit.inventory.ItemStack;
import org.jetbrains.annotations.NotNull;

public class EnchantmentGlintOverrideComponent implements ComponentHandler {

    @Override
    public @NotNull String getName() {
        return "enchantment_glint_override";
    }

    @Override
    public @NotNull String resolve(@NotNull ItemStack item, @NotNull String field) {
        if (!field.isEmpty()) {
            return "";
        }
        Boolean val = item.getData(DataComponentTypes.ENCHANTMENT_GLINT_OVERRIDE);
        return val != null ? String.valueOf(val) : "";
    }
}
