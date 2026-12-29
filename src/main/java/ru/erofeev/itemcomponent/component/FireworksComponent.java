package ru.erofeev.itemcomponent.component;

import io.papermc.paper.datacomponent.DataComponentTypes;
import io.papermc.paper.datacomponent.item.Fireworks;
import org.bukkit.Color;
import org.bukkit.FireworkEffect;
import org.bukkit.inventory.ItemStack;
import org.jetbrains.annotations.NotNull;

import java.util.List;
import java.util.Locale;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class FireworksComponent implements ComponentHandler {

    @Override
    public @NotNull String getName() {
        return "fireworks";
    }

    @Override
    public @NotNull String resolve(@NotNull ItemStack item, @NotNull String field) {
        Fireworks fireworks = item.getData(DataComponentTypes.FIREWORKS);
        if (fireworks == null) {
            return "";
        }

        if (field.equals("flight_duration")) {
            return String.valueOf(fireworks.flightDuration());
        }

        List<FireworkEffect> explosions = fireworks.effects();
        if (field.equals("explosions.count")) {
            return String.valueOf(explosions.size());
        }

        if (field.startsWith("explosions.")) {
            return resolveExplosion(explosions, field.substring("explosions.".length()));
        }

        return "";
    }

    private String resolveExplosion(List<FireworkEffect> list, String subField) {
        String[] parts = subField.split("\\.", 2);
        if (parts.length < 2) {
            return "";
        }

        String target = parts[1];

        if (parts[0].equals("all")) {
            if (!isValidExplosionField(target) || list.isEmpty()) {
                return "";
            }
            return IntStream.range(0, list.size())
                    .mapToObj(i -> i + ": " + resolveSingleExplosion(list.get(i), target))
                    .collect(Collectors.joining("\n"));
        }

        int index;
        try {
            index = Integer.parseInt(parts[0]);
        } catch (NumberFormatException e) {
            return "";
        }

        if (index < 0 || index >= list.size()) {
            return "";
        }

        return resolveSingleExplosion(list.get(index), target);
    }

    private boolean isValidExplosionField(String target) {
        return switch (target) {
            case "colors", "colors.count", "fade_colors", "fade_colors.count", "has_trail", "has_twinkle", "shape" -> true;
            default -> {
                if (target.startsWith("colors.")) {
                    yield isValidColorSubField(target.substring("colors.".length()));
                }
                if (target.startsWith("fade_colors.")) {
                    yield isValidColorSubField(target.substring("fade_colors.".length()));
                }
                yield false;
            }
        };
    }

    private boolean isValidColorSubField(String subField) {
        if (subField.equals("all") || subField.equals("all.rgb") || subField.equals("all.hex")) {
            return true;
        }
        String[] parts = subField.split("\\.", 2);
        try {
            if (Integer.parseInt(parts[0]) < 0) {
                return false;
            }
        } catch (NumberFormatException e) {
            return false;
        }
        return parts.length == 1 || parts[1].equals("rgb") || parts[1].equals("hex");
    }

    private String resolveSingleExplosion(FireworkEffect effect, String target) {
        switch (target) {
            case "colors" -> {
                return resolveColors(effect.getColors(), "all.rgb");
            }
            case "colors.count" -> {
                return String.valueOf(effect.getColors().size());
            }
            case "has_trail" -> {
                return String.valueOf(effect.hasTrail());
            }
            case "has_twinkle" -> {
                return String.valueOf(effect.hasFlicker());
            }
            case "fade_colors" -> {
                return resolveColors(effect.getFadeColors(), "all.rgb");
            }
            case "fade_colors.count" -> {
                return String.valueOf(effect.getFadeColors().size());
            }
            case "shape" -> {
                return formatShape(effect.getType());
            }
        }

        if (target.startsWith("colors.")) {
            return resolveColors(effect.getColors(), target.substring("colors.".length()));
        }

        if (target.startsWith("fade_colors.")) {
            return resolveColors(effect.getFadeColors(), target.substring("fade_colors.".length()));
        }

        return "";
    }

    private String resolveColors(List<Color> colors, String subField) {
        if (subField.equals("all") || subField.equals("all.rgb")) {
            return joinColors(colors, "rgb");
        }
        if (subField.equals("all.hex")) {
            return joinColors(colors, "hex");
        }

        String[] parts = subField.split("\\.", 2);
        int idx;
        try {
            idx = Integer.parseInt(parts[0]);
        } catch (NumberFormatException e) {
            return "";
        }

        if (idx < 0 || idx >= colors.size()) {
            return "";
        }

        String format = parts.length == 2 ? parts[1] : "rgb";
        return formatColor(colors.get(idx), format);
    }

    private String joinColors(List<Color> colors, String format) {
        if (colors.isEmpty()) {
            return "";
        }
        return IntStream.range(0, colors.size())
                .mapToObj(i -> i + ": " + formatColor(colors.get(i), format))
                .collect(Collectors.joining("\n"));
    }

    private String formatColor(Color color, String format) {
        return switch (format) {
            case "hex" -> String.format(Locale.ROOT, "#%06X", (0xFFFFFF & color.asRGB()));
            case "rgb" -> String.valueOf(color.asRGB());
            default -> "";
        };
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
}
