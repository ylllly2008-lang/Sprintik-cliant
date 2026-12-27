package com.sprintik.client.module.impl.misc;

import com.sprintik.client.category.Category;
import com.sprintik.client.module.Module;
import org.lwjgl.glfw.GLFW;

public class FakePlayerModule extends Module {
    public FakePlayerModule() {
        super("FakePlayer", "UI stub for local preview entity.", Category.MISC, GLFW.GLFW_KEY_UNKNOWN);
    }
}
