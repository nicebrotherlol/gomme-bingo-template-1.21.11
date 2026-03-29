package de.nicebrother.gommemod;

import de.nicebrother.gommemod.event.KeyInputHandler;
import net.fabricmc.api.ClientModInitializer;

public class GommeBingoClient implements ClientModInitializer {
	@Override
	public void onInitializeClient() {
		KeyInputHandler.register();
	}
}
