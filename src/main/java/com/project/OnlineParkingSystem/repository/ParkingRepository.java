package com.project.OnlineParkingSystem.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.project.OnlineParkingSystem.model.ParkingSlot;

public interface ParkingRepository extends JpaRepository<ParkingSlot, Long> {
}
