package toni.randomenchantfix.config;

import toni.lib.config.ConfigBase;
import toni.lib.config.ConfigType;
import toni.randomenchantfix.RandomEnchantFix;

/** config/randomenchantfix-common.toml, read and written by TxniLib's ConfigBase. */
public final class AllConfigs {
    private static CCommon common;

    private AllConfigs() {
    }

    public static CCommon common() {
        return common;
    }

    public static void register() {
        if (common == null) common = ConfigBase.register(RandomEnchantFix.MOD_ID, ConfigType.COMMON, CCommon::new);
    }
}
