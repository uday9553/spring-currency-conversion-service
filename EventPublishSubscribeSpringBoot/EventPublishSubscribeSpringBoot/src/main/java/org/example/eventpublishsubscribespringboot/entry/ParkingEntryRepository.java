package org.example.eventpublishsubscribespringboot.entry;

import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ParkingEntryRepository extends JpaRepository<ParkingEntry,Long> {
    Optional<ParkingEntry> findByVehicleNumberAndActiveTrue(String vehicleNumber);
}