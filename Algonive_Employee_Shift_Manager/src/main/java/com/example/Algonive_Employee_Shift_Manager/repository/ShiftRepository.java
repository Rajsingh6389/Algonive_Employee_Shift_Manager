package com.example.Algonive_Employee_Shift_Manager.repository;

import com.example.Algonive_Employee_Shift_Manager.model.Shift;
import com.example.Algonive_Employee_Shift_Manager.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ShiftRepository extends JpaRepository<Shift, Long> {
    List<Shift> findByAssignedUser(User user);
}
