package ru.erofeev.itemcomponent.component;

import io.papermc.paper.block.BlockPredicate;
import io.papermc.paper.datacomponent.DataComponentTypes;
import io.papermc.paper.datacomponent.item.ItemAdventurePredicate;
import io.papermc.paper.registry.set.RegistryKeySet;
import io.papermc.paper.registry.tag.Tag;
import org.bukkit.block.BlockType;
import org.bukkit.inventory.ItemStack;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class CanPlaceOnComponent implements ComponentHandler {

    @Override
    public @NotNull String getName() {
        return "can_place_on";
    }

    @Override
    public @NotNull String resolve(@NotNull ItemStack item, @NotNull String field) {
        ItemAdventurePredicate data = item.getData(DataComponentTypes.CAN_PLACE_ON);
        if (data == null) {
            return "";
        }

        List<BlockPredicate> predicates = data.predicates();

        if (field.equals("count")) {
            return String.valueOf(predicates.size());
        }

        String[] parts = field.split("\\.", 2);
        if (parts.length < 2) {
            return "";
        }

        String target = parts[1];

        if (parts[0].equals("all")) {
            if (!target.equals("blocks") || predicates.isEmpty()) {
                return "";
            }
            return IntStream.range(0, predicates.size())
                    .mapToObj(i -> i + ": " + formatBlocks(predicates.get(i).blocks()))
                    .collect(Collectors.joining("\n"));
        }

        int index;
        try {
            index = Integer.parseInt(parts[0]);
        } catch (NumberFormatException e) {
            return "";
        }

        if (index < 0 || index >= predicates.size()) {
            return "";
        }

        return target.equals("blocks") ? formatBlocks(predicates.get(index).blocks()) : "";
    }

    private @NotNull String formatBlocks(@Nullable RegistryKeySet<BlockType> set) {
        if (set == null) {
            return "";
        }
        if (set instanceof Tag<?> tag) {
            return "#" + tag.tagKey().key().asString();
        }
        return set.values().stream()
                .map(typedKey -> typedKey.key().asString())
                .collect(Collectors.joining(", "));
    }
}
