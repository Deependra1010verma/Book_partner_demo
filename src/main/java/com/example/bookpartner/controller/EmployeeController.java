package com.example.bookpartner.controller;

import com.example.bookpartner.model.Employee;
import com.example.bookpartner.repository.EmployeeRepository;
import com.example.bookpartner.repository.JobRepository;
import com.example.bookpartner.repository.PublisherRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.util.List;
import java.util.Optional;

@Controller
@RequestMapping("/employees")
public class EmployeeController {

    private final EmployeeRepository employeeRepository;
    private final JobRepository jobRepository;
    private final PublisherRepository publisherRepository;

    @Autowired
    public EmployeeController(EmployeeRepository employeeRepository, JobRepository jobRepository, PublisherRepository publisherRepository) {
        this.employeeRepository = employeeRepository;
        this.jobRepository = jobRepository;
        this.publisherRepository = publisherRepository;
    }

    @GetMapping
    public String listEmployees(Model model) {
        List<Employee> employees = employeeRepository.findAll();
        model.addAttribute("employees", employees);
        return "employees/list";
    }

    @GetMapping("/new")
    public String showCreateForm(Employee employee, Model model) {
        model.addAttribute("jobs", jobRepository.findAll());
        model.addAttribute("publishers", publisherRepository.findAll());
        return "employees/form";
    }

    @PostMapping
    public String createEmployee(@Valid Employee employee, BindingResult result, Model model) {
        if (result.hasErrors()) {
            model.addAttribute("jobs", jobRepository.findAll());
            model.addAttribute("publishers", publisherRepository.findAll());
            return "employees/form";
        }
        employeeRepository.save(employee);
        return "redirect:/employees";
    }

    @GetMapping("/{id}")
    public String viewEmployee(@PathVariable("id") String id, Model model) {
        Optional<Employee> employee = employeeRepository.findById(id);
        if (employee.isEmpty()) {
            return "redirect:/employees";
        }
        model.addAttribute("employee", employee.get());
        return "employees/detail";
    }

    @GetMapping("/{id}/edit")
    public String showEditForm(@PathVariable("id") String id, Model model) {
        Optional<Employee> employee = employeeRepository.findById(id);
        if (employee.isEmpty()) {
            return "redirect:/employees";
        }
        model.addAttribute("employee", employee.get());
        model.addAttribute("jobs", jobRepository.findAll());
        model.addAttribute("publishers", publisherRepository.findAll());
        return "employees/form";
    }

    @PostMapping("/{id}")
    public String updateEmployee(@PathVariable("id") String id, @Valid Employee employee, BindingResult result, Model model) {
        if (result.hasErrors()) {
            employee.setEmpId(id);
            model.addAttribute("jobs", jobRepository.findAll());
            model.addAttribute("publishers", publisherRepository.findAll());
            return "employees/form";
        }
        employeeRepository.save(employee);
        return "redirect:/employees";
    }

    @GetMapping("/{id}/delete")
    public String deleteEmployee(@PathVariable("id") String id) {
        employeeRepository.deleteById(id);
        return "redirect:/employees";
    }
}
