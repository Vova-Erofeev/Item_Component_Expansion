package ru.erofeev.itemcomponent.component;

import io.papermc.paper.datacomponent.DataComponentTypes;
import io.papermc.paper.datacomponent.item.SwingAnimation;
import org.bukkit.inventory.ItemStack;
import org.jetbrains.annotations.NotNull;

import java.util.Locale;

public class AttackAnimationComponent implements ComponentHandler {

    @Override
    public @NotNull String getName() {
        return "attack_animation";
    }

    @Override
    public @NotNull String resolve(@NotNull ItemStack item, @NotNull String field) {
        SwingAnimation anim = item.getData(DataComponentTypes.ATTACK_ANIMATION);
        if (anim == null) return "";

        return switch (field) {
            case "duration" -> String.valueOf(anim.duration());
            case "type" -> anim.type().name().toLowerCase(Locale.ROOT);
            default -> "";
        };
    }
}
