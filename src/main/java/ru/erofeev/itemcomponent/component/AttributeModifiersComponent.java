package ru.erofeev.itemcomponent.component;

import io.papermc.paper.datacomponent.DataComponentTypes;
import io.papermc.paper.datacomponent.item.ItemAttributeModifiers;
import io.papermc.paper.datacomponent.item.attribute.AttributeModifierDisplay;
import net.kyori.adventure.text.minimessage.MiniMessage;
import net.kyori.adventure.text.serializer.plain.PlainTextComponentSerializer;
import org.bukkit.NamespacedKey;
import org.bukkit.Registry;
import org.bukkit.inventory.ItemStack;
import org.jetbrains.annotations.NotNull;

import java.util.List;
import java.util.Locale;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class AttributeModifiersComponent implements ComponentHandler {

    private static final PlainTextComponentSerializer PLAIN = PlainTextComponentSerializer.plainText();
    private static final MiniMessage MINI_MESSAGE = MiniMessage.miniMessage();

    @Override
    public @NotNull String getName() {
        return "attribute_modifiers";
    }

    @Override
    public @NotNull String resolve(@NotNull ItemStack item, @NotNull String field) {
        ItemAttributeModifiers data = item.getData(DataComponentTypes.ATTRIBUTE_MODIFIERS);
        if (data == null) {
            return "";
        }

        List<ItemAttributeModifiers.Entry> entries = data.modifiers();

        if (field.equals("count")) {
            return String.valueOf(entries.size());
        }

        String[] parts = field.split("\\.", 2);
        if (parts.length < 2) {
            return "";
        }

        String subField = parts[1];

        if (parts[0].equals("all")) {
            if (!isValidEntryField(subField) || entries.isEmpty()) {
                return "";
            }
            return IntStream.range(0, entries.size())
                    .mapToObj(i -> i + ": " + resolveEntry(entries.get(i), subField))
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

        return resolveEntry(entries.get(index), subField);
    }

    private boolean isValidEntryField(String subField) {
        return switch (subField) {
            case "amount",
                 "display.type",
                 "display.value",
                 "display.value_plain",
                 "display.value_minimessage",
                 "id",
                 "operation",
                 "slot",
                 "type" -> true;
            default -> false;
        };
    }

    private String resolveEntry(ItemAttributeModifiers.Entry entry, String subField) {
        AttributeModifierDisplay display = entry.display();

        return switch (subField) {
            case "amount" -> String.valueOf(entry.modifier().getAmount());
            case "display.type" -> {
                if (display instanceof AttributeModifierDisplay.Hidden) {
                    yield "hidden";
                } else if (display instanceof AttributeModifierDisplay.OverrideText) {
                    yield "override";
                }
                yield "default";
            }
            case "display.value", "display.value_plain" -> {
                if (display instanceof AttributeModifierDisplay.OverrideText override) {
                    yield PLAIN.serialize(override.text());
                }
                yield "";
            }
            case "display.value_minimessage" -> {
                if (display instanceof AttributeModifierDisplay.OverrideText override) {
                    yield MINI_MESSAGE.serialize(override.text());
                }
                yield "";
            }
            case "id" -> entry.modifier().getKey().asString();
            case "operation" -> switch (entry.modifier().getOperation()) {
                case ADD_SCALAR -> "add_multiplied_base";
                case MULTIPLY_SCALAR_1 -> "add_multiplied_total";
                case ADD_NUMBER -> "add_value";
            };
            case "slot" -> entry.getGroup().toString().toLowerCase(Locale.ROOT);
            case "type" -> {
                NamespacedKey key = Registry.ATTRIBUTE.getKey(entry.attribute());
                yield key != null ? key.asString() : "";
            }
            default -> "";
        };
    }
}
