package com.project.OnlineParkingSystem.model;

import jakarta.persistence.*;
import java.time.LocalTime;

@Entity
@Table(name="security_personnel")
public class SecurityPersonnel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private LocalTime shiftStart;
    private LocalTime shiftEnd;

    @ManyToOne
    @JoinColumn(name="assigned_lot_id")
    private ParkingLot assignedLot;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public LocalTime getShiftStart() { return shiftStart; }
    public void setShiftStart(LocalTime shiftStart) { this.shiftStart = shiftStart; }

    public LocalTime getShiftEnd() { return shiftEnd; }
    public void setShiftEnd(LocalTime shiftEnd) { this.shiftEnd = shiftEnd; }

    public ParkingLot getAssignedLot() { return assignedLot; }
    public void setAssignedLot(ParkingLot assignedLot) { this.assignedLot = assignedLot; }
}