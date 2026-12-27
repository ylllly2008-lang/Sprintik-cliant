package com.sprintik.client.module;

import com.sprintik.client.category.Category;
import com.sprintik.client.module.impl.combat.*;
import com.sprintik.client.module.impl.misc.*;
import com.sprintik.client.module.impl.movement.*;
import com.sprintik.client.module.impl.player.*;
import com.sprintik.client.module.impl.visual.*;
import net.minecraft.client.MinecraftClient;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

public class ModuleManager {
    private final List<Module> modules = new ArrayList<>();

    public ModuleManager() {
        registerDefaults();
    }

    private void registerDefaults() {
        // Combat
        modules.add(new KillAuraModule());
        modules.add(new ReachModule());
        modules.add(new VelocityModule());
        modules.add(new CritsModule());
        modules.add(new AutoClickerModule());

        // Movement
        modules.add(new SprintModule());
        modules.add(new FlyModule());
        modules.add(new SpeedModule());
        modules.add(new NoFallModule());
        modules.add(new JesusModule());

        // Visual
        modules.add(new EspModule());
        modules.add(new TracersModule());
        modules.add(new FullbrightModule());
        modules.add(new NametagsModule());
        modules.add(new XRayModule());

        // Player
        modules.add(new AutoToolModule());
        modules.add(new AutoEatModule());
        modules.add(new FastPlaceModule());
        modules.add(new ChestStealerModule());

        // Misc
        modules.add(new ClickGuiModule());
        modules.add(new HudModule());
        modules.add(new DiscordRpcModule());
        modules.add(new FakePlayerModule());
        modules.add(new TimerModule());
    }

    public void onTick(MinecraftClient client) {
        for (Module module : modules) {
            if (module.isEnabled()) {
                module.onTick(client);
            }
        }
    }

    public List<Module> getModules() {
        return Collections.unmodifiableList(modules);
    }

    public List<Module> getByCategory(Category category) {
        return modules.stream()
                .filter(m -> m.getCategory() == category)
                .collect(Collectors.toList());
    }

    public Module getByName(String name) {
        return modules.stream()
                .filter(m -> m.getName().equalsIgnoreCase(name))
                .findFirst()
                .orElse(null);
    }
}
