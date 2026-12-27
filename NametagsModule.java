package com.sprintik.client.module.impl.visual;

import com.sprintik.client.category.Category;
import com.sprintik.client.module.Module;
import com.sprintik.client.setting.NumberSetting;
import org.lwjgl.glfw.GLFW;

public class NametagsModule extends Module {
    public NametagsModule() {
        super("Nametags", "UI stub for nametag scale.", Category.VISUAL, GLFW.GLFW_KEY_UNKNOWN);
        registerSetting(new NumberSetting("Scale", 1.0, 0.5, 2.5, 0.1));
    }
}
