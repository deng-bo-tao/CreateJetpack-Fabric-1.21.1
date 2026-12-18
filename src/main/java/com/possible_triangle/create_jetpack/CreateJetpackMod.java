package com.possible_triangle.create_jetpack;

import com.possible_triangle.create_jetpack.client.ControlsDisplay;
import com.possible_triangle.create_jetpack.config.Configs;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;

public class CreateJetpackMod implements ModInitializer, ClientModInitializer {

    @Override
    public void onInitialize() {
        CJConstants.LOGGER.info("Create Jetpack common initialization starting");
        CJContent.register();
        Configs.register();
        ServerTickEvents.START_SERVER_TICK.register(server -> CJFlightIntegration.INSTANCE.ensureRegistered());
        CJConstants.LOGGER.info("Create Jetpack common initialization complete");
    }

    @Override
    public void onInitializeClient() {
        CJConstants.LOGGER.info("Create Jetpack client initialization starting");
        ControlsDisplay.INSTANCE.register();
        Configs.Network.INSTANCE.registerReceiver();
        ClientTickEvents.START_CLIENT_TICK.register(client -> CJFlightIntegration.INSTANCE.ensureRegistered());
        CJConstants.LOGGER.info("Create Jetpack client initialization complete");
    }
}
