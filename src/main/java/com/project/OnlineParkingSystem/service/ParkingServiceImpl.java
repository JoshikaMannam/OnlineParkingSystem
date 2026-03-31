package com.project.OnlineParkingSystem.service;

import com.project.OnlineParkingSystem.model.ParkingSlot;
import com.project.OnlineParkingSystem.repository.ParkingRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ParkingServiceImpl implements ParkingService {

    @Autowired
    private ParkingRepository repository;

    @Override
    public ParkingSlot saveSlot(ParkingSlot slot) {
        return repository.save(slot);
    }

    @Override
    public List<ParkingSlot> getAllSlots() {
        return repository.findAll();
    }

    @Override
    public List<ParkingSlot> getAvailableSlots() {
        return repository.findByOccupied(false);
    }

    @Override
    public List<ParkingSlot> getOccupiedSlots() {
        return repository.findByOccupied(true);
    }

    @Override
    public ParkingSlot updateStatus(Long id, boolean occupied, String vehicleNumber) {
        ParkingSlot slot = repository.findById(id).orElseThrow();
        slot.setOccupied(occupied);
        slot.setVehicleNumber(vehicleNumber);
        return repository.save(slot);
    }
}