package ru.erofeev.itemcomponent.component;

import io.papermc.paper.datacomponent.DataComponentTypes;
import io.papermc.paper.datacomponent.item.BannerPatternLayers;
import org.bukkit.inventory.ItemStack;
import org.jetbrains.annotations.NotNull;

public class BannerPatternsComponent implements ComponentHandler {

    @Override
    public @NotNull String getName() {
        return "banner_patterns";
    }

    @Override
    public @NotNull String resolve(@NotNull ItemStack item, @NotNull String field) {
        if (!field.equals("count")) {
            return "";
        }

        BannerPatternLayers data = item.getData(DataComponentTypes.BANNER_PATTERNS);
        if (data == null) {
            return "";
        }

        return String.valueOf(data.patterns().size());
    }
}
