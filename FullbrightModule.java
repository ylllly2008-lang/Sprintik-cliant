package com.sprintik.client.module.impl.visual;

import com.sprintik.client.category.Category;
import com.sprintik.client.module.Module;
import org.lwjgl.glfw.GLFW;

public class FullbrightModule extends Module {
    public FullbrightModule() {
        super("Fullbright", "Gamma UI stub for HUD/profile state.", Category.VISUAL, GLFW.GLFW_KEY_UNKNOWN);
    }
}
