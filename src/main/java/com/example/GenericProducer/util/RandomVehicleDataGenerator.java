package com.example.GenericProducer.util;

import com.example.GenericProducer.pojo.*;
import lombok.NoArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Random;

@Component
@NoArgsConstructor
public class RandomVehicleDataGenerator {

    private static final Random random = new Random();

    private static final List<String> STATUSES = List.of(
            "OK", "NORMAL", "ERROR", "ENGINE_ERROR",
            "SYSTEM_ERROR", "CRITICAL_ALERT", "CRITICAL_ERROR", "REFUEL_ALERT"
    );

    private static final List<String> MESSAGES = List.of(
            "normal", "all good", "stable", "low fuel",
            "high speed", "engine overheat", "engine overheat detected",
            "sensor failure", "failure", "system failure", "critical error", "overheat"
    );

    private static int idCounter = 0;

    public VehicleEvent generateRandomVehicleEvent() {
        return new VehicleEvent(
                ++idCounter,
                generateMetrics(),
                generateVehicle(),
                generateStatusInfo(),
                generateLocation(),
                generateMsg()
        );
    }

    private Metrics generateMetrics() {
        return new Metrics(
                rand(20, 40),      // temperature
                rand(30, 120),     // speed
                rand(10, 70),      // humidity
                rand(950, 1050)    // pressure
        );
    }

    private Vehicle generateVehicle() {
        return new Vehicle(
                rand(50, 100),     // battery
                rand(70, 120),     // engineTemp
                rand(1500, 8000),  // rpm
                rand(10, 70),      // fuelLevel
                rand(10, 120)      // distanceToDepot
        );
    }

    private StatusInfo generateStatusInfo() {
        return new StatusInfo(
                pickRandom(STATUSES),
                rand(0, 5)
        );
    }

    private Location generateLocation() {
        return new Location(
                10 + random.nextDouble() * 20,   // latitude:  10–30
                70 + random.nextDouble() * 10    // longitude: 70–80
        );
    }

    private Msg generateMsg() {
        return new Msg(pickRandom(MESSAGES));
    }

    private static int rand(int min, int max) {
        return min + random.nextInt(max - min + 1);
    }

    private static <T> T pickRandom(List<T> list) {
        return list.get(random.nextInt(list.size()));
    }
}