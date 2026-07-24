package com.fernando.esp32.service;

import com.fernando.esp32.model.ServoState;
import org.springframework.stereotype.Service;

@Service
public class ServoService {

    private final ServoState servo = new ServoState();

    public ServoState getServo() {
        return servo;
    }

    public void updateAngle(int angle) {
        servo.setAngle(angle);
    }
}