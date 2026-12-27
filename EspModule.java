package com.sprintik.client.module.impl.visual;

import com.sprintik.client.category.Category;
import com.sprintik.client.module.Module;
import com.sprintik.client.setting.ColorSetting;
import org.lwjgl.glfw.GLFW;

public class EspModule extends Module {
    public EspModule() {
        super("ESP", "UI stub for entity highlight color.", Category.VISUAL, GLFW.GLFW_KEY_UNKNOWN);
        registerSetting(new ColorSetting("Color", 0xFF00E5C0));
    }
}
