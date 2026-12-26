package ru.erofeev.itemcomponent.component;

import io.papermc.paper.datacomponent.DataComponentTypes;
import io.papermc.paper.datacomponent.item.DamageResistant;
import io.papermc.paper.registry.set.RegistryKeySet;
import io.papermc.paper.registry.tag.Tag;
import org.bukkit.damage.DamageType;
import org.bukkit.inventory.ItemStack;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class DamageResistantComponent implements ComponentHandler {

    @Override
    public @NotNull String getName() {
        return "damage_resistant";
    }

    @Override
    public @NotNull String resolve(@NotNull ItemStack item, @NotNull String field) {
        DamageResistant data = item.getData(DataComponentTypes.DAMAGE_RESISTANT);
        if (data == null) {
            return "";
        }

        RegistryKeySet<DamageType> types = data.types();

        return switch (field) {
            case "types", "types.all" -> formatTypes(types);
            case "types.count" -> String.valueOf(extractTypes(types).size());
            default -> {
                if (field.startsWith("types.")) {
                    yield resolveTypeByIndex(types, field.substring("types.".length()));
                }
                yield "";
            }
        };
    }

    private @NotNull List<String> extractTypes(@Nullable RegistryKeySet<DamageType> set) {
        if (set == null) {
            return List.of();
        }
        if (set instanceof Tag<?> tag) {
            return List.of("#" + tag.tagKey().key().asString());
        }
        return set.values().stream()
                .map(typedKey -> typedKey.key().asString())
                .toList();
    }

    private @NotNull String formatTypes(@Nullable RegistryKeySet<DamageType> set) {
        if (set == null) {
            return "";
        }
        if (set instanceof Tag<?> tag) {
            return "#" + tag.tagKey().key().asString();
        }
        List<String> keys = extractTypes(set);
        return IntStream.range(0, keys.size())
                .mapToObj(i -> i + ": " + keys.get(i))
                .collect(Collectors.joining("\n"));
    }

    private @NotNull String resolveTypeByIndex(@Nullable RegistryKeySet<DamageType> set, @NotNull String rawIndex) {
        List<String> entries = extractTypes(set);
        try {
            int index = Integer.parseInt(rawIndex);
            return (index >= 0 && index < entries.size()) ? entries.get(index) : "";
        } catch (NumberFormatException ignored) {
            return "";
        }
    }
}
