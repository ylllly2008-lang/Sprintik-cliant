package com.sprintik.client.module.impl.movement;

import com.sprintik.client.category.Category;
import com.sprintik.client.module.Module;
import com.sprintik.client.setting.NumberSetting;
import org.lwjgl.glfw.GLFW;

public class FlyModule extends Module {
    public FlyModule() {
        super("Fly", "UI stub for flight speed.", Category.MOVEMENT, GLFW.GLFW_KEY_UNKNOWN);
        registerSetting(new NumberSetting("Speed", 1.0, 0.2, 5.0, 0.1));
    }
}
