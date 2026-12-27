package com.sprintik.client.module.impl.movement;

import com.sprintik.client.category.Category;
import com.sprintik.client.module.Module;
import org.lwjgl.glfw.GLFW;

public class NoFallModule extends Module {
    public NoFallModule() {
        super("NoFall", "UI stub for fall state indicator.", Category.MOVEMENT, GLFW.GLFW_KEY_UNKNOWN);
    }
}
