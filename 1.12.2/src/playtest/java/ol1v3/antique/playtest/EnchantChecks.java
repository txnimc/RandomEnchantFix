package ol1v3.antique.playtest;

import java.util.Arrays;
import java.util.Collections;
import java.util.Map;
import java.util.Random;
import java.util.TreeMap;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.enchantment.EnchantmentData;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;
import net.minecraft.world.WorldServer;
import net.minecraft.world.storage.loot.LootContext;
import net.minecraft.world.storage.loot.LootTableList;
import toni.randomenchantfix.EnchantFilter;

/** The game's own random enchanting, many times over: on the client's own server and on a dedicated one. */
final class EnchantChecks {
    static void add(Playtest t) {
        t.modLoaded("randomenchantfix");
        t.onServer("config default", () -> {
            String text = new String(java.nio.file.Files.readAllBytes(java.nio.file.Paths.get("config/randomenchantfix.cfg")), "UTF-8");
            Playtest.check(text.contains("FilteredEnchantments") && text.contains("nova_structures:shulker_boss"), text);
            return null;
        });
        t.onServer("unfiltered", () -> {
            EnchantFilter.configure(Collections.<String>emptyList());
            Map<String, Integer> found = enchant();
            Playtest.check(found.containsKey("minecraft:efficiency") && found.containsKey("minecraft:mending"), "expected both: " + found);
            return found.toString();
        });
        t.onServer("Efficiency and Mending filtered", () -> {
            EnchantFilter.configure(Arrays.asList("minecraft:efficiency", "minecraft:mending"));
            Map<String, Integer> found = enchant();
            Playtest.check(!found.containsKey("minecraft:efficiency") && !found.containsKey("minecraft:mending") && found.containsKey("minecraft:unbreaking"), "found " + found);
            return found.toString();
        });
        t.onServer("end city loot", () -> {
            WorldServer world = Playtest.server().getWorld(0);
            Map<String, Integer> found = new TreeMap<>();
            for (int i = 0; i < 300; i++)
                for (ItemStack stack : world.getLootTableManager().getLootTableFromLocation(LootTableList.CHESTS_END_CITY_TREASURE)
                    .generateLootForPools(new Random(i), new LootContext.Builder(world).build()))
                    for (Enchantment e : EnchantmentHelper.getEnchantments(stack).keySet()) found.merge(e.getRegistryName().toString(), 1, Integer::sum);
            Playtest.check(!found.isEmpty() && !found.containsKey("minecraft:efficiency") && !found.containsKey("minecraft:mending"), "found " + found);
            return found.toString();
        });
        t.onServer("everything filtered", () -> {
            java.util.List<String> all = new java.util.ArrayList<>();
            for (Enchantment e : Enchantment.REGISTRY) all.add(e.getRegistryName().toString());
            EnchantFilter.configure(all);
            Playtest.check(enchant().isEmpty(), "something was picked");
            ItemStack plain = EnchantmentHelper.addRandomEnchantment(new Random(1), new ItemStack(Items.DIAMOND_PICKAXE), 30, true);
            Playtest.check(!plain.isItemEnchanted(), "enchanted all the same");
            return null;
        });
    }

    private static Map<String, Integer> enchant() {
        Map<String, Integer> found = new TreeMap<>();
        for (int seed = 0; seed < 2000; seed++)
            for (EnchantmentData data : EnchantmentHelper.buildEnchantmentList(new Random(seed), new ItemStack(Items.DIAMOND_PICKAXE), 30, true))
                found.merge(data.enchantment.getRegistryName().toString(), 1, Integer::sum);
        return found;
    }
}
