package com.fernando.esp32.service;

import com.fernando.esp32.model.LedRequest;
import com.fernando.esp32.model.LedState;
import org.springframework.stereotype.Service;

@Service
public class LedService {

    private final LedState led = new LedState();

    public LedState getLed() {
        return led;
    }

    public void updateLed(LedRequest request) {

        led.setRoom1Led(request.isRoom1Led());
        led.setRoom2Led(request.isRoom2Led());
        led.setAutomatic(request.isAutomatic());

    }

    public void setRoom1Led(boolean value) {
        led.setRoom1Led(value);
    }

    public void setRoom2Led(boolean value) {
        led.setRoom2Led(value);
    }

}