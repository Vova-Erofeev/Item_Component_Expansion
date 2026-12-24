package ru.erofeev.itemcomponent.component;

import io.papermc.paper.datacomponent.DataComponentTypes;
import io.papermc.paper.datacomponent.item.BlocksAttacks;
import io.papermc.paper.datacomponent.item.blocksattacks.DamageReduction;
import io.papermc.paper.datacomponent.item.blocksattacks.ItemDamageFunction;
import io.papermc.paper.registry.set.RegistryKeySet;
import io.papermc.paper.registry.tag.Tag;
import org.bukkit.Sound;
import org.bukkit.damage.DamageType;
import org.bukkit.inventory.ItemStack;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class BlocksAttacksComponent implements ComponentHandler {

    @Override
    public @NotNull String getName() {
        return "blocks_attacks";
    }

    @Override
    public @NotNull String resolve(@NotNull ItemStack item, @NotNull String field) {
        BlocksAttacks ba = item.getData(DataComponentTypes.BLOCKS_ATTACKS);
        if (ba == null) {
            return "";
        }

        switch (field) {
            case "block_delay_seconds" -> {
                return String.valueOf(ba.blockDelaySeconds());
            }
            case "block_sound" -> {
                return soundToString(ba.blockSound());
            }
            case "bypassed_by" -> {
                return formatDamageTypes(ba.bypassedBy());
            }
            case "disable_cooldown_scale" -> {
                return String.valueOf(ba.disableCooldownScale());
            }
            case "disable_sound" -> {
                return soundToString(ba.disableSound());
            }
        }

        ItemDamageFunction itemDamage = ba.itemDamage();
        if (field.startsWith("item_damage.")) {
            String sub = field.substring("item_damage.".length());
            return switch (sub) {
                case "base" -> String.valueOf(itemDamage.base());
                case "factor" -> String.valueOf(itemDamage.factor());
                case "threshold" -> String.valueOf(itemDamage.threshold());
                default -> "";
            };
        }

        List<DamageReduction> reductions = ba.damageReductions();
        if (field.equals("damage_reductions.count")) {
            return String.valueOf(reductions.size());
        }

        if (field.startsWith("damage_reductions.")) {
            return resolveDamageReduction(reductions, field.substring("damage_reductions.".length()));
        }

        return "";
    }

    private String resolveDamageReduction(List<DamageReduction> list, String subField) {
        String[] parts = subField.split("\\.", 2);
        if (parts.length < 2) {
            return "";
        }

        String target = parts[1];

        if (parts[0].equals("all")) {
            if (!isValidReductionField(target) || list.isEmpty()) {
                return "";
            }
            return IntStream.range(0, list.size())
                    .mapToObj(i -> i + ": " + resolveSingleReduction(list.get(i), target))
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

        return resolveSingleReduction(list.get(index), target);
    }

    private boolean isValidReductionField(String field) {
        return switch (field) {
            case "base", "factor", "horizontal_blocking_angle", "type" -> true;
            default -> false;
        };
    }

    private String resolveSingleReduction(DamageReduction dr, String field) {
        return switch (field) {
            case "base" -> String.valueOf(dr.base());
            case "factor" -> String.valueOf(dr.factor());
            case "horizontal_blocking_angle" -> String.valueOf(dr.horizontalBlockingAngle());
            case "type" -> formatDamageTypes(dr.type());
            default -> "";
        };
    }

    private String formatDamageTypes(@Nullable RegistryKeySet<DamageType> set) {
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

    private String soundToString(@Nullable Sound sound) {
        return sound != null ? sound.location().asString() : "";
    }
}
