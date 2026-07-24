package com.fernando.esp32.controller;

import com.fernando.esp32.model.DhtRequest;
import com.fernando.esp32.model.DhtState;
import com.fernando.esp32.service.DhtService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/dht")
@CrossOrigin
public class DhtController {

    private final DhtService dhtService;

    public DhtController(DhtService dhtService) {

        this.dhtService = dhtService;

    }

    @GetMapping
    public DhtState getDht() {

        return dhtService.getDht();

    }

    @PostMapping
    public DhtState update(@RequestBody DhtRequest request) {

        dhtService.updateDht(request);

        return dhtService.getDht();

    }

}