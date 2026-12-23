package ru.erofeev.itemcomponent.component;

import io.papermc.paper.datacomponent.DataComponentTypes;
import io.papermc.paper.datacomponent.item.CustomModelData;
import org.bukkit.Color;
import org.bukkit.inventory.ItemStack;
import org.jetbrains.annotations.NotNull;

import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class CustomModelDataComponent implements ComponentHandler {

    @Override
    public @NotNull String getName() {
        return "custom_model_data";
    }

    @Override
    public @NotNull String resolve(@NotNull ItemStack item, @NotNull String field) {
        CustomModelData cmd = item.getData(DataComponentTypes.CUSTOM_MODEL_DATA);
        if (cmd == null) return "";

        return switch (field) {
            case "colors.all.hex" -> joinIndexedColors(cmd.colors(), "hex");
            case "colors", "colors.all", "colors.all.rgb" -> joinIndexedColors(cmd.colors(), "rgb");
            case "colors.count" -> String.valueOf(cmd.colors().size());
            case "flags", "flags.all" -> joinIndexedList(cmd.flags());
            case "flags.count" -> String.valueOf(cmd.flags().size());
            case "floats", "floats.all" -> joinIndexedList(cmd.floats());
            case "floats.count" -> String.valueOf(cmd.floats().size());
            case "strings", "strings.all" -> joinIndexedList(cmd.strings());
            case "strings.count" -> String.valueOf(cmd.strings().size());
            default -> {
                if (field.startsWith("colors.")) {
                    yield resolveColorElement(cmd.colors(), field.substring("colors.".length()));
                }
                if (field.startsWith("flags.")) {
                    yield getListElement(cmd.flags(), field.substring("flags.".length()));
                }
                if (field.startsWith("floats.")) {
                    yield getListElement(cmd.floats(), field.substring("floats.".length()));
                }
                if (field.startsWith("strings.")) {
                    yield getListElement(cmd.strings(), field.substring("strings.".length()));
                }
                yield "";
            }
        };
    }

    private String resolveColorElement(List<Color> colors, String subField) {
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

    private String joinIndexedColors(List<Color> colors, String format) {
        if (colors.isEmpty()) {
            return "";
        }
        return IntStream.range(0, colors.size())
                .mapToObj(i -> i + ": " + formatColor(colors.get(i), format))
                .collect(Collectors.joining("\n"));
    }

    private String formatColor(Color color, String format) {
        return switch (format) {
            case "hex" -> String.format("#%06X", (0xFFFFFF & color.asRGB()));
            case "rgb" -> String.valueOf(color.asRGB());
            default -> "";
        };
    }

    private String joinIndexedList(List<?> list) {
        if (list.isEmpty()) {
            return "";
        }
        return IntStream.range(0, list.size())
                .mapToObj(i -> i + ": " + list.get(i))
                .collect(Collectors.joining("\n"));
    }

    private String getListElement(List<?> list, String indexStr) {
        try {
            int idx = Integer.parseInt(indexStr);
            return (idx >= 0 && idx < list.size()) ? String.valueOf(list.get(idx)) : "";
        } catch (NumberFormatException e) {
            return "";
        }
    }
}
