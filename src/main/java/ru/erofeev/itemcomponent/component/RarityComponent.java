package ru.erofeev.itemcomponent.component;

import io.papermc.paper.datacomponent.DataComponentTypes;
import org.bukkit.inventory.ItemRarity;
import org.bukkit.inventory.ItemStack;
import org.jetbrains.annotations.NotNull;

import java.util.Locale;

public class RarityComponent implements ComponentHandler {

    @Override
    public @NotNull String getName() {
        return "rarity";
    }

    @Override
    public @NotNull String resolve(@NotNull ItemStack item, @NotNull String field) {
        if (!field.isEmpty()) {
            return "";
        }
        ItemRarity rarity = item.getData(DataComponentTypes.RARITY);
        return rarity != null ? rarity.name().toLowerCase(Locale.ROOT) : "";
    }
}
