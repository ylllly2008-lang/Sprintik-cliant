package com.sprintik.client.module.impl.movement;

import com.sprintik.client.category.Category;
import com.sprintik.client.module.Module;
import net.minecraft.client.MinecraftClient;
import org.lwjgl.glfw.GLFW;

public class SprintModule extends Module {
    public SprintModule() {
        super("Sprint", "Keeps sprinting while moving forward.", Category.MOVEMENT, GLFW.GLFW_KEY_UNKNOWN);
    }

    @Override
    public void onTick(MinecraftClient client) {
        if (client.player == null) {
            return;
        }
        if (client.options.forwardKey.isPressed() && !client.player.horizontalCollision) {
            client.player.setSprinting(true);
        }
    }
}
