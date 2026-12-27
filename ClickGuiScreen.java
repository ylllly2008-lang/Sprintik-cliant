package com.sprintik.client.ui;

import com.sprintik.client.SprintikClient;
import com.sprintik.client.category.Category;
import com.sprintik.client.module.Module;
import com.sprintik.client.setting.*;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.Text;
import org.lwjgl.glfw.GLFW;

import java.util.*;

public class ClickGuiScreen extends Screen {
    private static final int ACCENT = SprintikClient.ACCENT_COLOR;
    private static final int BG_PANEL = 0xEE10151B;
    private static final int BG_CARD = 0xFF182028;
    private static final int BORDER = 0xFF283440;

    private int panelX = 60;
    private int panelY = 40;
    private final int panelWidth = 540;
    private final int panelHeight = 320;

    private boolean draggingPanel = false;
    private int dragOffsetX;
    private int dragOffsetY;

    private Category selectedCategory = Category.COMBAT;
    private final Set<Module> expandedModules = new HashSet<>();
    private Module listeningKeybindModule = null;

    private SearchBar searchBar;
    private NumberSetting activeSlider = null;
    private int activeSliderX;
    private int activeSliderWidth;

    public ClickGuiScreen() {
        super(Text.literal("Sprintik ClickGUI"));
    }

    @Override
    protected void init() {
        syncPanelPosition();
        this.searchBar = new SearchBar(panelX + 132, panelY + 34, panelWidth - 144, 18);
    }

    private void syncPanelPosition() {
        int[] saved = SprintikClient.getInstance().getConfigManager().panelPositions.get("main");
        if (saved != null) {
            panelX = saved[0];
            panelY = saved[1];
        }
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        context.fill(0, 0, width, height, 0x77000000);

        // Main window
        context.fill(panelX - 1, panelY - 1, panelX + panelWidth + 1, panelY + panelHeight + 1, BORDER);
        context.fill(panelX, panelY, panelX + panelWidth, panelY + panelHeight, BG_PANEL);

        // Header
        context.fill(panelX, panelY, panelX + panelWidth, panelY + 26, 0xFF0B0E12);
        context.fill(panelX, panelY + 25, panelX + panelWidth, panelY + 26, ACCENT);
        context.drawTextWithShadow(textRenderer, "Sprintik Client", panelX + 12, panelY + 9, ACCENT);
        context.drawTextWithShadow(textRenderer, "v" + SprintikClient.VERSION, panelX + 98, panelY + 9, 0xFF8B98A5);

        // Reload & Profile quick buttons
        int reloadX = panelX + panelWidth - 122;
        drawButton(context, reloadX, panelY + 5, 56, 16, "Reload");
        drawButton(context, reloadX + 62, panelY + 5, 54, 16, "SaveProf");

        // Left categories
        int catX = panelX + 8;
        int catY = panelY + 34;
        for (Category category : Category.values()) {
            boolean active = category == selectedCategory;
            int bg = active ? 0xFF1A2A30 : BG_CARD;
            context.fill(catX, catY, catX + 116, catY + 24, bg);
            if (active) {
                context.fill(catX, catY, catX + 3, catY + 24, ACCENT);
            }
            context.drawTextWithShadow(textRenderer, category.getDisplayName(), catX + 10, catY + 8, active ? ACCENT : 0xFFD0D8E0);
            catY += 28;
        }

        // Search bar
        searchBar.render(context, textRenderer, ACCENT);

        // Modules list
        List<Module> modules = getFilteredModules();
        int modX = panelX + 132;
        int modY = panelY + 58;

        for (Module module : modules) {
            boolean enabled = module.isEnabled();
            boolean expanded = expandedModules.contains(module);

            context.fill(modX, modY, modX + panelWidth - 144, modY + 22, BG_CARD);
            context.fill(modX, modY, modX + 2, modY + 22, enabled ? ACCENT : 0xFF3A4652);
            context.drawTextWithShadow(textRenderer, module.getName(), modX + 8, modY + 7, enabled ? ACCENT : 0xFFE6EDF3);
            context.drawTextWithShadow(textRenderer, expanded ? "-" : "+", modX + panelWidth - 158, modY + 7, 0xFF8B98A5);
            modY += 24;

            if (expanded) {
                for (Setting<?> setting : module.getSettings()) {
                    modY = renderSetting(context, setting, module, modX + 8, modY, panelWidth - 160);
                }
            }
        }

        super.render(context, mouseX, mouseY, delta);
    }

