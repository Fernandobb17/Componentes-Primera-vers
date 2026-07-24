package com.fernando.esp32.controller;

import com.fernando.esp32.model.WaterLevelRequest;
import com.fernando.esp32.model.WaterLevelState;
import com.fernando.esp32.service.WaterLevelService;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/water")
@CrossOrigin
public class WaterLevelController {

    private final WaterLevelService service;

    public WaterLevelController(
            WaterLevelService service) {

        this.service = service;

    }

    @GetMapping
    public WaterLevelState getWater() {

        return service.getWater();

    }

    @PostMapping
    public WaterLevelState updateWater(

            @RequestBody WaterLevelRequest request) {

        service.updateWater(request);

        return service.getWater();

    }

}