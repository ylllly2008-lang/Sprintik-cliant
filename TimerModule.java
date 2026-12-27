package com.sprintik.client.module.impl.misc;

import com.sprintik.client.category.Category;
import com.sprintik.client.module.Module;
import com.sprintik.client.setting.NumberSetting;
import org.lwjgl.glfw.GLFW;

public class TimerModule extends Module {
    public TimerModule() {
        super("Timer", "UI stub for tick multiplier display.", Category.MISC, GLFW.GLFW_KEY_UNKNOWN);
        registerSetting(new NumberSetting("Multiplier", 1.0, 0.5, 2.0, 0.1));
    }
}
