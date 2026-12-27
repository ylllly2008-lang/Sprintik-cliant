package com.sprintik.client.module.impl.visual;

import com.sprintik.client.category.Category;
import com.sprintik.client.module.Module;
import com.sprintik.client.setting.ColorSetting;
import org.lwjgl.glfw.GLFW;

public class TracersModule extends Module {
    public TracersModule() {
        super("Tracers", "UI stub for tracer line color.", Category.VISUAL, GLFW.GLFW_KEY_UNKNOWN);
        registerSetting(new ColorSetting("LineColor", 0xFF00E5C0));
    }
}
