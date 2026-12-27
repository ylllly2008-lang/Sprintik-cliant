package com.sprintik.client.module.impl.combat;

import com.sprintik.client.category.Category;
import com.sprintik.client.module.Module;
import com.sprintik.client.setting.BooleanSetting;
import com.sprintik.client.setting.NumberSetting;
import org.lwjgl.glfw.GLFW;

public class KillAuraModule extends Module {
    public KillAuraModule() {
        super("KillAura", "UI stub for combat targeting settings.", Category.COMBAT, GLFW.GLFW_KEY_UNKNOWN);
        registerSetting(new NumberSetting("Range", 3.0, 1.0, 6.0, 0.1));
        registerSetting(new BooleanSetting("ShowIndicator", true));
    }
}
