package ru.erofeev.itemcomponent.component;

import io.papermc.paper.datacomponent.DataComponentTypes;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.minimessage.MiniMessage;
import net.kyori.adventure.text.serializer.plain.PlainTextComponentSerializer;
import org.bukkit.inventory.ItemStack;
import org.jetbrains.annotations.NotNull;

public class ItemNameComponent implements ComponentHandler {

    private static final PlainTextComponentSerializer PLAIN = PlainTextComponentSerializer.plainText();
    private static final MiniMessage MINI_MESSAGE = MiniMessage.miniMessage();

    @Override
    public @NotNull String getName() {
        return "item_name";
    }

    @Override
    public @NotNull String resolve(@NotNull ItemStack item, @NotNull String field) {
        Component itemName = item.getData(DataComponentTypes.ITEM_NAME);
        if (itemName == null) return "";

        return switch (field) {
            case "", "plain" -> PLAIN.serialize(itemName);
            case "minimessage" -> MINI_MESSAGE.serialize(itemName);
            default -> "";
        };
    }
}
