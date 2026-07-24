package com.fernando.esp32.model;

public class PumpRequest {

    private boolean enabled;

    public PumpRequest() {
    }

    public boolean isEnabled() {
        return enabled;
    }

    public void setEnabled(boolean enabled) {
        this.enabled = enabled;
    }

}