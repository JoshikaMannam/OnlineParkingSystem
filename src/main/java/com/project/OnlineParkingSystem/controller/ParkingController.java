package com.project.OnlineParkingSystem.controller;

import com.project.OnlineParkingSystem.model.ParkingSlot;
import com.project.OnlineParkingSystem.service.ParkingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/parking")
@CrossOrigin
public class ParkingController {

    @Autowired
    private ParkingService service;

    @PostMapping("/slot")
    public ParkingSlot createSlot(@RequestBody ParkingSlot slot) {
        return service.saveSlot(slot);
    }

    @GetMapping("/slots")
    public List<ParkingSlot> getAll() {
        return service.getAllSlots();
    }

    @PutMapping("/slot/{id}")
    public ParkingSlot update(
            @PathVariable Long id,
            @RequestParam boolean occupied,
            @RequestParam String vehicleNumber
    ) {
        return service.updateStatus(id, occupied, vehicleNumber);
    }

    @GetMapping("/available")
    public List<ParkingSlot> available() {
        return service.getAvailableSlots();
    }

    @GetMapping("/occupied")
    public List<ParkingSlot> occupied() {
        return service.getOccupiedSlots();
    }
}