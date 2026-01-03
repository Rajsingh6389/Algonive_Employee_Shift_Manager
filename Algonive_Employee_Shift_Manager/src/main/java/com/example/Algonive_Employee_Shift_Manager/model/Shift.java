package com.example.Algonive_Employee_Shift_Manager.model;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.time.LocalTime;

@Entity
@Table(name = "shifts")
public class Shift {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDate shiftDate;
    private LocalTime startTime;
    private LocalTime endTime;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User assignedUser;

    public Shift() {}

    public Shift(LocalDate shiftDate, LocalTime startTime, LocalTime endTime, User assignedUser) {
        this.shiftDate = shiftDate;
        this.startTime = startTime;
        this.endTime = endTime;
        this.assignedUser = assignedUser;
    }

    public Long getId() { return id; }
    public LocalDate getShiftDate() { return shiftDate; }
    public LocalTime getStartTime() { return startTime; }
    public LocalTime getEndTime() { return endTime; }
    public User getAssignedUser() { return assignedUser; }
}
