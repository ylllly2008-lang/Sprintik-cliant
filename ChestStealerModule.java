package com.sprintik.client.module.impl.player;

import com.sprintik.client.category.Category;
import com.sprintik.client.module.Module;
import com.sprintik.client.setting.NumberSetting;
import org.lwjgl.glfw.GLFW;

public class ChestStealerModule extends Module {
    public ChestStealerModule() {
        super("ChestStealer", "UI stub for transfer delay.", Category.PLAYER, GLFW.GLFW_KEY_UNKNOWN);
        registerSetting(new NumberSetting("DelayMs", 120.0, 0.0, 500.0, 10.0));
    }
}
