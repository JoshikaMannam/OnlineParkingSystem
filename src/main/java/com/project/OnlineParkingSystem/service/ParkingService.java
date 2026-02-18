package com.project.OnlineParkingSystem.service;

import java.util.List;
import com.project.OnlineParkingSystem.model.ParkingSlot;

public interface ParkingService {

    List<ParkingSlot> getAllParkingSlots();

    ParkingSlot getParkingSlotById(int id);

    void addParkingSlot(ParkingSlot parkingSlot);

    void removeParkingSlot(int id);
}
