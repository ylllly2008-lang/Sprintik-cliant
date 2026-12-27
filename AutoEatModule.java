package com.sprintik.client.module.impl.player;

import com.sprintik.client.category.Category;
import com.sprintik.client.module.Module;
import com.sprintik.client.setting.NumberSetting;
import org.lwjgl.glfw.GLFW;

public class AutoEatModule extends Module {
    public AutoEatModule() {
        super("AutoEat", "UI stub for hunger threshold.", Category.PLAYER, GLFW.GLFW_KEY_UNKNOWN);
        registerSetting(new NumberSetting("Hunger", 14.0, 4.0, 20.0, 1.0));
    }
}
