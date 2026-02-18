package com.project.OnlineParkingSystem.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.project.OnlineParkingSystem.model.ParkingSlot;
import com.project.OnlineParkingSystem.repository.ParkingRepository;

@RestController
public class ParkingController {

    @Autowired
    private ParkingRepository parkingRepository;

    @GetMapping("/")
    public String home() {
        return "Online Parking System Backend is Running";
    }

    @GetMapping("/slots")
    public List<ParkingSlot> getAllSlots() {
        return parkingRepository.findAll();
    }
}
