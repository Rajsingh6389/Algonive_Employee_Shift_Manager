package com.example.Algonive_Employee_Shift_Manager.service;

import com.example.Algonive_Employee_Shift_Manager.model.Shift;
import com.example.Algonive_Employee_Shift_Manager.model.User;
import com.example.Algonive_Employee_Shift_Manager.repository.ShiftRepository;
import com.example.Algonive_Employee_Shift_Manager.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

@Service
public class ShiftService {

    private final ShiftRepository shiftRepository;
    private final UserRepository userRepository;

    public ShiftService(ShiftRepository shiftRepository, UserRepository userRepository) {
        this.shiftRepository = shiftRepository;
        this.userRepository = userRepository;
    }

    public Shift createShift(Long userId, LocalDate date, LocalTime start, LocalTime end) {
        User user = userRepository.findById(userId).orElse(null);
        if (user == null) return null;
        Shift shift = new Shift(date, start, end, user);
        return shiftRepository.save(shift);
    }

    public List<Shift> getEmployeeShifts(Long userId) {
        User user = userRepository.findById(userId).orElse(null);
        return shiftRepository.findByAssignedUser(user);
    }
}
