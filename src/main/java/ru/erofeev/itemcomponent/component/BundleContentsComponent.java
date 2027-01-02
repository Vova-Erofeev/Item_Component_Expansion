package ru.erofeev.itemcomponent.component;

import io.papermc.paper.datacomponent.DataComponentTypes;
import io.papermc.paper.datacomponent.item.BundleContents;
import org.bukkit.inventory.ItemStack;
import org.jetbrains.annotations.NotNull;

public class BundleContentsComponent implements ComponentHandler {

    @Override
    public @NotNull String getName() {
        return "bundle_contents";
    }

    @Override
    public @NotNull String resolve(@NotNull ItemStack item, @NotNull String field) {
        BundleContents data = item.getData(DataComponentTypes.BUNDLE_CONTENTS);
        if (data == null) {
            return "";
        }

        return switch (field) {
            case "count" -> String.valueOf(data.contents().size());
            case "percent" -> String.valueOf(calculateUsedPercent(data));
            case "remaining" -> String.valueOf(Math.max(0, 64 - calculateUsedWeight(data)));
            case "remaining_percent" -> String.valueOf(Math.max(0, 100 - calculateUsedPercent(data)));
            case "total_amount" -> String.valueOf(
                    data.contents().stream().mapToInt(ItemStack::getAmount).sum()
            );
            case "weight" -> String.valueOf(calculateUsedWeight(data));
            default -> "";
        };
    }

    private long calculateUsedWeight(BundleContents data) {
        double fraction = calculateUsedFraction(data);
        return Math.min(64, Math.max(0, Math.round(fraction * 64.0)));
    }

    private long calculateUsedPercent(BundleContents data) {
        double fraction = calculateUsedFraction(data);
        return Math.min(100, Math.max(0, Math.round(fraction * 100.0)));
    }

    private double calculateUsedFraction(BundleContents data) {
        double totalFraction = 0.0;
        for (ItemStack stack : data.contents()) {
            totalFraction += getItemFraction(stack) * stack.getAmount();
        }
        return totalFraction;
    }

    private double getItemFraction(ItemStack stack) {
        BundleContents nested = stack.getData(DataComponentTypes.BUNDLE_CONTENTS);
        if (nested != null) {
            return (1.0 / 16.0) + calculateUsedFraction(nested);
        }

        Integer customMaxStack = stack.getData(DataComponentTypes.MAX_STACK_SIZE);
        int maxStack = (customMaxStack != null && customMaxStack > 0)
                ? customMaxStack
                : Math.max(1, stack.getMaxStackSize());

        return 1.0 / maxStack;
    }
}
