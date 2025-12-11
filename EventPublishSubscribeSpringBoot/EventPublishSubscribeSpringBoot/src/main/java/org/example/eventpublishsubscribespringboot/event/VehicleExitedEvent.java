package org.example.eventpublishsubscribespringboot.event;

import java.time.LocalDateTime;

public record VehicleExitedEvent(String vehicleNumber,
                                 LocalDateTime entryTime, LocalDateTime exitTime) {
}