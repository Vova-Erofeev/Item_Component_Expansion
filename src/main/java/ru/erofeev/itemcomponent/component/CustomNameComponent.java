package ru.erofeev.itemcomponent.component;

import io.papermc.paper.datacomponent.DataComponentTypes;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.minimessage.MiniMessage;
import net.kyori.adventure.text.serializer.plain.PlainTextComponentSerializer;
import org.bukkit.inventory.ItemStack;
import org.jetbrains.annotations.NotNull;

public class CustomNameComponent implements ComponentHandler {

    private static final PlainTextComponentSerializer PLAIN = PlainTextComponentSerializer.plainText();
    private static final MiniMessage MINI_MESSAGE = MiniMessage.miniMessage();

    @Override
    public @NotNull String getName() {
        return "custom_name";
    }

    @Override
    public @NotNull String resolve(@NotNull ItemStack item, @NotNull String field) {
        Component customName = item.getData(DataComponentTypes.CUSTOM_NAME);
        if (customName == null) return "";

        return switch (field) {
            case "", "plain" -> PLAIN.serialize(customName);
            case "minimessage" -> MINI_MESSAGE.serialize(customName);
            default -> "";
        };
    }
}
