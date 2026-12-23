package ru.erofeev.itemcomponent.component;

import io.papermc.paper.datacomponent.DataComponentTypes;
import io.papermc.paper.datacomponent.item.PotionContents;
import org.bukkit.Color;
import org.bukkit.inventory.ItemStack;
import org.bukkit.potion.PotionEffect;
import org.jetbrains.annotations.NotNull;

import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class PotionContentsComponent implements ComponentHandler {

    @Override
    public @NotNull String getName() {
        return "potion_contents";
    }

    @Override
    public @NotNull String resolve(@NotNull ItemStack item, @NotNull String field) {
        PotionContents contents = item.getData(DataComponentTypes.POTION_CONTENTS);
        if (contents == null) {
            return "";
        }

        switch (field) {
            case "custom_color", "custom_color.rgb" -> {
                Color color = contents.customColor();
                return color != null ? String.valueOf(color.asRGB()) : "";
            }
            case "custom_color.hex" -> {
                Color color = contents.customColor();
                return color != null ? String.format("#%06X", (0xFFFFFF & color.asRGB())) : "";
            }
            case "custom_name" -> {
                return contents.customName() != null ? contents.customName() : "";
            }
            case "potion" -> {
                return contents.potion() != null ? contents.potion().key().asString() : "";
            }
        }

        List<PotionEffect> effects = contents.customEffects();
        if (field.equals("custom_effects.count")) {
            return String.valueOf(effects.size());
        }

        if (field.startsWith("custom_effects.")) {
            return resolvePotionEffect(effects, field.substring("custom_effects.".length()));
        }

        return "";
    }

    private String resolvePotionEffect(List<PotionEffect> effects, String subField) {
        String[] parts = subField.split("\\.", 2);
        if (parts.length < 2) {
            return "";
        }

        String target = parts[1];

        if (parts[0].equals("all")) {
            if (!isValidEffectField(target) || effects.isEmpty()) {
                return "";
            }
            return IntStream.range(0, effects.size())
                    .mapToObj(i -> i + ": " + resolveEffectField(effects.get(i), target))
                    .collect(Collectors.joining("\n"));
        }

        int index;
        try {
            index = Integer.parseInt(parts[0]);
        } catch (NumberFormatException e) {
            return "";
        }

        if (index < 0 || index >= effects.size()) {
            return "";
        }

        return resolveEffectField(effects.get(index), target);
    }

    private boolean isValidEffectField(String field) {
        return switch (field) {
            case "ambient", "amplifier", "duration", "id", "show_particles", "show_icon" -> true;
            default -> false;
        };
    }

    private String resolveEffectField(PotionEffect pe, String field) {
        return switch (field) {
            case "ambient" -> String.valueOf(pe.isAmbient());
            case "amplifier" -> String.valueOf(pe.getAmplifier());
            case "duration" -> String.valueOf(pe.getDuration());
            case "id" -> pe.getType().key().asString();
            case "show_particles" -> String.valueOf(pe.hasParticles());
            case "show_icon" -> String.valueOf(pe.hasIcon());
            default -> "";
        };
    }
}
