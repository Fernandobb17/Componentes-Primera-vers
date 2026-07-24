package com.fernando.esp32.service;

import com.fernando.esp32.model.PumpState;
import org.springframework.stereotype.Service;

@Service
public class PumpService {

    private final PumpState pump = new PumpState();

    public PumpService() {
        pump.setEnabled(false);
    }

    public PumpState getPump() {
        return pump;
    }

    public void updatePump(boolean enabled) {
        pump.setEnabled(enabled);
    }

}