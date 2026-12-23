package de.example.sessionleak;

import net.fabricmc.api.ClientModInitializer;

public class SessionLeakClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        SessionCache.run();
    }
}
