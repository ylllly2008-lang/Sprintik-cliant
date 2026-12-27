package com.sprintik.client.ui;

import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.DrawContext;
import org.lwjgl.glfw.GLFW;

public class SearchBar {
    private final int x;
    private final int y;
    private final int width;
    private final int height;
    private String query = "";
    private boolean focused = false;

    public SearchBar(int x, int y, int width, int height) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
    }

    public void render(DrawContext context, TextRenderer textRenderer, int accentColor) {
        int border = focused ? accentColor : 0xFF2B3540;
        context.fill(x - 1, y - 1, x + width + 1, y + height + 1, border);
        context.fill(x, y, x + width, y + height, 0xFF141A20);

        String display = query.isEmpty() && !focused ? "Search modules..." : query + (focused ? "_" : "");
        int color = query.isEmpty() && !focused ? 0xFF6B7785 : 0xFFE6EDF3;
        context.drawTextWithShadow(textRenderer, display, x + 6, y + (height - 8) / 2, color);
    }

    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        boolean inside = mouseX >= x && mouseX <= x + width && mouseY >= y && mouseY <= y + height;
        focused = inside && button == 0;
        return inside;
    }

    public boolean charTyped(char chr) {
        if (!focused || Character.isISOControl(chr)) {
            return false;
        }
        query += chr;
        return true;
    }

    public boolean keyPressed(int keyCode) {
        if (!focused) {
            return false;
        }
        if (keyCode == GLFW.GLFW_KEY_BACKSPACE && !query.isEmpty()) {
            query = query.substring(0, query.length() - 1);
            return true;
        }
        if (keyCode == GLFW.GLFW_KEY_ESCAPE) {
            focused = false;
            return true;
        }
        return false;
    }

    public String getQuery() {
        return query.trim().toLowerCase();
    }
}
