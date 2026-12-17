package toni.randomenchantfix;


/** Client-only setup, called by each loader's client entry after {@link RandomEnchantFix#init}. Never runs on a dedicated server. */
public final class RandomEnchantFixClient {
    private RandomEnchantFixClient() {
    }

    public static void init() {
        RandomEnchantFix.LOG.info("{} client ready", RandomEnchantFix.NAME);
    }
}
