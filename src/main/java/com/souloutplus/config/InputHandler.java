package com.souloutplus.config;

import com.google.common.collect.ImmutableList;
import com.souloutplus.SoulOutPlus;
import fi.dy.masa.malilib.hotkeys.IHotkey;
import fi.dy.masa.malilib.hotkeys.IKeybindManager;
import fi.dy.masa.malilib.hotkeys.IKeybindProvider;
import fi.dy.masa.malilib.hotkeys.IKeyboardInputHandler;
import fi.dy.masa.malilib.hotkeys.KeybindMulti;

public class InputHandler implements IKeybindProvider, IKeyboardInputHandler {
    private static final InputHandler INSTANCE = new InputHandler();

    @Override
    public void addKeysToMap(IKeybindManager manager) {
        for (IHotkey hotkey : Configs.HOTKEYS) {
            manager.addKeybindToMap(hotkey.getKeybind());
        }
    }

    @Override
    public void addHotkeys(IKeybindManager manager) {
        manager.addHotkeysForCategory(SoulOutPlus.MOD_ID, "hotkeys", Configs.HOTKEYS);
    }

    public static InputHandler getInstance() {
        return INSTANCE;
    }

    public static void recoverReleasedHotkeys(boolean focused) {
        // MaLiLib already prunes its shared PRESSED_KEYS each tick, but a missing release
        // event leaves each binding's pressed flag latched. Fix only our own bindings.
        for (IHotkey hotkey : Configs.HOTKEYS) {
            var keybind = hotkey.getKeybind();
            if (HotkeyReleaseGuard.shouldReset(focused, keybind.isKeybindHeld(),
                    keybind.getKeys(), KeybindMulti::isKeyDown)
                    && keybind instanceof ResettableHotkeyState state) {
                state.souloutplus$resetReleasedState();
            }
        }
    }
}
