package com.fernando.esp32.service;

import com.fernando.esp32.model.StepperState;
import org.springframework.stereotype.Service;

@Service
public class StepperService {

    private final StepperState stepper = new StepperState();

    public StepperState getStepper() {
        return stepper;
    }

    public void updatePosition(int position) {
        stepper.setPosition(position);
    }

}