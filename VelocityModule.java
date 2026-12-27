package com.sprintik.client.module.impl.combat;

import com.sprintik.client.category.Category;
import com.sprintik.client.module.Module;
import com.sprintik.client.setting.NumberSetting;
import org.lwjgl.glfw.GLFW;

public class VelocityModule extends Module {
    public VelocityModule() {
        super("Velocity", "UI stub for knockback scale.", Category.COMBAT, GLFW.GLFW_KEY_UNKNOWN);
        registerSetting(new NumberSetting("Horizontal", 100.0, 0.0, 100.0, 5.0));
    }
}
