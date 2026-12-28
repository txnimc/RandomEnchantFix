package toni.randomenchantfix;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import net.minecraft.enchantment.EnchantmentData;
import net.minecraft.util.ResourceLocation;

/** Removes the enchantments named in the config from randomly picked enchantment lists. */
public final class EnchantFilter {
    private static Set<String> configured = Collections.emptySet();

    private EnchantFilter() {
    }

    /** Which ones to remove, as ids like {@code minecraft:mending}. */
    public static void configure(Collection<String> ids) {
        configured = new HashSet<>(ids);
    }

    /**
     * Called on every list {@code EnchantmentHelper.buildEnchantmentList} returns (core/EnchantmentHelperTransformer).
     * The list without filtered enchantments: the same list when nothing is filtered, otherwise a new one.
     */
    public static List<EnchantmentData> filter(List<EnchantmentData> list) {
        if (list == null || list.isEmpty() || configured.isEmpty()) return list;

        List<EnchantmentData> kept = new ArrayList<>(list.size());
        for (EnchantmentData data : list) {
            ResourceLocation id = data.enchantment.getRegistryName();
            if (id == null || !configured.contains(id.toString())) kept.add(data);
        }
        return kept.size() == list.size() ? list : kept;
    }
}
