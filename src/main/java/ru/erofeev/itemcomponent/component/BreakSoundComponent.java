package ru.erofeev.itemcomponent.component;

import io.papermc.paper.datacomponent.DataComponentTypes;
import org.bukkit.Sound;
import org.bukkit.inventory.ItemStack;
import org.jetbrains.annotations.NotNull;

public class BreakSoundComponent implements ComponentHandler {

    @Override
    public @NotNull String getName() {
        return "break_sound";
    }

    @Override
    public @NotNull String resolve(@NotNull ItemStack item, @NotNull String field) {
        if (!field.isEmpty()) {
            return "";
        }
        Sound sound = item.getData(DataComponentTypes.BREAK_SOUND);
        return sound != null ? sound.location().asString() : "";
    }
}
