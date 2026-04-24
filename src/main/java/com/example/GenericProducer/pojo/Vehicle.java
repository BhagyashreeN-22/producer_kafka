package com.example.GenericProducer.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Vehicle {
    private double battery;
    private double engineTemp;
    private double rpm;
    private double fuelLevel;
    private double distanceToDepot;
}