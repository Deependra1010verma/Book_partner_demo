package com.example.bookpartner.repository;

import com.example.bookpartner.model.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee, String> {
    // Additional query methods can be defined here
}
