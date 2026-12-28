package toni.randomenchantfix.core;

import java.util.Map;
import net.minecraftforge.fml.relauncher.IFMLLoadingPlugin;

/**
 * Forge has no event for the enchantments the game picks, so one method of it is changed while its class loads.
 * Sorted after Forge's own renaming, so names are the same in every environment.
 */
@IFMLLoadingPlugin.Name("Random Enchant Fix")
@IFMLLoadingPlugin.MCVersion("1.12.2")
@IFMLLoadingPlugin.SortingIndex(1001)
@IFMLLoadingPlugin.TransformerExclusions("toni.randomenchantfix.core.")
public final class RandomEnchantFixPlugin implements IFMLLoadingPlugin {
    @Override
    public String[] getASMTransformerClass() {
        return new String[] {"toni.randomenchantfix.core.EnchantmentHelperTransformer"};
    }

    @Override
    public String getModContainerClass() {
        return null;
    }

    @Override
    public String getSetupClass() {
        return null;
    }

    @Override
    public void injectData(Map<String, Object> data) {
    }

    @Override
    public String getAccessTransformerClass() {
        return null;
    }
}
