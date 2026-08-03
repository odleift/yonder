package be.odleift.yonder;

import net.fabricmc.fabric.api.event.lifecycle.v1.ServerLifecycleEvents;
import net.minecraft.server.MinecraftServer;

public class YonderServer {

    public static void init() {

        ServerLifecycleEvents.SERVER_STARTED.register(server -> {
        });

    }
}