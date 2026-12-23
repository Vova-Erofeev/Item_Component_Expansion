package ru.erofeev.itemcomponent.component;

import io.papermc.paper.datacomponent.DataComponentTypes;
import io.papermc.paper.datacomponent.item.Weapon;
import org.bukkit.inventory.ItemStack;
import org.jetbrains.annotations.NotNull;

public class WeaponComponent implements ComponentHandler {

    @Override
    public @NotNull String getName() {
        return "weapon";
    }

    @Override
    public @NotNull String resolve(@NotNull ItemStack item, @NotNull String field) {
        Weapon weapon = item.getData(DataComponentTypes.WEAPON);
        if (weapon == null) return "";

        return switch (field) {
            case "disable_blocking_for_seconds" -> String.valueOf(weapon.disableBlockingForSeconds());
            case "item_damage_per_attack" -> String.valueOf(weapon.itemDamagePerAttack());
            default -> "";
        };
    }
}
