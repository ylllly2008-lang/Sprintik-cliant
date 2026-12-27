package com.sprintik.client.setting;

import org.lwjgl.glfw.GLFW;

public class KeybindSetting extends Setting<Integer> {
    public KeybindSetting(String name, int glfwKeyCode) {
        super(name, glfwKeyCode);
    }

    public boolean isUnbound() {
        return value == null || value == GLFW.GLFW_KEY_UNKNOWN;
    }
}
