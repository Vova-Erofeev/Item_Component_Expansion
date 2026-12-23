package ru.erofeev.itemcomponent.component;

import io.papermc.paper.datacomponent.DataComponentTypes;
import io.papermc.paper.datacomponent.item.BannerPatternLayers;
import io.papermc.paper.registry.RegistryAccess;
import io.papermc.paper.registry.RegistryKey;
import org.bukkit.NamespacedKey;
import org.bukkit.block.banner.Pattern;
import org.bukkit.inventory.ItemStack;
import org.jetbrains.annotations.NotNull;

import java.util.List;
import java.util.Locale;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class BannerPatternsComponent implements ComponentHandler {

    @Override
    public @NotNull String getName() {
        return "banner_patterns";
    }

    @Override
    public @NotNull String resolve(@NotNull ItemStack item, @NotNull String field) {
        BannerPatternLayers data = item.getData(DataComponentTypes.BANNER_PATTERNS);
        if (data == null) {
            return "";
        }

        List<Pattern> patterns = data.patterns();
        if (field.equals("count")) {
            return String.valueOf(patterns.size());
        }

        String[] parts = field.split("\\.", 2);
        if (parts.length < 2) {
            return "";
        }

        String target = parts[1];

        if (parts[0].equals("all")) {
            if (!isValidField(target) || patterns.isEmpty()) {
                return "";
            }
            return IntStream.range(0, patterns.size())
                    .mapToObj(i -> i + ": " + resolvePatternField(patterns.get(i), target))
                    .collect(Collectors.joining("\n"));
        }

        int index;
        try {
            index = Integer.parseInt(parts[0]);
        } catch (NumberFormatException e) {
            return "";
        }

        if (index < 0 || index >= patterns.size()) {
            return "";
        }

        return resolvePatternField(patterns.get(index), target);
    }

    private boolean isValidField(String field) {
        return field.equals("color") || field.equals("pattern");
    }

    private String resolvePatternField(Pattern pattern, String field) {
        return switch (field) {
            case "color" -> pattern.getColor().name().toLowerCase(Locale.ROOT);
            case "pattern" -> {
                NamespacedKey key = RegistryAccess.registryAccess()
                        .getRegistry(RegistryKey.BANNER_PATTERN)
                        .getKey(pattern.getPattern());
                yield key != null ? key.asString() : "";
            }
            default -> "";
        };
    }
}
