package com.example;

public enum ModModules {
    DOUBLE_JUMP("Double Jump", false);
    // You can add more here later: SPEED_BOOST("Speed", false), etc.

    private final String name;
    private boolean enabled;

    ModModules(String name, boolean defaultState) {
        this.name = name;
        this.enabled = defaultState;
    }

    public String getName() { return name; }
    public boolean isEnabled() { return enabled; }
    public void toggle() { this.enabled = !this.enabled; }
}