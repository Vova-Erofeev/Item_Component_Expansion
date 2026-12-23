package ru.erofeev.itemcomponent.component;

import io.papermc.paper.datacomponent.DataComponentTypes;
import org.bukkit.inventory.ItemStack;
import org.jetbrains.annotations.NotNull;

public class DamageComponent implements ComponentHandler {

    @Override
    public @NotNull String getName() {
        return "damage";
    }

    @Override
    public @NotNull String resolve(@NotNull ItemStack item, @NotNull String field) {
        Integer damage = item.getData(DataComponentTypes.DAMAGE);
        if (damage == null) {
            return "";
        }

        if (field.isEmpty()) {
            return String.valueOf(damage);
        }

        Integer maxDamage = item.getData(DataComponentTypes.MAX_DAMAGE);
        if (maxDamage == null || maxDamage <= 0) {
            return "";
        }

        int remaining = Math.max(0, maxDamage - damage);

        return switch (field) {
            case "percent" -> String.valueOf(Math.min(100, Math.round((damage * 100.0) / maxDamage)));
            case "remaining" -> String.valueOf(remaining);
            case "remaining_percent" -> String.valueOf(Math.min(100, Math.round((remaining * 100.0) / maxDamage)));
            default -> "";
        };
    }
}
