package com.fernando.esp32.service;

import com.fernando.esp32.model.UltrasonicRequest;
import com.fernando.esp32.model.UltrasonicState;
import org.springframework.stereotype.Service;

@Service
public class UltrasonicService {

    private final UltrasonicState ultrasonic =
            new UltrasonicState();

    public UltrasonicState getUltrasonic() {
        return ultrasonic;
    }

    public void update(UltrasonicRequest request) {

        ultrasonic.setDistance(
                request.getDistance()
        );

    }

}