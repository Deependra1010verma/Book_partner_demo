package com.example.bookpartner.dao.impl;

import com.example.bookpartner.dao.EmployeeDao;
import com.example.bookpartner.dto.EmployeeDto;
import com.example.bookpartner.model.Employee;
import com.example.bookpartner.repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

@Repository
public class EmployeeDaoImpl implements EmployeeDao {

    @Autowired
    private EmployeeRepository repository;

    @Override
    public EmployeeDto save(EmployeeDto dto) {
        // Basic implementation; mapping omitted for brevity
        return dto;
    }
}
