package com.sprintik.client.module.impl.movement;

import com.sprintik.client.category.Category;
import com.sprintik.client.module.Module;
import com.sprintik.client.setting.ModeSetting;
import org.lwjgl.glfw.GLFW;

import java.util.List;

public class SpeedModule extends Module {
    public SpeedModule() {
        super("Speed", "UI stub for movement preset.", Category.MOVEMENT, GLFW.GLFW_KEY_UNKNOWN);
        registerSetting(new ModeSetting("Preset", List.of("Normal", "Compact"), "Normal"));
    }
}
