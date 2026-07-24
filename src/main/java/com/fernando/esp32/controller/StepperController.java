package com.fernando.esp32.controller;

import com.fernando.esp32.model.StepperRequest;
import com.fernando.esp32.model.StepperState;
import com.fernando.esp32.service.StepperService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/stepper")
@CrossOrigin
public class StepperController {

    private final StepperService stepperService;

    public StepperController(StepperService stepperService) {
        this.stepperService = stepperService;
    }

    @GetMapping
    public StepperState getStepper() {
        return stepperService.getStepper();
    }

    @PostMapping
    public StepperState updateStepper(@RequestBody StepperRequest request) {

        stepperService.updatePosition(request.getPosition());

        return stepperService.getStepper();

    }

}