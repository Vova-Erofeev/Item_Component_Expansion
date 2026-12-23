package ru.erofeev.itemcomponent.component;

import io.papermc.paper.datacomponent.DataComponentTypes;
import io.papermc.paper.datacomponent.item.ItemLore;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.minimessage.MiniMessage;
import net.kyori.adventure.text.serializer.plain.PlainTextComponentSerializer;
import org.bukkit.inventory.ItemStack;
import org.jetbrains.annotations.NotNull;

import java.util.List;
import java.util.stream.Collectors;

public class LoreComponent implements ComponentHandler {

    private static final PlainTextComponentSerializer PLAIN = PlainTextComponentSerializer.plainText();
    private static final MiniMessage MINI_MESSAGE = MiniMessage.miniMessage();

    @Override
    public @NotNull String getName() {
        return "lore";
    }

    @Override
    public @NotNull String resolve(@NotNull ItemStack item, @NotNull String field) {
        ItemLore lore = item.getData(DataComponentTypes.LORE);
        if (lore == null) return "";

        List<Component> lines = lore.lines();

        if (field.equals("count")) {
            return String.valueOf(lines.size());
        }

        if (lines.isEmpty()) return "";

        if (field.equals("minimessage")) {
            return lines.stream()
                    .map(MINI_MESSAGE::serialize)
                    .collect(Collectors.joining("\n"));
        }

        if (field.startsWith("minimessage.")) {
            return getLine(lines, field.substring(12), true);
        }

        if (field.isEmpty() || field.equals("plain")) {
            return lines.stream()
                    .map(PLAIN::serialize)
                    .collect(Collectors.joining("\n"));
        }

        if (field.startsWith("plain.")) {
            return getLine(lines, field.substring(6), false);
        }

        return getLine(lines, field, false);
    }

    private String getLine(List<Component> lines, String indexStr, boolean useMiniMessage) {
        try {
            int idx = Integer.parseInt(indexStr);
            if (idx < 0 || idx >= lines.size()) return "";
            Component line = lines.get(idx);
            return useMiniMessage ? MINI_MESSAGE.serialize(line) : PLAIN.serialize(line);
        } catch (NumberFormatException e) {
            return "";
        }
    }
}
