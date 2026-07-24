package com.fernando.esp32.controller;

import com.fernando.esp32.model.Servo2Request;
import com.fernando.esp32.model.Servo2State;
import com.fernando.esp32.service.Servo2Service;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/servo2")
@CrossOrigin("*")
public class Servo2Controller {

    private final Servo2Service service;

    public Servo2Controller(Servo2Service service) {
        this.service = service;
    }

    @GetMapping
    public Servo2State getServo() {
        return service.getServo();
    }

    @PostMapping
    public Servo2State updateServo(
            @RequestBody Servo2Request request) {

        service.updateServo(request);

        return service.getServo();

    }

}