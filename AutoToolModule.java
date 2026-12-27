package com.sprintik.client.module.impl.player;

import com.sprintik.client.category.Category;
import com.sprintik.client.module.Module;
import org.lwjgl.glfw.GLFW;

public class AutoToolModule extends Module {
    public AutoToolModule() {
        super("AutoTool", "UI stub for tool helper.", Category.PLAYER, GLFW.GLFW_KEY_UNKNOWN);
    }
}
