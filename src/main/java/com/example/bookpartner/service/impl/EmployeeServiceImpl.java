package com.example.bookpartner.service.impl;

import com.example.bookpartner.dto.EmployeeDto;
import com.example.bookpartner.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import com.example.bookpartner.repository.EmployeeRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class EmployeeServiceImpl implements EmployeeService {

    @Autowired
    private EmployeeRepository employeeRepository;

    @Override
    public EmployeeDto saveEmployee(EmployeeDto dto) {
        return dto; // Refactored out DAO calls
    }
}
