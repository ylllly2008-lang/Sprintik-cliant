package com.sprintik.client.module.impl.combat;

import com.sprintik.client.category.Category;
import com.sprintik.client.module.Module;
import com.sprintik.client.setting.NumberSetting;
import org.lwjgl.glfw.GLFW;

public class ReachModule extends Module {
    public ReachModule() {
        super("Reach", "UI stub for reach parameter.", Category.COMBAT, GLFW.GLFW_KEY_UNKNOWN);
        registerSetting(new NumberSetting("Distance", 3.0, 2.5, 6.0, 0.1));
    }
}
