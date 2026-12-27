package com.sprintik.client.module.impl.movement;

import com.sprintik.client.category.Category;
import com.sprintik.client.module.Module;
import org.lwjgl.glfw.GLFW;

public class JesusModule extends Module {
    public JesusModule() {
        super("Jesus", "UI stub for water overlay toggle.", Category.MOVEMENT, GLFW.GLFW_KEY_UNKNOWN);
    }
}
