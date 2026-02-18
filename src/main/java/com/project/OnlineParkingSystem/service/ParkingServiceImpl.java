package com.project.OnlineParkingSystem.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.project.OnlineParkingSystem.model.ParkingSlot;
import com.project.OnlineParkingSystem.repository.ParkingRepository;

@Service
public class ParkingServiceImpl {

    @Autowired
    private ParkingRepository parkingRepository;

    public List<ParkingSlot> getAllParkingSlots() {
        return parkingRepository.findAll();
    }

    public ParkingSlot getParkingSlotById(Long id) {
        return parkingRepository.findById(id).orElse(null);
    }

    public ParkingSlot saveParkingSlot(ParkingSlot parkingSlot) {
        return parkingRepository.save(parkingSlot);
    }

    public void deleteParkingSlot(Long id) {
        parkingRepository.deleteById(id);
    }
}
