package com.fernando.esp32.controller;

import com.fernando.esp32.model.DeviceState;
import com.fernando.esp32.service.*;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/devices")
@CrossOrigin
public class DeviceController {

    private final ServoService servoService;
    private final Servo2Service servo2Service;
    private final StepperService stepperService;
    private final PumpService pumpService;
    private final MotionService motionService;
    private final LedService ledService;
    private final FanService fanService;
    private final DhtService dhtService;
    private final Mq135Service mq135Service;
    private final WaterLevelService waterLevelService;
    private final UltrasonicService ultrasonicService;

    public DeviceController(
            ServoService servoService,
            Servo2Service servo2Service,
            StepperService stepperService,
            PumpService pumpService,
            MotionService motionService,
            LedService ledService,
            FanService fanService,
            DhtService dhtService,
            Mq135Service mq135Service,
            WaterLevelService waterLevelService,
            UltrasonicService ultrasonicService) {

        this.servoService = servoService;
        this.servo2Service = servo2Service;
        this.stepperService = stepperService;
        this.pumpService = pumpService;
        this.motionService = motionService;
        this.ledService = ledService;
        this.fanService = fanService;
        this.dhtService = dhtService;
        this.mq135Service = mq135Service;
        this.waterLevelService = waterLevelService;
        this.ultrasonicService = ultrasonicService;

    }

    @GetMapping
    public DeviceState getDevices() {

        return new DeviceState(

                servoService.getServo(),

                servo2Service.getServo(),

                stepperService.getStepper(),

                pumpService.getPump(),

                motionService.getMotion(),

                ledService.getLed(),

                fanService.getFan(),

                dhtService.getDht(),

                mq135Service.getMq135(),

                waterLevelService.getWater(),

                ultrasonicService.getUltrasonic()

        );

    }

}