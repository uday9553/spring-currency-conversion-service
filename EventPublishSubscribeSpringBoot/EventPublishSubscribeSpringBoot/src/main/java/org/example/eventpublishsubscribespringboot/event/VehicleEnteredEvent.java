package org.example.eventpublishsubscribespringboot.event;

import java.time.LocalDateTime;

public record VehicleEnteredEvent(String vehicleNumber,LocalDateTime entryTime) {
}