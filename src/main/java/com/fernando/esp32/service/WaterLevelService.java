package com.fernando.esp32.service;

import com.fernando.esp32.model.WaterLevelRequest;
import com.fernando.esp32.model.WaterLevelState;
import org.springframework.stereotype.Service;

@Service
public class WaterLevelService {

    private final WaterLevelState water =
            new WaterLevelState();

    public WaterLevelState getWater() {
        return water;
    }

    public void updateWater(WaterLevelRequest request) {

        water.setLevel(request.getLevel());

    }

}   