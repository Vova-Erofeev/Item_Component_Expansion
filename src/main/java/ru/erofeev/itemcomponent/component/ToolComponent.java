package ru.erofeev.itemcomponent.component;

import io.papermc.paper.datacomponent.DataComponentTypes;
import io.papermc.paper.datacomponent.item.Tool;
import io.papermc.paper.registry.set.RegistryKeySet;
import io.papermc.paper.registry.tag.Tag;
import net.kyori.adventure.util.TriState;
import org.bukkit.block.BlockType;
import org.bukkit.inventory.ItemStack;
import org.jetbrains.annotations.NotNull;

import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class ToolComponent implements ComponentHandler {

    @Override
    public @NotNull String getName() {
        return "tool";
    }

    @Override
    public @NotNull String resolve(@NotNull ItemStack item, @NotNull String field) {
        Tool tool = item.getData(DataComponentTypes.TOOL);
        if (tool == null) return "";

        switch (field) {
            case "can_destroy_blocks_in_creative" -> {
                return String.valueOf(tool.canDestroyBlocksInCreative());
            }
            case "damage_per_block" -> {
                return String.valueOf(tool.damagePerBlock());
            }
            case "default_mining_speed" -> {
                return String.valueOf(tool.defaultMiningSpeed());
            }
        }

        List<Tool.Rule> rules = tool.rules();
        if (field.equals("rules.count")) {
            return String.valueOf(rules.size());
        }

        if (field.startsWith("rules.")) {
            return resolveRule(rules, field.substring("rules.".length()));
        }

        return "";
    }

    private String resolveRule(List<Tool.Rule> rules, String subField) {
        String[] parts = subField.split("\\.", 2);
        if (parts.length < 2) {
            return "";
        }

        String target = parts[1];

        if (parts[0].equals("all")) {
            if (!isValidRuleField(target) || rules.isEmpty()) {
                return "";
            }
            return IntStream.range(0, rules.size())
                    .mapToObj(i -> i + ": " + resolveRuleField(rules.get(i), target))
                    .collect(Collectors.joining("\n"));
        }

        int index;
        try {
            index = Integer.parseInt(parts[0]);
        } catch (NumberFormatException e) {
            return "";
        }

        if (index < 0 || index >= rules.size()) {
            return "";
        }

        return resolveRuleField(rules.get(index), target);
    }

    private boolean isValidRuleField(String field) {
        return switch (field) {
            case "blocks", "correct_for_drops", "speed" -> true;
            default -> false;
        };
    }

    private String resolveRuleField(Tool.Rule rule, String field) {
        return switch (field) {
            case "blocks" -> {
                RegistryKeySet<BlockType> blocks = rule.blocks();
                if (blocks instanceof Tag<?> tag) {
                    yield "#" + tag.tagKey().key().asString();
                }
                yield blocks.values().stream()
                        .map(key -> key.key().asString())
                        .collect(Collectors.joining(", "));
            }
            case "correct_for_drops" -> switch (rule.correctForDrops()) {
                case TRUE -> "true";
                case FALSE -> "false";
                case NOT_SET -> "";
            };
            case "speed" -> rule.speed() != null ? String.valueOf(rule.speed()) : "";
            default -> "";
        };
    }
}
