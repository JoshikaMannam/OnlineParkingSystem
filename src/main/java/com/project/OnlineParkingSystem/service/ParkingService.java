package com.project.OnlineParkingSystem.service;

import com.project.OnlineParkingSystem.model.ParkingSlot;
import java.util.List;

public interface ParkingService {
    ParkingSlot saveSlot(ParkingSlot slot);
    List<ParkingSlot> getAllSlots();
    List<ParkingSlot> getAvailableSlots();
    List<ParkingSlot> getOccupiedSlots();
    ParkingSlot updateStatus(Long id, boolean occupied, String vehicleNumber);
}