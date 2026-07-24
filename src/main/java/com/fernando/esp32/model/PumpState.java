package com.fernando.esp32.model;

public class PumpState {

    private boolean enabled;

    public PumpState() {
        this.enabled = false;
    }

    public boolean isEnabled() {
        return enabled;
    }

    public void setEnabled(boolean enabled) {
        this.enabled = enabled;
    }

}