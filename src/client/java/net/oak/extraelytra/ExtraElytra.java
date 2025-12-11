package net.oak.extraelytra;

import net.minecraft.client.MinecraftClient;
import net.oak.extraelytra.event.EventManager;
import net.oak.extraelytra.module.ModuleManager;

public enum ExtraElytra {
    INSTANCE;
    public static final MinecraftClient MC = MinecraftClient.getInstance();

    private EventManager eventManager;
    private boolean enabled = true;

    public void initialize() {
        eventManager = new EventManager(this);
        KittyInitializer.LOGGER.info("Starting.. ExtraElyta.initilize();");

        ModuleManager.init();
    }

    public EventManager getEventManager() {return eventManager;}
    public boolean isEnabled() {return enabled;}
}
