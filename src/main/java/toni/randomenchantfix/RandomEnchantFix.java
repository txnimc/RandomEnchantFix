package toni.randomenchantfix;

import toni.randomenchantfix.config.AllConfigs;
import toni.randomenchantfix.platform.Platform;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Common entry point. Every loader's entry class (platform/<loader>) calls {@link #init} first, on the client and on
 * a dedicated server. Keep loader-specific code out of here: ask {@link Platform#get()} for what differs.
 */
public final class RandomEnchantFix {
    public static final String MOD_ID = "randomenchantfix";
    public static final String NAME = "Random Enchant Fix";
    public static final Logger LOG = LoggerFactory.getLogger(NAME);

    private RandomEnchantFix() {
    }

    public static void init(Platform platform) {
        Platform.set(platform);
        AllConfigs.register();
        LOG.info("{} loaded on {}", NAME, platform.loader());
    }
}
