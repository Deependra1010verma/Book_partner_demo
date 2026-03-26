package com.example.bookpartner.dao;

import com.example.bookpartner.dto.EmployeeDto;
import java.util.Optional;

public interface EmployeeDao {
    EmployeeDto save(EmployeeDto dto);
    // Add findById, delete, etc.
}
