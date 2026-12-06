package com.souloutplus.config;

/** Internal bridge: reset transient state without changing bindings or invoking callbacks. */
public interface ResettableHotkeyState {
    void souloutplus$resetReleasedState();
}
