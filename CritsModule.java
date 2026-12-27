package com.sprintik.client.module.impl.combat;

import com.sprintik.client.category.Category;
import com.sprintik.client.module.Module;
import com.sprintik.client.setting.ModeSetting;
import org.lwjgl.glfw.GLFW;

import java.util.List;

public class CritsModule extends Module {
    public CritsModule() {
        super("Crits", "UI stub for critical display mode.", Category.COMBAT, GLFW.GLFW_KEY_UNKNOWN);
        registerSetting(new ModeSetting("Mode", List.of("Visual", "Off"), "Visual"));
    }
}
