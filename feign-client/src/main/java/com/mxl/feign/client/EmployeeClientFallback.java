package com.mxl.feign.client;

import com.mxl.feign.model.EmployeeDto;
import org.springframework.stereotype.Component;

import java.util.Collections;
import java.util.List;

@Component
public class EmployeeClientFallback implements EmployeeClient {
    @Override
    public List<EmployeeDto> list() {
        return Collections.emptyList();
    }

    @Override
    public EmployeeDto get(String empid) {
        EmployeeDto dto = new EmployeeDto();
        dto.setEmpid(empid);
        dto.setEname("fallback");
        dto.setEmail("fallback@local");
        return dto;
    }

    @Override
    public EmployeeDto create(EmployeeDto employeeDto) {
        return failureResponse(employeeDto);
    }

    @Override
    public EmployeeDto update(String empid, EmployeeDto employeeDto) {
        return failureResponse(employeeDto);
    }

    @Override
    public void delete(String empid) {
        // no-op for fallback
    }

    private EmployeeDto failureResponse(EmployeeDto source) {
        EmployeeDto dto = new EmployeeDto();
        dto.setEmpid(source != null ? source.getEmpid() : "unknown");
        dto.setEname("fallback");
        dto.setEmail("fallback@local");
        return dto;
    }
}

