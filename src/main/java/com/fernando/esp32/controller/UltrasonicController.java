package com.fernando.esp32.controller;

import com.fernando.esp32.model.UltrasonicRequest;
import com.fernando.esp32.model.UltrasonicState;
import com.fernando.esp32.service.UltrasonicService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/ultrasonic")
@CrossOrigin
public class UltrasonicController {

    private final UltrasonicService ultrasonicService;

    public UltrasonicController(
            UltrasonicService ultrasonicService) {

        this.ultrasonicService = ultrasonicService;

    }

    @PostMapping
    public UltrasonicState update(
            @RequestBody UltrasonicRequest request){

        ultrasonicService.update(request);

        return ultrasonicService.getUltrasonic();

    }

}