package ru.erofeev.itemcomponent.component;

import io.papermc.paper.datacomponent.DataComponentTypes;
import io.papermc.paper.datacomponent.item.BlocksAttacks;
import io.papermc.paper.datacomponent.item.blocksattacks.ItemDamageFunction;
import io.papermc.paper.registry.set.RegistryKeySet;
import io.papermc.paper.registry.tag.Tag;
import org.bukkit.Sound;
import org.bukkit.damage.DamageType;
import org.bukkit.inventory.ItemStack;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.stream.Collectors;

public class BlocksAttacksComponent implements ComponentHandler {

    @Override
    public @NotNull String getName() {
        return "blocks_attacks";
    }

    @Override
    public @NotNull String resolve(@NotNull ItemStack item, @NotNull String field) {
        BlocksAttacks data = item.getData(DataComponentTypes.BLOCKS_ATTACKS);
        if (data == null) {
            return "";
        }

        if (field.startsWith("item_damage.")) {
            ItemDamageFunction dmg = data.itemDamage();
            return switch (field.substring(12)) {
                case "base" -> String.valueOf(dmg.base());
                case "factor" -> String.valueOf(dmg.factor());
                case "threshold" -> String.valueOf(dmg.threshold());
                default -> "";
            };
        }

        return switch (field) {
            case "block_delay_seconds" -> String.valueOf(data.blockDelaySeconds());
            case "block_sound" -> soundKey(data.blockSound());
            case "bypassed_by" -> damageTypes(data.bypassedBy());
            case "damage_reductions.count" -> String.valueOf(data.damageReductions().size());
            case "disable_cooldown_scale" -> String.valueOf(data.disableCooldownScale());
            case "disable_sound" -> soundKey(data.disableSound());
            default -> "";
        };
    }

    private String damageTypes(@Nullable RegistryKeySet<DamageType> types) {
        if (types == null) {
            return "";
        }
        if (types instanceof Tag<?> tag) {
            return "#" + tag.tagKey().key().asString();
        }
        return types.values().stream()
                .map(entry -> entry.key().asString())
                .collect(Collectors.joining(", "));
    }

    private String soundKey(@Nullable Sound sound) {
        return sound != null ? sound.location().asString() : "";
    }
}
