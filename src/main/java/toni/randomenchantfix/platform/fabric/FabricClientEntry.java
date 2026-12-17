package toni.randomenchantfix.platform.fabric;

//? fabric {
import toni.randomenchantfix.RandomEnchantFixClient;
import net.fabricmc.api.ClientModInitializer;

public final class FabricClientEntry implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        RandomEnchantFixClient.init();
    }
}
//?}
