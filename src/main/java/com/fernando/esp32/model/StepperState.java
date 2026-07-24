package com.fernando.esp32.model;

public class StepperState {

    private int position = 0;

    public StepperState() {
    }

    public int getPosition() {
        return position;
    }

    public void setPosition(int position) {
        this.position = position;
    }

}