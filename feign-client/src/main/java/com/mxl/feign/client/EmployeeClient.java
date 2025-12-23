package com.mxl.feign.client;

import com.mxl.feign.model.EmployeeDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@FeignClient(name = "employee-service", path = "/employees", fallback = EmployeeClientFallback.class)
public interface EmployeeClient {

    @GetMapping
    List<EmployeeDto> list();

    @GetMapping("/{empid}")
    EmployeeDto get(@PathVariable("empid") String empid);

    @PostMapping(consumes = MediaType.APPLICATION_JSON_VALUE)
    EmployeeDto create(@RequestBody EmployeeDto employeeDto);

    @PutMapping(value = "/{empid}", consumes = MediaType.APPLICATION_JSON_VALUE)
    EmployeeDto update(@PathVariable("empid") String empid, @RequestBody EmployeeDto employeeDto);

    @DeleteMapping("/{empid}")
    void delete(@PathVariable("empid") String empid);
}

