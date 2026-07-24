package com.fernando.esp32.service;

import com.fernando.esp32.model.Mq135Request;
import com.fernando.esp32.model.Mq135State;
import org.springframework.stereotype.Service;

@Service
public class Mq135Service {

    private final Mq135State mq135 = new Mq135State();

    public Mq135State getMq135() {
        return mq135;
    }

    public void updateMq135(Mq135Request request) {

        mq135.setAirQuality1(request.getAirQuality1());
        mq135.setAirQuality2(request.getAirQuality2());

    }

}