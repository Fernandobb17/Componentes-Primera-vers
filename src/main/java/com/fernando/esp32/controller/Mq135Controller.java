package com.fernando.esp32.controller;

import com.fernando.esp32.model.Mq135Request;
import com.fernando.esp32.model.Mq135State;
import com.fernando.esp32.service.Mq135Service;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/mq135")
@CrossOrigin
public class Mq135Controller {

    private final Mq135Service mq135Service;

    public Mq135Controller(Mq135Service mq135Service) {
        this.mq135Service = mq135Service;
    }

    @GetMapping
    public Mq135State getMq135() {

        return mq135Service.getMq135();

    }

    @PostMapping
    public Mq135State updateMq135(
            @RequestBody Mq135Request request) {

        mq135Service.updateMq135(request);

        return mq135Service.getMq135();

    }

}