package ru.erofeev.itemcomponent.component;

import io.papermc.paper.datacomponent.DataComponentTypes;
import io.papermc.paper.datacomponent.item.ItemEnchantments;
import io.papermc.paper.registry.RegistryAccess;
import io.papermc.paper.registry.RegistryKey;
import org.bukkit.NamespacedKey;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.inventory.ItemStack;
import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class StoredEnchantmentsComponent implements ComponentHandler {

    @Override
    public @NotNull String getName() {
        return "stored_enchantments";
    }

    @Override
    public @NotNull String resolve(@NotNull ItemStack item, @NotNull String field) {
        ItemEnchantments data = item.getData(DataComponentTypes.STORED_ENCHANTMENTS);
        Map<Enchantment, Integer> enchants = data != null ? data.enchantments() : Collections.emptyMap();

        if (field.startsWith("has.")) {
            Enchantment ench = findEnchantment(field.substring("has.".length()));
            return ench != null ? String.valueOf(enchants.containsKey(ench)) : "false";
        }

        if (field.startsWith("level.")) {
            Enchantment ench = findEnchantment(field.substring("level.".length()));
            return ench != null ? String.valueOf(enchants.getOrDefault(ench, 0)) : "0";
        }

        if (data == null) {
            return "";
        }

        if (field.isEmpty()) {
            field = "all.id_and_level";
        }

        if (field.equals("count")) {
            return String.valueOf(enchants.size());
        }

        String[] parts = field.split("\\.", 2);
        if (parts.length < 2) {
            return "";
        }

        List<Map.Entry<Enchantment, Integer>> entries = new ArrayList<>(enchants.entrySet());

        if (parts[0].equals("all")) {
            String target = parts[1];
            if (!isValidTarget(target)) {
                return "";
            }
            String separator = target.equals("id_and_level") ? ". " : ": ";
            return IntStream.range(0, entries.size())
                    .mapToObj(i -> i + separator + resolveEntry(entries.get(i), target))
                    .collect(Collectors.joining("\n"));
        }

        int index;
        try {
            index = Integer.parseInt(parts[0]);
        } catch (NumberFormatException e) {
            return "";
        }

        if (index < 0 || index >= entries.size()) {
            return "";
        }

        return resolveEntry(entries.get(index), parts[1]);
    }

    private boolean isValidTarget(String target) {
        return target.equals("id") || target.equals("id_and_level") || target.equals("level");
    }

    private String resolveEntry(Map.Entry<Enchantment, Integer> entry, String field) {
        return switch (field) {
            case "id" -> entry.getKey().getKey().asString();
            case "id_and_level" -> "\"" + entry.getKey().getKey().asString() + "\": " + entry.getValue();
            case "level" -> String.valueOf(entry.getValue());
            default -> "";
        };
    }

    private Enchantment findEnchantment(String rawKey) {
        NamespacedKey key = NamespacedKey.fromString(rawKey);
        if (key == null) {
            return null;
        }
        return RegistryAccess.registryAccess()
                .getRegistry(RegistryKey.ENCHANTMENT)
                .get(key);
    }
}
