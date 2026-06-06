package com.example.employeeapi.controller;

import com.example.employeeapi.dto.EmployeeDTO;
import com.example.employeeapi.entity.Employee;
import com.example.employeeapi.service.EmployeeService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;


import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/employees")
public class EmployeeController {

    private final EmployeeService service;

    public EmployeeController(EmployeeService service) {
        this.service = service;
    }

    @GetMapping
    public List<EmployeeDTO> getAllEmployees() {
        return service.getAllEmployees().stream().map(employee -> {
            EmployeeDTO dto = new EmployeeDTO();
            dto.setId(employee.getId());
            dto.setName(employee.getName());
            dto.setEmail(employee.getEmail());
            dto.setDepartment(employee.getDepartment());
            dto.setSalary(employee.getSalary());
            return dto;
        }).collect(Collectors.toList());
    }

    @GetMapping("/add")
    public Employee addEmployeeSample() {

        Employee employee = new Employee();
        employee.setName("Chanti");
        employee.setEmail("chanti@gmail.com");
        employee.setDepartment("IT");
        employee.setSalary(50000);

        return service.saveEmployee(employee);
    }


    @PostMapping
    public ResponseEntity<EmployeeDTO> addEmployee(
            @Valid @RequestBody EmployeeDTO dto) {

        Employee employee = new Employee();
        employee.setName(dto.getName());
        employee.setEmail(dto.getEmail());
        employee.setDepartment(dto.getDepartment());
        employee.setSalary(dto.getSalary());

        Employee saved = service.saveEmployee(employee);

        dto.setId(saved.getId());

        return new ResponseEntity<>(dto, HttpStatus.CREATED);
    }
    @GetMapping("/update/{id}")
    public Employee updateSample(@PathVariable Long id) {

        Employee employee = new Employee();
        employee.setName("Updated Chanti");
        employee.setEmail("updated@gmail.com");
        employee.setDepartment("HR");
        employee.setSalary(70000);

        return service.updateEmployee(id, employee);
    }
    @GetMapping("/delete/{id}")
    public String deleteEmployeeTest(@PathVariable Long id) {
        service.deleteEmployee(id);
        return "Deleted";
    }

    @PutMapping("/{id}")
    public Employee updateEmployee(@PathVariable Long id,
                                   @RequestBody Employee employee) {
        return service.updateEmployee(id, employee);
    }

    @DeleteMapping("/{id}")
    public String deleteEmployee(@PathVariable Long id) {
        service.deleteEmployee(id);
        return "Employee deleted successfully";
    }
}