    private int renderSetting(DrawContext context, Setting<?> setting, Module module, int x, int y, int w) {
        context.fill(x, y, x + w, y + 18, 0xFF12181F);

        if (setting instanceof BooleanSetting bs) {
            context.drawTextWithShadow(textRenderer, bs.getName(), x + 6, y + 5, 0xFFD0D8E0);
            int boxColor = bs.getValue() ? ACCENT : 0xFF2B3540;
            context.fill(x + w - 18, y + 4, x + w - 6, y + 14, boxColor);
        } else if (setting instanceof NumberSetting ns) {
            double ratio = (ns.getValue() - ns.getMin()) / Math.max(0.0001, ns.getMax() - ns.getMin());
            int fillW = (int) (w * ratio);
            context.fill(x, y, x + fillW, y + 18, 0x4400E5C0);
            context.drawTextWithShadow(textRenderer, ns.getName() + ": " + String.format("%.2f", ns.getValue()), x + 6, y + 5, 0xFFE6EDF3);
        } else if (setting instanceof ModeSetting ms) {
            context.drawTextWithShadow(textRenderer, ms.getName() + ": " + ms.getValue(), x + 6, y + 5, ACCENT);
        } else if (setting instanceof ColorSetting cs) {
            context.drawTextWithShadow(textRenderer, cs.getName(), x + 6, y + 5, 0xFFD0D8E0);
            context.fill(x + w - 28, y + 3, x + w - 6, y + 15, cs.getValue());
        } else if (setting instanceof KeybindSetting ks) {
            String keyName = ks.isUnbound() ? "NONE" : String.valueOf(GLFW.glfwGetKeyName(ks.getValue(), 0));
            String label = (listeningKeybindModule == module) ? "Press key..." : "Bind: " + keyName;
            context.drawTextWithShadow(textRenderer, label, x + 6, y + 5, 0xFF9BA8B4);
        }
        return y + 20;
    }

    private void drawButton(DrawContext context, int x, int y, int w, int h, String label) {
        context.fill(x, y, x + w, y + h, 0xFF1B242E);
        context.fill(x, y + h - 1, x + w, y + h, ACCENT);
        context.drawTextWithShadow(textRenderer, label, x + 6, y + 4, 0xFFE6EDF3);
    }

    private List<Module> getFilteredModules() {
        String q = searchBar.getQuery();
        return SprintikClient.getInstance().getModuleManager().getModules().stream()
                .filter(m -> q.isEmpty() ? m.getCategory() == selectedCategory : m.getName().toLowerCase().contains(q))
                .toList();
    }

    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        if (SprintikClient.getInstance().getHudManager().mouseClicked(mouseX, mouseY, button)) {
            return true;
        }

        if (button == 0 && mouseX >= panelX && mouseX <= panelX + panelWidth - 130 && mouseY >= panelY && mouseY <= panelY + 26) {
            draggingPanel = true;
            dragOffsetX = (int) mouseX - panelX;
            dragOffsetY = (int) mouseY - panelY;
            return true;
        }

        int reloadX = panelX + panelWidth - 122;
        if (button == 0 && mouseY >= panelY + 5 && mouseY <= panelY + 21) {
            if (mouseX >= reloadX && mouseX <= reloadX + 56) {
                SprintikClient.getInstance().getConfigManager().load();
                return true;
            }
            if (mouseX >= reloadX + 62 && mouseX <= reloadX + 116) {
                SprintikClient.getInstance().getProfileManager().saveProfile("default");
                return true;
            }
        }

        int catX = panelX + 8;
        int catY = panelY + 34;
        for (Category category : Category.values()) {
            if (mouseX >= catX && mouseX <= catX + 116 && mouseY >= catY && mouseY <= catY + 24) {
                selectedCategory = category;
                return true;
            }
            catY += 28;
        }

        if (searchBar.mouseClicked(mouseX, mouseY, button)) {
            return true;
        }

