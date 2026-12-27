package com.sprintik.client;

import com.sprintik.client.config.ConfigManager;
import com.sprintik.client.config.ProfileManager;
import com.sprintik.client.hud.HudManager;
import com.sprintik.client.keybind.KeybindManager;
import com.sprintik.client.module.ModuleManager;
import com.sprintik.client.ui.ClickGuiScreen;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.client.MinecraftClient;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class SprintikClient implements ClientModInitializer {
    public static final String MOD_ID = "sprintikclient";
    public static final String NAME = "Sprintik Client";
    public static final String VERSION = "1.0.0";
    public static final String PREFIX = "sprintik";
    public static final int ACCENT_COLOR = 0xFF00E5C0;

    public static final Logger LOGGER = LoggerFactory.getLogger(NAME);

    private static SprintikClient instance;

    private ModuleManager moduleManager;
    private KeybindManager keybindManager;
    private ConfigManager configManager;
    private ProfileManager profileManager;
    private HudManager hudManager;

    @Override
    public void onInitializeClient() {
        instance = this;
        LOGGER.info("Initializing {} v{}", NAME, VERSION);

        this.moduleManager = new ModuleManager();
        this.keybindManager = new KeybindManager();
        this.hudManager = new HudManager();
        this.configManager = new ConfigManager();
        this.profileManager = new ProfileManager(this.configManager);

        this.configManager.load();

        ClientTickEvents.END_CLIENT_TICK.register(this::onClientTick);
        HudRenderCallback.EVENT.register((drawContext, tickCounter) -> hudManager.render(drawContext));
    }

    private void onClientTick(MinecraftClient client) {
        if (client.player == null) {
            return;
        }
        keybindManager.tick(client);
        moduleManager.onTick(client);
    }

    public void openClickGui() {
        MinecraftClient client = MinecraftClient.getInstance();
        if (client.currentScreen instanceof ClickGuiScreen) {
            return;
        }
        client.setScreen(new ClickGuiScreen());
    }

    public static SprintikClient getInstance() {
        return instance;
    }

    public ModuleManager getModuleManager() {
        return moduleManager;
    }

    public KeybindManager getKeybindManager() {
        return keybindManager;
    }

    public ConfigManager getConfigManager() {
        return configManager;
    }

    public ProfileManager getProfileManager() {
        return profileManager;
    }

    public HudManager getHudManager() {
        return hudManager;
    }
}
