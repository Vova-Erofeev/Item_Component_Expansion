package ru.erofeev.itemcomponent.component;

import io.papermc.paper.datacomponent.DataComponentTypes;
import io.papermc.paper.datacomponent.item.ItemArmorTrim;
import io.papermc.paper.registry.RegistryAccess;
import io.papermc.paper.registry.RegistryKey;
import org.bukkit.NamespacedKey;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.trim.ArmorTrim;
import org.jetbrains.annotations.NotNull;

public class TrimComponent implements ComponentHandler {

    @Override
    public @NotNull String getName() {
        return "trim";
    }

    @Override
    public @NotNull String resolve(@NotNull ItemStack item, @NotNull String field) {
        ItemArmorTrim data = item.getData(DataComponentTypes.TRIM);
        if (data == null) {
            return "";
        }

        ArmorTrim trim = data.armorTrim();
        return switch (field) {
            case "material" -> {
                NamespacedKey key = RegistryAccess.registryAccess()
                        .getRegistry(RegistryKey.TRIM_MATERIAL)
                        .getKey(trim.getMaterial());
                yield key != null ? key.asString() : "";
            }
            case "pattern" -> {
                NamespacedKey key = RegistryAccess.registryAccess()
                        .getRegistry(RegistryKey.TRIM_PATTERN)
                        .getKey(trim.getPattern());
                yield key != null ? key.asString() : "";
            }
            default -> "";
        };
    }
}
