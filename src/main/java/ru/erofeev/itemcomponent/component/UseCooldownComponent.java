package ru.erofeev.itemcomponent.component;

import io.papermc.paper.datacomponent.DataComponentTypes;
import io.papermc.paper.datacomponent.item.UseCooldown;
import org.bukkit.inventory.ItemStack;
import org.jetbrains.annotations.NotNull;

public class UseCooldownComponent implements ComponentHandler {

    @Override
    public @NotNull String getName() {
        return "use_cooldown";
    }

    @Override
    public @NotNull String resolve(@NotNull ItemStack item, @NotNull String field) {
        UseCooldown cd = item.getData(DataComponentTypes.USE_COOLDOWN);
        if (cd == null) return "";

        return switch (field) {
            case "cooldown_group" -> cd.cooldownGroup() != null ? cd.cooldownGroup().asString() : "";
            case "seconds" -> String.valueOf(cd.seconds());
            default -> "";
        };
    }
}
