package com.fernando.esp32.controller;

import com.fernando.esp32.model.FanRequest;
import com.fernando.esp32.model.FanState;
import com.fernando.esp32.service.FanService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/fan")
@CrossOrigin
public class FanController {

    private final FanService service;

    public FanController(FanService service) {
        this.service = service;
    }

    @GetMapping
    public FanState getFan() {

        return service.getFan();

    }

    @PostMapping
    public FanState updateFan(
            @RequestBody FanRequest request) {

        service.updateFan(request);

        return service.getFan();

    }

}