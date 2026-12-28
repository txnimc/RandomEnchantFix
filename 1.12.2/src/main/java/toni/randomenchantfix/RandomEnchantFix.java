package toni.randomenchantfix;

import java.util.Arrays;
import net.minecraftforge.common.config.Configuration;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;

/** Keeps the enchantments named in the config out of randomly picked enchantments. Works on the server side alone. */
@Mod(modid = RandomEnchantFix.MOD_ID, useMetadata = true, acceptableRemoteVersions = "*")
public final class RandomEnchantFix {
    public static final String MOD_ID = "randomenchantfix";

    @Mod.EventHandler
    public void preInit(FMLPreInitializationEvent event) {
        Configuration config = new Configuration(event.getSuggestedConfigurationFile());
        String[] ids = config.getStringList("FilteredEnchantments", "common",
            new String[] {"nova_structures:shulker_boss", "nova_structures:shulker_miniboss", "nova_structures:boss_behaviour"},
            "Add enchantment IDs to this list to prevent them from being randomly enchanted.");
        if (config.hasChanged()) config.save();
        EnchantFilter.configure(Arrays.asList(ids));
    }
}
