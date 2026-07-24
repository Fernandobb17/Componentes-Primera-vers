package com.fernando.esp32.controller;

import com.fernando.esp32.model.LedRequest;
import com.fernando.esp32.model.LedState;
import com.fernando.esp32.service.LedService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/led")
@CrossOrigin
public class LedController {

    private final LedService ledService;

    public LedController(LedService ledService) {
        this.ledService = ledService;
    }

    @GetMapping
    public LedState getLed() {

        return ledService.getLed();

    }

    @PostMapping
    public LedState updateLed(@RequestBody LedRequest request) {

        ledService.updateLed(request);

        return ledService.getLed();

    }

}