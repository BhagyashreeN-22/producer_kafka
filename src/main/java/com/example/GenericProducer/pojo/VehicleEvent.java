package com.example.GenericProducer.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class VehicleEvent {
    private int id;
    private Metrics metrics;
    private Vehicle vehicle;
    private StatusInfo statusInfo;
    private Location location;
    private Msg msg;
}