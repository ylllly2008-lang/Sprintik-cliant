package com.sprintik.client.module.impl.combat;

import com.sprintik.client.category.Category;
import com.sprintik.client.module.Module;
import com.sprintik.client.setting.NumberSetting;
import org.lwjgl.glfw.GLFW;

public class AutoClickerModule extends Module {
    public AutoClickerModule() {
        super("AutoClicker", "UI stub for CPS counter.", Category.COMBAT, GLFW.GLFW_KEY_UNKNOWN);
        registerSetting(new NumberSetting("CPS", 10.0, 1.0, 20.0, 1.0));
    }
}
