package com.example.Algonive_Employee_Shift_Manager.controller;

import com.example.Algonive_Employee_Shift_Manager.model.Shift;
import com.example.Algonive_Employee_Shift_Manager.service.ShiftService;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

@RestController
@RequestMapping("/api/shifts")
public class ShiftController {

    private final ShiftService shiftService;

    public ShiftController(ShiftService shiftService) {
        this.shiftService = shiftService;
    }

    @PostMapping("/create")
    public Shift createShift(
            @RequestParam Long userId,
            @RequestParam String date,
            @RequestParam String start,
            @RequestParam String end) {

        return shiftService.createShift(
                userId,
                LocalDate.parse(date),
                LocalTime.parse(start),
                LocalTime.parse(end)
        );
    }

    @GetMapping("/employee/{id}")
    public List<Shift> getEmployeeShifts(@PathVariable Long id) {
        return shiftService.getEmployeeShifts(id);
    }
}
