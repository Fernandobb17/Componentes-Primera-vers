package com.fernando.esp32.service;

import com.fernando.esp32.model.DhtRequest;
import com.fernando.esp32.model.DhtState;
import org.springframework.stereotype.Service;

@Service
public class DhtService {

    private final DhtState dht = new DhtState();

    public DhtState getDht() {
        return dht;
    }

    public void updateDht(DhtRequest request) {

        dht.setTemperature1(request.getTemperature1());
        dht.setHumidity1(request.getHumidity1());

        dht.setTemperature2(request.getTemperature2());
        dht.setHumidity2(request.getHumidity2());

    }

}