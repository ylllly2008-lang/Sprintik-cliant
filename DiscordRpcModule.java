package com.sprintik.client.module.impl.misc;

import com.sprintik.client.category.Category;
import com.sprintik.client.module.Module;
import org.lwjgl.glfw.GLFW;

public class DiscordRpcModule extends Module {
    public DiscordRpcModule() {
        super("DiscordRPC", "UI stub for rich presence.", Category.MISC, GLFW.GLFW_KEY_UNKNOWN);
    }
}
