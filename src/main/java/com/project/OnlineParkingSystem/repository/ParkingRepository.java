package com.project.OnlineParkingSystem.repository;

import com.project.OnlineParkingSystem.model.ParkingSlot;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ParkingRepository extends JpaRepository<ParkingSlot, Long> {
    List<ParkingSlot> findByOccupied(boolean occupied);
}