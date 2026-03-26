package com.example.bookpartner.service.impl;

import com.example.bookpartner.dao.EmployeeDao;
import com.example.bookpartner.dto.EmployeeDto;
import com.example.bookpartner.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class EmployeeServiceImpl implements EmployeeService {

    @Autowired
    private EmployeeDao dao;

    @Override
    public EmployeeDto saveEmployee(EmployeeDto dto) {
        return dao.save(dto);
    }
}
