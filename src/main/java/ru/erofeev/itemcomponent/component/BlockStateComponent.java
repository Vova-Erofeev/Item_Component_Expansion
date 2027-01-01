package ru.erofeev.itemcomponent.component;

import io.papermc.paper.datacomponent.DataComponentTypes;
import io.papermc.paper.datacomponent.item.BlockItemDataProperties;
import org.bukkit.block.BlockType;
import org.bukkit.block.data.BlockData;
import org.bukkit.inventory.ItemStack;
import org.jetbrains.annotations.NotNull;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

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

        return "";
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
}
