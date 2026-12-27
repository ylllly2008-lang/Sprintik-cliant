package com.sprintik.client.module.impl.misc;

import com.sprintik.client.SprintikClient;
import com.sprintik.client.category.Category;
import com.sprintik.client.module.Module;
import com.sprintik.client.setting.ColorSetting;
import com.sprintik.client.setting.NumberSetting;
import org.lwjgl.glfw.GLFW;

public class HudModule extends Module {
    public HudModule() {
        super("HUD", "Toggles HUD overlay and styling.", Category.MISC, GLFW.GLFW_KEY_UNKNOWN);
        setEnabled(true);
        registerSetting(new ColorSetting("Accent", SprintikClient.ACCENT_COLOR));
        registerSetting(new NumberSetting("Opacity", 0.75, 0.1, 1.0, 0.05));
    }
}
