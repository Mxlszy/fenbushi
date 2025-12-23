package com.mxl.feign.controller;

import com.mxl.feign.client.EmployeeClient;
import com.mxl.feign.model.EmployeeDto;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/feign/employees")
public class FeignEmployeeController {

    private final EmployeeClient employeeClient;

    public FeignEmployeeController(EmployeeClient employeeClient) {
        this.employeeClient = employeeClient;
    }

    @GetMapping
    public List<EmployeeDto> list() {
        return employeeClient.list();
    }

    @GetMapping("/{empid}")
    public ResponseEntity<EmployeeDto> get(@PathVariable String empid) {
        EmployeeDto dto = employeeClient.get(empid);
        if (dto == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(dto);
    }

    @PostMapping
    public EmployeeDto create(@RequestBody EmployeeDto employeeDto) {
        return employeeClient.create(employeeDto);
    }

    @PutMapping("/{empid}")
    public EmployeeDto update(@PathVariable String empid, @RequestBody EmployeeDto employeeDto) {
        return employeeClient.update(empid, employeeDto);
    }

    @DeleteMapping("/{empid}")
    public ResponseEntity<Void> delete(@PathVariable String empid) {
        employeeClient.delete(empid);
        return ResponseEntity.noContent().build();
    }
}

