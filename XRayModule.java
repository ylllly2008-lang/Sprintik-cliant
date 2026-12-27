package com.sprintik.client.module.impl.visual;

import com.sprintik.client.category.Category;
import com.sprintik.client.module.Module;
import org.lwjgl.glfw.GLFW;

public class XRayModule extends Module {
    public XRayModule() {
        super("XRay", "UI stub for ore filter state.", Category.VISUAL, GLFW.GLFW_KEY_UNKNOWN);
    }
}
