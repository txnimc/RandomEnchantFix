package toni.randomenchantfix;

import net.minecraft.world.item.enchantment.EnchantmentInstance;
import toni.randomenchantfix.config.AllConfigs;

import java.util.ArrayList;
import java.util.List;
//? if <1.21 {
/*import net.minecraft.core.registries.BuiltInRegistries;
*///?}

/** Removes the enchantments named in the config from randomly picked enchantment lists. */
public final class EnchantFilter {
    /** Always removed, whatever the config says: these break the game when put on loot. */
    private static final List<String> ALWAYS_FILTERED = List.of("nova_structures:shulker_boss", "nova_structures:shulker_miniboss", "nova_structures:boss_behaviour");

    private EnchantFilter() {
    }

    /** The list without filtered enchantments: the same list when nothing is filtered, otherwise a new one. */
    public static List<EnchantmentInstance> filter(List<EnchantmentInstance> list) {
        if (list == null || list.isEmpty()) return list;
        List<? extends String> configured = AllConfigs.common() == null ? List.of() : AllConfigs.common().FILTERED_ENCHANTMENTS.get();
        List<EnchantmentInstance> kept = null;
        for (int i = 0; i < list.size(); i++) {
            String id = id(list.get(i));
            boolean drop = id != null && (ALWAYS_FILTERED.contains(id) || configured.contains(id));
            if (drop && kept == null) kept = new ArrayList<>(list.subList(0, i));
            else if (!drop && kept != null) kept.add(list.get(i));
        }
        return kept == null ? list : kept;
    }

    private static String id(EnchantmentInstance instance) {
        //? if >=26.1 {
        return instance.enchantment().getRegisteredName();
        //?} else if >=1.21 {
        /*return instance.enchantment.getRegisteredName();
        *///?} else {
        /*var key = BuiltInRegistries.ENCHANTMENT.getKey(instance.enchantment);
        return key == null ? null : key.toString();
        *///?}
    }
}
