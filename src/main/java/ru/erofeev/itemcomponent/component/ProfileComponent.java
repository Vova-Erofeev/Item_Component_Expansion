package ru.erofeev.itemcomponent.component;

import io.papermc.paper.datacomponent.DataComponentTypes;
import io.papermc.paper.datacomponent.item.ResolvableProfile;
import org.bukkit.Bukkit;
import org.bukkit.inventory.ItemStack;
import org.jetbrains.annotations.NotNull;

import java.util.UUID;

public class ProfileComponent implements ComponentHandler {

    @Override
    public @NotNull String getName() {
        return "profile";
    }

    @Override
    public @NotNull String resolve(@NotNull ItemStack item, @NotNull String field) {
        ResolvableProfile profile = item.getData(DataComponentTypes.PROFILE);
        if (profile == null) {
            return "";
        }

        return switch (field) {
            case "dynamic" -> String.valueOf(profile.dynamic());
            case "name" -> profile.name() != null ? profile.name() : "";
            case "uuid" -> {
                UUID uuid = profile.uuid();
                if (uuid == null && profile.name() != null) {
                    uuid = Bukkit.getPlayerUniqueId(profile.name());
                }
                yield uuid != null ? uuid.toString() : "";
            }
            default -> "";
        };
    }
}
