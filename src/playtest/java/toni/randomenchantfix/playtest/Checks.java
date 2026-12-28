package toni.randomenchantfix.playtest;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import ol1v3.comparator.api.CheckSet;
import toni.randomenchantfix.config.AllConfigs;
import toni.randomenchantfix.platform.Platform;

import java.util.List;

/**
 * This mod's playtest checks, run from a script with `java <name> [argument]` (dev/playtest/README.md). This source
 * set (src/playtest) is only part of dev runs: nothing here is in the release jar. It sees all of the mod's code.
 * Comparator calls {@link #register()} once the test world has loaded.
 */
public final class Checks implements CheckSet {
    @Override
    public void register() {
        // `java mod_loaded` is built into Comparator. Add one check for each feature you want checked in game:
        ol1v3.comparator.api.Checks.register("platform", () -> ol1v3.comparator.api.Checks.result(Platform.get() != null,
            "platform " + (Platform.get() == null ? "missing" : Platform.get().loader())));
        // java enchant_filter minecraft:sharpness: 400 swords enchanted the way loot does it have the enchantment on some,
        // on none once it is in the config, and still get others
        ol1v3.comparator.api.Checks.registerWithArgument("enchant_filter", arg -> {
            String id = arg.trim();
            var config = AllConfigs.common().FILTERED_ENCHANTMENTS;
            var before = config.get();
            try {
                config.set(List.of());
                int[] open = roll(id);
                config.set(List.of(id));
                int[] filtered = roll(id);
                return ol1v3.comparator.api.Checks.result(open[0] > 0 && filtered[0] == 0 && filtered[1] > 0,
                    id + " on " + open[0] + " swords without the filter, on " + filtered[0] + " with it (" + filtered[1] + " have others)");
            } finally {
                config.set(before);
            }
        });
    }

    /** Swords that got the enchantment, and swords that got another one. */
    private static int[] roll(String id) {
        //? if >=1.19 {
        var random = net.minecraft.util.RandomSource.create(42);
        //?} else {
        /*var random = new java.util.Random(42);
        *///?}
        int with = 0, others = 0;
        for (int i = 0; i < 400; i++) {
            ItemStack sword = EnchantmentHelper.enchantItem(random, new ItemStack(Items.DIAMOND_SWORD), 30, false);
            for (var enchantment : EnchantmentHelper.getEnchantments(sword).keySet()) {
                if (String.valueOf(BuiltInRegistries.ENCHANTMENT.getKey(enchantment)).equals(id)) with++;
                else others++;
            }
        }
        return new int[] {with, others};
    }
}
