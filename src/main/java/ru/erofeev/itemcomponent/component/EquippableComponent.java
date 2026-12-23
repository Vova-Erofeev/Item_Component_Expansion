package ru.erofeev.itemcomponent.component;

import io.papermc.paper.datacomponent.DataComponentTypes;
import io.papermc.paper.datacomponent.item.Equippable;
import io.papermc.paper.registry.set.RegistryKeySet;
import io.papermc.paper.registry.tag.Tag;
import net.kyori.adventure.key.Key;
import org.bukkit.Sound;
import org.bukkit.entity.EntityType;
import org.bukkit.inventory.ItemStack;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.List;
import java.util.Locale;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class EquippableComponent implements ComponentHandler {

    @Override
    public @NotNull String getName() {
        return "equippable";
    }

    @Override
    public @NotNull String resolve(@NotNull ItemStack item, @NotNull String field) {
        Equippable eq = item.getData(DataComponentTypes.EQUIPPABLE);
        if (eq == null) return "";

        if (field.equals("allowed_entities") || field.equals("allowed_entities.all")) {
            return formatAllowedEntities(eq.allowedEntities());
        }
        if (field.equals("allowed_entities.count")) {
            return String.valueOf(extractAllowedEntities(eq.allowedEntities()).size());
        }
        if (field.startsWith("allowed_entities.")) {
            return resolveAllowedEntityByIndex(eq.allowedEntities(), field.substring("allowed_entities.".length()));
        }

        return switch (field) {
            case "asset_id" -> keyToString(eq.assetId());
            case "camera_overlay" -> keyToString(eq.cameraOverlay());
            case "can_be_sheared" -> String.valueOf(eq.canBeSheared());
            case "damage_on_hurt" -> String.valueOf(eq.damageOnHurt());
            case "dispensable" -> String.valueOf(eq.dispensable());
            case "equip_on_interact" -> String.valueOf(eq.equipOnInteract());
            case "equip_sound" -> soundToString(eq.equipSound());
            case "shearing_sound" -> soundToString(eq.shearSound());
            case "slot" -> eq.slot().name().toLowerCase(Locale.ROOT);
            case "swappable" -> String.valueOf(eq.swappable());
            default -> "";
        };
    }

    private @NotNull List<String> extractAllowedEntities(@Nullable RegistryKeySet<EntityType> set) {
        if (set == null) return List.of();
        if (set instanceof Tag<?> tag) {
            return List.of("#" + tag.tagKey().key().asString());
        }
        return set.values().stream()
                .map(typedKey -> typedKey.key().asString())
                .toList();
    }

    private @NotNull String formatAllowedEntities(@Nullable RegistryKeySet<EntityType> set) {
        if (set == null) return "";
        if (set instanceof Tag<?> tag) {
            return "#" + tag.tagKey().key().asString();
        }
        List<String> keys = extractAllowedEntities(set);
        return IntStream.range(0, keys.size())
                .mapToObj(i -> i + ": " + keys.get(i))
                .collect(Collectors.joining("\n"));
    }

    private @NotNull String resolveAllowedEntityByIndex(@Nullable RegistryKeySet<EntityType> set, @NotNull String rawIndex) {
        List<String> entries = extractAllowedEntities(set);
        try {
            int index = Integer.parseInt(rawIndex);
            return (index >= 0 && index < entries.size()) ? entries.get(index) : "";
        } catch (NumberFormatException ignored) {
            return "";
        }
    }

    private String keyToString(@Nullable Key key) {
        return key != null ? key.asString() : "";
    }

    private String soundToString(@Nullable Sound sound) {
        return sound != null ? sound.location().asString() : "";
    }
}