        int modX = panelX + 132;
        int modY = panelY + 58;
        int modW = panelWidth - 144;
        for (Module module : getFilteredModules()) {
            if (mouseX >= modX && mouseX <= modX + modW && mouseY >= modY && mouseY <= modY + 22) {
                if (button == 0) {
                    module.toggle();
                } else if (button == 1) {
                    if (!expandedModules.remove(module)) {
                        expandedModules.add(module);
                    }
                }
                return true;
            }
            modY += 24;

            if (expandedModules.contains(module)) {
                for (Setting<?> setting : module.getSettings()) {
                    int sx = modX + 8;
                    int sw = panelWidth - 160;
                    if (mouseX >= sx && mouseX <= sx + sw && mouseY >= modY && mouseY <= modY + 18) {
                        if (setting instanceof BooleanSetting bs && button == 0) {
                            bs.toggle();
                            SprintikClient.getInstance().getConfigManager().autoSave();
                            return true;
                        } else if (setting instanceof NumberSetting ns && button == 0) {
                            activeSlider = ns;
                            activeSliderX = sx;
                            activeSliderWidth = sw;
                            updateSlider(mouseX);
                            return true;
                        } else if (setting instanceof ModeSetting ms && button == 0) {
                            ms.cycle();
                            SprintikClient.getInstance().getConfigManager().autoSave();
                            return true;
                        } else if (setting instanceof ColorSetting cs && button == 0) {
                            cs.setValue(cs.getValue() == ACCENT ? 0xFFFF5577 : ACCENT);
                            SprintikClient.getInstance().getConfigManager().autoSave();
                            return true;
                        } else if (setting instanceof KeybindSetting && button == 0) {
                            listeningKeybindModule = module;
                            return true;
                        }
                    }
                    modY += 20;
                }
            }
        }

        return super.mouseClicked(mouseX, mouseY, button);
    }

    @Override
    public boolean mouseDragged(double mouseX, double mouseY, int button, double deltaX, double deltaY) {
        SprintikClient.getInstance().getHudManager().mouseDragged(mouseX, mouseY);
        if (draggingPanel) {
            panelX = (int) mouseX - dragOffsetX;
            panelY = (int) mouseY - dragOffsetY;
            SprintikClient.getInstance().getConfigManager().panelPositions.put("main", new int[]{panelX, panelY});
            return true;
        }
        if (activeSlider != null) {
            updateSlider(mouseX);
            return true;
        }
        return super.mouseDragged(mouseX, mouseY, button, deltaX, deltaY);
    }

    @Override
    public boolean mouseReleased(double mouseX, double mouseY, int button) {
        SprintikClient.getInstance().getHudManager().mouseReleased();
        if (draggingPanel) {
            draggingPanel = false;
            SprintikClient.getInstance().getConfigManager().autoSave();
        }
        if (activeSlider != null) {
            activeSlider = null;
            SprintikClient.getInstance().getConfigManager().autoSave();
        }
        return super.mouseReleased(mouseX, mouseY, button);
    }

    private void updateSlider(double mouseX) {
        double ratio = (mouseX - activeSliderX) / Math.max(1.0, activeSliderWidth);
        ratio = Math.max(0.0, Math.min(1.0, ratio));
        double val = activeSlider.getMin() + ratio * (activeSlider.getMax() - activeSlider.getMin());
        activeSlider.setValue(val);
    }

    @Override
    public boolean charTyped(char chr, int modifiers) {
        return searchBar.charTyped(chr) || super.charTyped(chr, modifiers);
    }

    @Override
    public boolean keyPressed(int keyCode, int scanCode, int modifiers) {
        if (listeningKeybindModule != null) {
            int bound = (keyCode == GLFW.GLFW_KEY_DELETE || keyCode == GLFW.GLFW_KEY_ESCAPE)
                    ? GLFW.GLFW_KEY_UNKNOWN : keyCode;
            listeningKeybindModule.getKeybind().setValue(bound);
            listeningKeybindModule = null;
            SprintikClient.getInstance().getConfigManager().autoSave();
            return true;
        }
        if (searchBar.keyPressed(keyCode)) {
            return true;
        }
        return super.keyPressed(keyCode, scanCode, modifiers);
    }

    @Override
    public boolean shouldPause() {
        return false;
    }
}
