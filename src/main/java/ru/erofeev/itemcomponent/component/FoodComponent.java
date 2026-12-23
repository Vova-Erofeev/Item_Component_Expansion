package ru.erofeev.itemcomponent.component;

import io.papermc.paper.datacomponent.DataComponentTypes;
import io.papermc.paper.datacomponent.item.FoodProperties;
import org.bukkit.inventory.ItemStack;
import org.jetbrains.annotations.NotNull;

public class FoodComponent implements ComponentHandler {

    @Override
    public @NotNull String getName() {
        return "food";
    }

    @Override
    public @NotNull String resolve(@NotNull ItemStack item, @NotNull String field) {
        FoodProperties food = item.getData(DataComponentTypes.FOOD);
        if (food == null) return "";

        return switch (field) {
            case "can_always_eat" -> String.valueOf(food.canAlwaysEat());
            case "nutrition" -> String.valueOf(food.nutrition());
            case "saturation" -> String.valueOf(food.saturation());
            default -> "";
        };
    }
}
