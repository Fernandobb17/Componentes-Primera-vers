package com.fernando.esp32.controller;

import com.fernando.esp32.model.PumpRequest;
import com.fernando.esp32.model.PumpState;
import com.fernando.esp32.service.PumpService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/pump")
@CrossOrigin
public class PumpController {

    private final PumpService pumpService;

    public PumpController(PumpService pumpService) {
        this.pumpService = pumpService;
    }

    @GetMapping
    public PumpState getPump() {
        return pumpService.getPump();
    }

    @PostMapping
    public PumpState updatePump(@RequestBody PumpRequest request) {

        pumpService.updatePump(request.isEnabled());

        return pumpService.getPump();

    }

}