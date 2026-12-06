package com.helloma.client;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ModuleManager {
    private final List<Module> modules = new ArrayList<>();

    public ModuleManager() {
        modules.add(new Module("Sprint", "Auto sprint"));
        modules.add(new Module("Fullbright", "Better visibility"));
        modules.add(new Module("HUD", "Client information"));
        modules.add(new Module("FPS", "Show FPS"));
    }

    public List<Module> getModules() {
        return Collections.unmodifiableList(modules);
    }

    public Module getModule(String name) {
        for (Module module : modules) {
            if (module.getName().equalsIgnoreCase(name)) {
                return module;
            }
        }
        return null;
    }
}
