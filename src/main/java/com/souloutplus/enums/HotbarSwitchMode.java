package com.souloutplus.enums;

import fi.dy.masa.malilib.config.IConfigOptionListEntry;
import fi.dy.masa.malilib.util.StringUtils;

public enum HotbarSwitchMode implements IConfigOptionListEntry {
    NORMAL("normal"),
    SCROLL_SPEED("scroll_speed"),
    LOCKED("locked");

    private final String name;

    HotbarSwitchMode(String name) {
        this.name = name;
    }

    @Override
    public String getStringValue() {
        return this.name;
    }

    @Override
    public String getDisplayName() {
        return StringUtils.translate("souloutplus.enum.hotbar_switch_mode." + this.name);
    }

    @Override
    public IConfigOptionListEntry cycle(boolean forward) {
        int id = this.ordinal();
        int max = values().length - 1;
        return values()[forward ? (id < max ? id + 1 : 0) : (id > 0 ? id - 1 : max)];
    }

    @Override
    public IConfigOptionListEntry fromString(String value) {
        for (HotbarSwitchMode entry : values()) {
            if (entry.name.equals(value)) {
                return entry;
            }
        }
        return values()[0];
    }
}
