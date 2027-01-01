package ru.erofeev.itemcomponent.component;

import org.bukkit.block.Beehive;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.BlockStateMeta;
import org.jetbrains.annotations.NotNull;

public class BeesComponent implements ComponentHandler {

    @Override
    public @NotNull String getName() {
        return "bees";
    }

    @Override
    public @NotNull String resolve(@NotNull ItemStack item, @NotNull String field) {
        if (!field.equals("count")) {
            return "";
        }

        if (!(item.getItemMeta() instanceof BlockStateMeta meta) || !meta.hasBlockState()) {
            return "";
        }

        if (!(meta.getBlockState() instanceof Beehive beehive)) {
            return "";
        }

        return String.valueOf(beehive.getEntityCount());
    }
}
