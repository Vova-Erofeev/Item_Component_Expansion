package ru.erofeev.itemcomponent.component;

import io.papermc.paper.datacomponent.DataComponentTypes;
import io.papermc.paper.datacomponent.item.ChargedProjectiles;
import org.bukkit.inventory.ItemStack;
import org.jetbrains.annotations.NotNull;

public class ChargedProjectilesComponent implements ComponentHandler {

    @Override
    public @NotNull String getName() {
        return "charged_projectiles";
    }

    @Override
    public @NotNull String resolve(@NotNull ItemStack item, @NotNull String field) {
        ChargedProjectiles data = item.getData(DataComponentTypes.CHARGED_PROJECTILES);
        if (data == null) {
            return "";
        }

        return switch (field) {
            case "count" -> String.valueOf(data.projectiles().size());
            case "total_amount" -> String.valueOf(
                    data.projectiles().stream().mapToInt(ItemStack::getAmount).sum()
            );
            default -> "";
        };
    }
}
