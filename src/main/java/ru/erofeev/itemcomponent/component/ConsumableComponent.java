package ru.erofeev.itemcomponent.component;

import io.papermc.paper.datacomponent.DataComponentTypes;
import io.papermc.paper.datacomponent.item.Consumable;
import io.papermc.paper.datacomponent.item.consumable.ConsumeEffect;
import io.papermc.paper.registry.set.RegistryKeySet;
import io.papermc.paper.registry.tag.Tag;
import org.bukkit.NamespacedKey;
import org.bukkit.Registry;
import org.bukkit.Sound;
import org.bukkit.inventory.ItemStack;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.List;
import java.util.Locale;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class ConsumableComponent implements ComponentHandler {

    @Override
    public @NotNull String getName() {
        return "consumable";
    }

    @Override
    public @NotNull String resolve(@NotNull ItemStack item, @NotNull String field) {
        Consumable consumable = item.getData(DataComponentTypes.CONSUMABLE);
        if (consumable == null) {
            return "";
        }

        switch (field) {
            case "animation" -> {
                return consumable.animation().name().toLowerCase(Locale.ROOT);
            }
            case "consume_seconds" -> {
                return String.valueOf(consumable.consumeSeconds());
            }
            case "has_consume_particles" -> {
                return String.valueOf(consumable.hasConsumeParticles());
            }
            case "sound" -> {
                return soundToString(consumable.sound());
            }
        }

        List<ConsumeEffect> effectsList = consumable.consumeEffects();
        if (field.equals("on_consume_effects.count")) {
            return String.valueOf(effectsList.size());
        }

        if (field.startsWith("on_consume_effects.")) {
            return resolveConsumeEffect(effectsList, field.substring("on_consume_effects.".length()));
        }

        return "";
    }

    private String resolveConsumeEffect(List<ConsumeEffect> list, String subField) {
        String[] parts = subField.split("\\.", 2);
        if (parts.length < 2) {
            return "";
        }

        String target = parts[1];

        if (parts[0].equals("all")) {
            if (!isValidConsumeEffectField(target) || list.isEmpty()) {
                return "";
            }
            return IntStream.range(0, list.size())
                    .mapToObj(i -> i + ": " + resolveSingleConsumeEffect(list.get(i), target))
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

        return resolveSingleConsumeEffect(list.get(index), target);
    }

    private boolean isValidConsumeEffectField(String target) {
        return switch (target) {
            case "type", "probability", "sound", "remove_effects", "diameter", "effects.count" -> true;
            default -> {
                if (!target.startsWith("effects.")) {
                    yield false;
                }
                String[] parts = target.substring("effects.".length()).split("\\.", 2);
                if (parts.length < 2 || !isValidPotionEffectField(parts[1])) {
                    yield false;
                }
                if (parts[0].equals("all")) {
                    yield true;
                }
                try {
                    yield Integer.parseInt(parts[0]) >= 0;
                } catch (NumberFormatException e) {
                    yield false;
                }
            }
        };
    }

    private String resolveSingleConsumeEffect(ConsumeEffect effect, String target) {
        if (effect instanceof ConsumeEffect.ApplyStatusEffects apply) {
            if (target.equals("probability")) return String.valueOf(apply.probability());
            if (target.equals("type")) return "apply_effects";

            List<PotionEffect> potionEffects = apply.effects();
            if (target.equals("effects.count")) return String.valueOf(potionEffects.size());
            if (target.startsWith("effects.")) {
                return resolvePotionEffect(potionEffects, target.substring("effects.".length()));
            }
        }

        if (effect instanceof ConsumeEffect.ClearAllStatusEffects) {
            if (target.equals("type")) return "clear_all_effects";
        }

        if (effect instanceof ConsumeEffect.PlaySound playSound) {
            if (target.equals("sound")) return soundToString(playSound.sound());
            if (target.equals("type")) return "play_sound";
        }

        if (effect instanceof ConsumeEffect.RemoveStatusEffects remove) {
            if (target.equals("remove_effects")) {
                RegistryKeySet<PotionEffectType> set = remove.removeEffects();
                if (set instanceof Tag<?> tag) {
                    return "#" + tag.tagKey().key().asString();
                }
                List<String> keys = set.values().stream()
                        .map(typedKey -> typedKey.key().asString())
                        .toList();
                return IntStream.range(0, keys.size())
                        .mapToObj(i -> i + ": " + keys.get(i))
                        .collect(Collectors.joining("\n"));
            }
            if (target.equals("type")) return "remove_effects";
        }

        if (effect instanceof ConsumeEffect.TeleportRandomly teleport) {
            if (target.equals("diameter")) return String.valueOf(teleport.diameter());
            if (target.equals("type")) return "teleport_randomly";
        }

        return "";
    }

    private String resolvePotionEffect(List<PotionEffect> effects, String subField) {
        String[] parts = subField.split("\\.", 2);
        if (parts.length < 2) {
            return "";
        }

        String target = parts[1];

        if (parts[0].equals("all")) {
            if (!isValidPotionEffectField(target) || effects.isEmpty()) {
                return "";
            }
            return IntStream.range(0, effects.size())
                    .mapToObj(i -> i + ": " + resolveSinglePotionEffect(effects.get(i), target))
                    .collect(Collectors.joining("\n"));
        }

        int index;
        try {
            index = Integer.parseInt(parts[0]);
        } catch (NumberFormatException e) {
            return "";
        }

        if (index < 0 || index >= effects.size()) {
            return "";
        }

        return resolveSinglePotionEffect(effects.get(index), target);
    }

    private boolean isValidPotionEffectField(String field) {
        return switch (field) {
            case "ambient", "amplifier", "duration", "id", "show_icon", "show_particles" -> true;
            default -> false;
        };
    }

    private String resolveSinglePotionEffect(PotionEffect pe, String field) {
        return switch (field) {
            case "ambient" -> String.valueOf(pe.isAmbient());
            case "amplifier" -> String.valueOf(pe.getAmplifier());
            case "duration" -> String.valueOf(pe.getDuration());
            case "id" -> pe.getType().key().asString();
            case "show_icon" -> String.valueOf(pe.hasIcon());
            case "show_particles" -> String.valueOf(pe.hasParticles());
            default -> "";
        };
    }

    private String soundToString(@Nullable Sound sound) {
        if (sound == null) return "";
        NamespacedKey key = Registry.SOUNDS.getKey(sound);
        return key != null ? key.asString() : "";
    }
}
