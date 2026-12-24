package ru.erofeev.itemcomponent.component;

import io.papermc.paper.datacomponent.DataComponentTypes;
import io.papermc.paper.datacomponent.item.BlockItemDataProperties;
import org.bukkit.block.BlockType;
import org.bukkit.block.data.BlockData;
import org.bukkit.inventory.ItemStack;
import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class BlockStateComponent implements ComponentHandler {

    @Override
    public @NotNull String getName() {
        return "block_state";
    }

    @Override
    public @NotNull String resolve(@NotNull ItemStack item, @NotNull String field) {
        BlockItemDataProperties data = item.getData(DataComponentTypes.BLOCK_DATA);
        if (data == null) {
            return "";
        }

        BlockType blockType = item.getType().asBlockType();
        if (blockType == null) {
            return "";
        }

        BlockData blockData = data.createBlockData(blockType);
        Map<String, String> props = parseProperties(blockData.getAsString(true));

        if (field.isEmpty()) {
            field = "all.key_and_value";
        }

        if (field.equals("count")) {
            return String.valueOf(props.size());
        }

        if (field.startsWith("has.")) {
            String key = field.substring("has.".length());
            return key.isEmpty() ? "" : String.valueOf(props.containsKey(key));
        }

        if (field.startsWith("value.")) {
            String key = field.substring("value.".length());
            return props.getOrDefault(key, "");
        }

        String[] parts = field.split("\\.", 2);
        if (parts.length < 2) {
            return "";
        }

        List<Map.Entry<String, String>> entries = new ArrayList<>(props.entrySet());

        if (parts[0].equals("all")) {
            String target = parts[1];
            if (!isValidTarget(target) || entries.isEmpty()) {
                return "";
            }
            String separator = target.equals("key_and_value") ? ". " : ": ";
            return IntStream.range(0, entries.size())
                    .mapToObj(i -> i + separator + resolveEntry(entries.get(i), target))
                    .collect(Collectors.joining("\n"));
        }

        int index;
        try {
            index = Integer.parseInt(parts[0]);
        } catch (NumberFormatException e) {
            return "";
        }

        if (index < 0 || index >= entries.size()) {
            return "";
        }

        return resolveEntry(entries.get(index), parts[1]);
    }

    private Map<String, String> parseProperties(String blockDataString) {
        int start = blockDataString.indexOf('[');
        int end = blockDataString.lastIndexOf(']');
        if (start == -1 || end == -1 || end <= start + 1) {
            return Collections.emptyMap();
        }

        String content = blockDataString.substring(start + 1, end);
        Map<String, String> map = new LinkedHashMap<>();
        for (String pair : content.split(",")) {
            String[] kv = pair.split("=", 2);
            if (kv.length == 2) {
                map.put(kv[0], kv[1]);
            }
        }
        return map;
    }

    private boolean isValidTarget(String target) {
        return target.equals("key") || target.equals("key_and_value") || target.equals("value");
    }

    private String resolveEntry(Map.Entry<String, String> entry, String field) {
        return switch (field) {
            case "key" -> entry.getKey();
            case "key_and_value" -> entry.getKey() + ": \"" + entry.getValue() + "\"";
            case "value" -> entry.getValue();
            default -> "";
        };
    }
}
