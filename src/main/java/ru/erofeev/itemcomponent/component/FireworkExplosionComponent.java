package ru.erofeev.itemcomponent.component;

import io.papermc.paper.datacomponent.DataComponentTypes;
import org.bukkit.Color;
import org.bukkit.FireworkEffect;
import org.bukkit.inventory.ItemStack;
import org.jetbrains.annotations.NotNull;

import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class FireworkExplosionComponent implements ComponentHandler {

    @Override
    public @NotNull String getName() {
        return "firework_explosion";
    }

    @Override
    public @NotNull String resolve(@NotNull ItemStack item, @NotNull String field) {
        FireworkEffect effect = item.getData(DataComponentTypes.FIREWORK_EXPLOSION);
        if (effect == null) {
            return "";
        }

        switch (field) {
            case "colors", "colors.all", "colors.all.rgb" -> {
                return joinColors(effect.getColors());
            }
            case "colors.count" -> {
                return String.valueOf(effect.getColors().size());
            }
            case "fade_colors", "fade_colors.all", "fade_colors.all.rgb" -> {
                return joinColors(effect.getFadeColors());
            }
            case "fade_colors.count" -> {
                return String.valueOf(effect.getFadeColors().size());
            }
            case "has_trail" -> {
                return String.valueOf(effect.hasTrail());
            }
            case "has_twinkle" -> {
                return String.valueOf(effect.hasFlicker());
            }
            case "shape" -> {
                return formatShape(effect.getType());
            }
        }

        if (field.startsWith("colors.")) {
            return resolveColorElement(effect.getColors(), field.substring("colors.".length()));
        }

        if (field.startsWith("fade_colors.")) {
            return resolveColorElement(effect.getFadeColors(), field.substring("fade_colors.".length()));
        }

        return "";
    }

    private String formatShape(FireworkEffect.Type type) {
        return switch (type) {
            case BURST -> "burst";
            case CREEPER -> "creeper";
            case BALL_LARGE -> "large_ball";
            case BALL -> "small_ball";
            case STAR -> "star";
        };
    }

    private String joinColors(List<Color> colors) {
        if (colors.isEmpty()) {
            return "";
        }
        return IntStream.range(0, colors.size())
                .mapToObj(i -> i + ": " + colors.get(i).asRGB())
                .collect(Collectors.joining("\n"));
    }

    private String resolveColorElement(List<Color> colors, String subField) {
        String[] parts = subField.split("\\.", 2);
        if (parts.length == 2 && !parts[1].equals("rgb")) {
            return "";
        }

        int idx;
        try {
            idx = Integer.parseInt(parts[0]);
        } catch (NumberFormatException e) {
            return "";
        }

        if (idx < 0 || idx >= colors.size()) {
            return "";
        }

        return String.valueOf(colors.get(idx).asRGB());
    }
}
