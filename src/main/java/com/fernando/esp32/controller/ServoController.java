package com.fernando.esp32.controller;

import com.fernando.esp32.model.ServoRequest;
import com.fernando.esp32.model.ServoState;
import com.fernando.esp32.service.ServoService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/servo")
@CrossOrigin
public class ServoController {

    private final ServoService servoService;

    public ServoController(ServoService servoService) {
        this.servoService = servoService;
    }

    @GetMapping
    public ServoState getServo() {
        return servoService.getServo();
    }

    @PostMapping
    public ServoState updateServo(@RequestBody ServoRequest request) {

        servoService.updateAngle(request.getAngle());

        return servoService.getServo();
    }

}