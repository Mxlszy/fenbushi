package com.mxl.employee.service;

import com.mxl.employee.entity.Employee;
import com.mxl.employee.repository.EmployeeRepository;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.core.ValueOperations;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class EmployeeService {

    private static final String CACHE_PREFIX = "employee:";

    private final EmployeeRepository repository;
    private final RedisTemplate<String, Employee> redisTemplate;

    public EmployeeService(EmployeeRepository repository, RedisTemplate<String, Employee> redisTemplate) {
        this.repository = repository;
        this.redisTemplate = redisTemplate;
    }

    public List<Employee> findAll() {
        return repository.findAll();
    }

    public Optional<Employee> findById(String empid) {
        String cacheKey = CACHE_PREFIX + empid;
        ValueOperations<String, Employee> ops = redisTemplate.opsForValue();
        Employee cached = ops.get(cacheKey);
        if (cached != null) {
            return Optional.of(cached);
        }
        Optional<Employee> fromDb = repository.findById(empid);
        fromDb.ifPresent(employee -> ops.set(cacheKey, employee));
        return fromDb;
    }

    @Transactional
    public Employee create(Employee employee) {
        Employee saved = repository.save(employee);
        redisTemplate.opsForValue().set(CACHE_PREFIX + saved.getEmpid(), saved);
        return saved;
    }

    @Transactional
    public Optional<Employee> update(String empid, Employee updated) {
        return repository.findById(empid).map(existing -> {
            updated.setEmpid(empid);
            Employee saved = repository.save(updated);
            redisTemplate.opsForValue().set(CACHE_PREFIX + empid, saved);
            return saved;
        });
    }

    @Transactional
    public boolean delete(String empid) {
        try {
            repository.deleteById(empid);
            redisTemplate.delete(CACHE_PREFIX + empid);
            return true;
        } catch (EmptyResultDataAccessException ex) {
            return false;
        }
    }
}

