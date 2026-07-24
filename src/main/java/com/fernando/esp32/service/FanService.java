package com.fernando.esp32.service;

import com.fernando.esp32.model.FanRequest;
import com.fernando.esp32.model.FanState;
import org.springframework.stereotype.Service;

@Service
public class FanService {

    private final FanState fan = new FanState();

    public FanState getFan() {
        return fan;
    }

    public void updateFan(FanRequest request) {

        fan.setFan1(request.isFan1());

        fan.setFan2(request.isFan2());

        fan.setAutomatic(request.isAutomatic());

    }

}