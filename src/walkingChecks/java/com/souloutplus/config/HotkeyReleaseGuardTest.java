package com.souloutplus.config;

import java.util.List;
import java.util.Set;

public final class HotkeyReleaseGuardTest {
    public static void main(String[] args) {
        check(!reset(true, false, List.of(10), Set.of()), "idle never triggers recovery");
        check(!reset(true, true, List.of(10), Set.of(10)), "held key is preserved");
        check(reset(true, true, List.of(10), Set.of()), "missed release clears latch");
        check(!reset(true, true, List.of(10, 20), Set.of(10, 20)), "held chord is preserved");
        check(reset(true, true, List.of(10, 20), Set.of(10)), "missing modifier release clears chord");
        check(reset(false, true, List.of(10), Set.of(10)), "focus loss clears latch");
        check(reset(true, true, List.of(), Set.of()), "unbound latched state clears");
        check(!reset(true, true, List.of(-100, 10), Set.of(-100, 10)), "held mouse chord is preserved");
        check(reset(true, true, List.of(-100, 10), Set.of(10)), "missed mouse release clears chord");
        check(!reset(true, true, List.of(10), Set.of(10, 20)), "unrelated held keys do not clear a valid latch");
        System.out.println("Hotkey release recovery: 10 checks passed");
    }

    private static boolean reset(boolean focused, boolean held, List<Integer> keys, Set<Integer> down) {
        return HotkeyReleaseGuard.shouldReset(focused, held, keys, down::contains);
    }

    private static void check(boolean result, String message) {
        if (!result) throw new AssertionError(message);
    }
}
