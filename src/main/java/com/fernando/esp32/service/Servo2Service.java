package com.fernando.esp32.service;

import com.fernando.esp32.model.Servo2Request;
import com.fernando.esp32.model.Servo2State;
import org.springframework.stereotype.Service;

@Service
public class Servo2Service {

    private final Servo2State servo = new Servo2State();

    public Servo2State getServo() {
        return servo;
    }

    public void updateServo(Servo2Request request) {

        int angle = request.getAngle();

        if(angle < 0)
            angle = 0;

        if(angle > 180)
            angle = 180;

        servo.setAngle(angle);

    }

    // AGREGAR ESTE MÉTODO NUEVO
    public void updateAngle(int angle) {
        if(angle < 0)
            angle = 0;
        if(angle > 180)
            angle = 180;
        servo.setAngle(angle);
    }

}