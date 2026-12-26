package ru.erofeev.itemcomponent.component;

import io.papermc.paper.datacomponent.DataComponentTypes;
import io.papermc.paper.datacomponent.item.ItemContainerContents;
import org.bukkit.inventory.ItemStack;
import org.jetbrains.annotations.NotNull;

import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class ContainerComponent implements ComponentHandler {

    @Override
    public @NotNull String getName() {
        return "container";
    }

    @Override
    public @NotNull String resolve(@NotNull ItemStack item, @NotNull String field) {
        ItemContainerContents data = item.getData(DataComponentTypes.CONTAINER);
        if (data == null) {
            return "";
        }

        List<ItemStack> items = data.contents();

        if (field.isEmpty()) {
            field = "all.id_and_amount";
        }

        if (field.equals("count")) {
            return String.valueOf(items.size());
        }

        if (field.equals("empty_count")) {
            long empty = items.stream().filter(stack -> stack == null || stack.isEmpty()).count();
            return String.valueOf(empty);
        }

        if (field.equals("occupied_count")) {
            long occupied = items.stream().filter(stack -> stack != null && !stack.isEmpty()).count();
            return String.valueOf(occupied);
        }

        if (field.equals("total_amount")) {
            int total = items.stream()
                    .filter(stack -> stack != null && !stack.isEmpty())
                    .mapToInt(ItemStack::getAmount)
                    .sum();
            return String.valueOf(total);
        }

        String[] parts = field.split("\\.", 2);
        if (parts.length < 2) {
            return "";
        }

        String target = parts[1];

        if (parts[0].equals("all")) {
            if (!isValidTarget(target) || items.isEmpty()) {
                return "";
            }
            String separator = target.equals("id_and_amount") ? ". " : ": ";
            return IntStream.range(0, items.size())
                    .filter(i -> items.get(i) != null && !items.get(i).isEmpty())
                    .mapToObj(i -> i + separator + resolveEntry(items.get(i), target))
                    .collect(Collectors.joining("\n"));
        }

        int index;
        try {
            index = Integer.parseInt(parts[0]);
        } catch (NumberFormatException e) {
            return "";
        }

        if (index < 0 || index >= items.size()) {
            return "";
        }

        ItemStack stack = items.get(index);
        if (stack == null || stack.isEmpty()) {
            return "";
        }

        return resolveEntry(stack, target);
    }

    private boolean isValidTarget(String target) {
        return target.equals("amount") || target.equals("id") || target.equals("id_and_amount");
    }

    private String resolveEntry(ItemStack stack, String field) {
        String id = stack.getType().key().asString();
        return switch (field) {
            case "amount" -> String.valueOf(stack.getAmount());
            case "id" -> id;
            case "id_and_amount" -> "\"" + id + "\": " + stack.getAmount();
            default -> "";
        };
    }
}
