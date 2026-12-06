package com.souloutplus.config;

import java.util.List;
import java.util.function.IntPredicate;

/** Detect missed releases without manufacturing another hotkey event. */
public final class HotkeyReleaseGuard {
    private HotkeyReleaseGuard() {}

    public static boolean shouldReset(boolean focused, boolean latched, List<Integer> keys,
                                      IntPredicate physicallyDown) {
        if (!latched) return false;
        if (!focused || keys.isEmpty()) return true;
        for (int key : keys) {
            if (!physicallyDown.test(key)) return true;
        }
        return false;
    }
}
