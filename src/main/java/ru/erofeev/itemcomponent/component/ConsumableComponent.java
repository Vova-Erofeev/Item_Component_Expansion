package ru.erofeev.itemcomponent.component;

import io.papermc.paper.datacomponent.DataComponentTypes;
import io.papermc.paper.datacomponent.item.Consumable;
import org.bukkit.Sound;
import org.bukkit.inventory.ItemStack;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.Locale;

public class ConsumableComponent implements ComponentHandler {

    @Override
    public @NotNull String getName() {
        return "consumable";
    }

    @Override
    public @NotNull String resolve(@NotNull ItemStack item, @NotNull String field) {
        Consumable consumable = item.getData(DataComponentTypes.CONSUMABLE);
        if (consumable == null) {
            return "";
        }

        return switch (field) {
            case "animation" -> consumable.animation().name().toLowerCase(Locale.ROOT);
            case "consume_seconds" -> String.valueOf(consumable.consumeSeconds());
            case "has_consume_particles" -> String.valueOf(consumable.hasConsumeParticles());
            case "on_consume_effects.count" -> String.valueOf(consumable.consumeEffects().size());
            case "sound" -> soundToString(consumable.sound());
            default -> "";
        };
    }

    private String soundToString(@Nullable Sound sound) {
        return sound != null ? sound.location().asString() : "";
    }
}
