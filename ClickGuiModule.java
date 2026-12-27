package com.sprintik.client.module.impl.misc;

import com.sprintik.client.SprintikClient;
import com.sprintik.client.category.Category;
import com.sprintik.client.module.Module;
import org.lwjgl.glfw.GLFW;

public class ClickGuiModule extends Module {
    public ClickGuiModule() {
        super("ClickGUI", "Opens Sprintik ClickGUI.", Category.MISC, GLFW.GLFW_KEY_RIGHT_SHIFT);
    }

    @Override
    protected void onEnable() {
        SprintikClient.getInstance().openClickGui();
        setEnabled(false);
    }
}
