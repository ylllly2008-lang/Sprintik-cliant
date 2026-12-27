package com.sprintik.client.setting;

import java.util.List;

public class ModeSetting extends Setting<String> {
    private final List<String> modes;

    public ModeSetting(String name, List<String> modes, String defaultMode) {
        super(name, defaultMode);
        this.modes = List.copyOf(modes);
    }

    public List<String> getModes() {
        return modes;
    }

    public void cycle() {
        int idx = modes.indexOf(value);
        int next = (idx + 1) % modes.size();
        setValue(modes.get(next));
    }
}
