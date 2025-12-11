package net.oak.extraelytra.module;

import net.oak.extraelytra.Feature;
public abstract class Module extends Feature {
    private final String name;
    private boolean enabled;

    public Module(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public boolean isEnabled() {
        return enabled;
    }

    public void toggle() {
        setEnabled(!enabled);
    }

    public void setEnabled(boolean enabled) {
        if (this.enabled == enabled) return;
        this.enabled = enabled;
        if (enabled) onEnable(); else onDisable();
    }


    public void onEnable() {
//        EventManager.fire(this);
    }

    public void onDisable() {
//        EventManager.fire(this);
    }

}
