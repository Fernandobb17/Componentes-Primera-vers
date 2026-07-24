package com.fernando.esp32.controller;

import com.fernando.esp32.model.MotionRequest;
import com.fernando.esp32.model.MotionState;
import com.fernando.esp32.service.MotionService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/motion")
@CrossOrigin
public class MotionController {

    private final MotionService motionService;

    public MotionController(MotionService motionService) {
        this.motionService = motionService;
    }

    @GetMapping
    public MotionState getMotion() {

        return motionService.getMotion();

    }

    @PostMapping
    public MotionState updateMotion(@RequestBody MotionRequest request) {

        motionService.updateMotion(request);

        return motionService.getMotion();

    }

}