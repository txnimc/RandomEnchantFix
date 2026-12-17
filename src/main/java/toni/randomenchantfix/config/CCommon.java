package toni.randomenchantfix.config;

import toni.lib.config.ConfigBase;

import java.util.List;

public class CCommon extends ConfigBase {

    public final ConfigStringList FILTERED_ENCHANTMENTS = list(
        List.of("nova_structures:shulker_boss", "nova_structures:shulker_miniboss", "nova_structures:boss_behaviour"),
        "FilteredEnchantments",
        "Add enchantment IDs to this list to prevent them from being randomly enchanted.");

    @Override
    public String getName() {
        return "common";
    }
}
