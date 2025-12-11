package net.oak.extraelytra;

import net.minecraft.client.MinecraftClient;
import net.oak.extraelytra.event.EventManager;

public abstract class Feature {
    protected static final ExtraElytra Client = ExtraElytra.INSTANCE;
    protected static final EventManager Events = Client.getEventManager();
    protected static final MinecraftClient mc = ExtraElytra.MC;

}

