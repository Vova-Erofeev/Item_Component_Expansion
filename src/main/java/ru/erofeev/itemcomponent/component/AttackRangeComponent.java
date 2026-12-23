package ru.erofeev.itemcomponent.component;

import io.papermc.paper.datacomponent.DataComponentTypes;
import io.papermc.paper.datacomponent.item.AttackRange;
import org.bukkit.inventory.ItemStack;
import org.jetbrains.annotations.NotNull;

public class AttackRangeComponent implements ComponentHandler {

    @Override
    public @NotNull String getName() {
        return "attack_range";
    }

    @Override
    public @NotNull String resolve(@NotNull ItemStack item, @NotNull String field) {
        AttackRange range = item.getData(DataComponentTypes.ATTACK_RANGE);
        if (range == null) return "";

        return switch (field) {
            case "hitbox_margin" -> String.valueOf(range.hitboxMargin());
            case "max_creative_reach" -> String.valueOf(range.maxCreativeReach());
            case "max_reach" -> String.valueOf(range.maxReach());
            case "min_creative_reach" -> String.valueOf(range.minCreativeReach());
            case "min_reach" -> String.valueOf(range.minReach());
            case "mob_factor" -> String.valueOf(range.mobFactor());
            default -> "";
        };
    }
}
