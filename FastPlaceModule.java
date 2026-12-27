package com.sprintik.client.module.impl.player;

import com.sprintik.client.category.Category;
import com.sprintik.client.module.Module;
import org.lwjgl.glfw.GLFW;

public class FastPlaceModule extends Module {
    public FastPlaceModule() {
        super("FastPlace", "UI stub for placement delay.", Category.PLAYER, GLFW.GLFW_KEY_UNKNOWN);
    }
}
