package net.oak.extraelytra.module;

import net.oak.extraelytra.ExtraElytra;
import net.oak.extraelytra.KittyInitializer;
import net.oak.extraelytra.modules.*;

import java.util.ArrayList;
import java.util.List;

public class ModuleManager {
    private static final List<Module> modules = new ArrayList<>();

    public static void init() {
        // Register modules here
        modules.add(new BetterElytra());
        modules.add(new AutoMace());

        // Start modules automatically lol
        for (Module module : modules) {
            KittyInitializer.LOGGER.info("Starting.. Enabling.. " + module.getName());
            module.setEnabled(true);
        }
    }

    public static List<Module> getModules() {
        return modules;
    }

    public static Module getModuleByName(String name) {
        for (Module m : modules) {
            if (m.getName().equalsIgnoreCase(name)) return m;
        }
        return null;
    }
}
