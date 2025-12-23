package com.mxl.employee.controller;

import com.mxl.employee.entity.Employee;
import com.mxl.employee.service.EmployeeService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/employees")
public class EmployeeController {

    private final EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    @GetMapping
    public List<Employee> list() {
        return employeeService.findAll();
    }

    @GetMapping("/{empid}")
    public ResponseEntity<Employee> get(@PathVariable String empid) {
        Optional<Employee> employee = employeeService.findById(empid);
        return employee.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Employee> create(@RequestBody Employee employee) {
        Employee created = employeeService.create(employee);
        return ResponseEntity.created(URI.create("/employees/" + created.getEmpid())).body(created);
    }

    @PutMapping("/{empid}")
    public ResponseEntity<Employee> update(@PathVariable String empid, @RequestBody Employee employee) {
        Optional<Employee> updated = employeeService.update(empid, employee);
        return updated.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{empid}")
    public ResponseEntity<Void> delete(@PathVariable String empid) {
        boolean removed = employeeService.delete(empid);
        if (removed) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}

