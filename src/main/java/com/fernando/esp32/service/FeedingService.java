package com.fernando.esp32.service;

import com.fernando.esp32.model.*;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

@Service
public class FeedingService {

    private final UltrasonicService ultrasonicService;
    private final WaterLevelService waterLevelService;
    private final StepperService stepperService;
    private final PumpService pumpService;

    // Umbrales
    private static final double FOOD_LOW_THRESHOLD = 25.0; // cm (distancia grande = poca comida)
    private static final int WATER_LOW_THRESHOLD = 1000;    // Valor analógico bajo = poca agua

    // Estados anteriores
    private boolean lastDispensingFood = false;
    private boolean lastDispensingWater = false;
    
    // Tiempo de dispensado
    private static final long DISPENSE_COOLDOWN = 30000; // 30 segundos entre dispensados
    private long lastFoodDispenseTime = 0;
    private long lastWaterDispenseTime = 0;

    public FeedingService(UltrasonicService ultrasonicService,
                           WaterLevelService waterLevelService,
                           StepperService stepperService,
                           PumpService pumpService) {
        this.ultrasonicService = ultrasonicService;
        this.waterLevelService = waterLevelService;
        this.stepperService = stepperService;
        this.pumpService = pumpService;
    }

    /**
     * Verifica cada 10 segundos los niveles de comida y agua
     */
    @Scheduled(fixedRate = 10000)
    public void checkFeedingLevels() {
        
        checkFoodLevel();
        checkWaterLevel();
    }

    /**
     * Verifica el nivel de comida usando el sensor ultrasónico
     */
    private void checkFoodLevel() {
        
        UltrasonicState ultrasonic = ultrasonicService.getUltrasonic();
        double distance = ultrasonic.getDistance();

        // Si la distancia es mayor al umbral, significa que hay poca comida
        if (distance > FOOD_LOW_THRESHOLD && !lastDispensingFood) {
            
            // Verificar cooldown
            long currentTime = System.currentTimeMillis();
            if (currentTime - lastFoodDispenseTime < DISPENSE_COOLDOWN) {
                return; // Esperar cooldown
            }

            System.out.println("⚠️ Nivel de comida BAJO. Distancia: " + distance + "cm");
            System.out.println("🍖 Activando dispensador de alimento...");

            // Activar motor paso a paso para dispensar comida
            dispenseFood();
            
            lastFoodDispenseTime = currentTime;
            lastDispensingFood = true;
            
        } else if (distance <= FOOD_LOW_THRESHOLD && lastDispensingFood) {
            lastDispensingFood = false;
            System.out.println("✅ Nivel de comida RESTABLECIDO");
        }
    }

    /**
     * Verifica el nivel de agua
     */
    private void checkWaterLevel() {
        
        WaterLevelState water = waterLevelService.getWater();
        int waterLevel = water.getLevel();

        // Si el nivel de agua es bajo (valor analógico bajo)
        if (waterLevel < WATER_LOW_THRESHOLD && !lastDispensingWater) {
            
            // Verificar cooldown
            long currentTime = System.currentTimeMillis();
            if (currentTime - lastWaterDispenseTime < DISPENSE_COOLDOWN) {
                return; // Esperar cooldown
            }

            System.out.println("⚠️ Nivel de agua BAJO. Valor: " + waterLevel);
            System.out.println("💧 Activando bomba de agua...");

            // Activar bomba de agua
            dispenseWater();
            
            lastWaterDispenseTime = currentTime;
            lastDispensingWater = true;
            
        } else if (waterLevel >= WATER_LOW_THRESHOLD && lastDispensingWater) {
            lastDispensingWater = false;
            System.out.println("✅ Nivel de agua RESTABLECIDO");
        }
    }

    /**
     * Dispensa comida usando el motor paso a paso
     * Gira una vuelta completa (2048 pasos) para dispensar
     */
    private void dispenseFood() {
        
        StepperState stepper = stepperService.getStepper();
        int currentPosition = stepper.getPosition();
        
        // Mover el motor 2048 pasos (1 vuelta completa típica)
        int newPosition = currentPosition + 2048;
        
        // Limitar a un máximo razonable
        if (newPosition > 4096) {
            newPosition = 4096;
        }
        
        stepperService.updatePosition(newPosition);
        
        System.out.println("🍖 Dispensador movido a posición: " + newPosition);
        
        // Programar retorno a posición inicial después de 2 segundos
        new Thread(() -> {
            try {
                Thread.sleep(2000);
                stepperService.updatePosition(0);
                System.out.println("🍖 Dispensador regresado a posición inicial");
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }).start();
    }

    /**
     * Dispensa agua activando la bomba por 3 segundos
     */
    private void dispenseWater() {
        
        pumpService.updatePump(true);
        System.out.println("💧 Bomba de agua ENCENDIDA");
        
        // Programar apagado después de 3 segundos
        new Thread(() -> {
            try {
                Thread.sleep(3000);
                pumpService.updatePump(false);
                System.out.println("💧 Bomba de agua APAGADA");
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }).start();
    }
}