package com.exercise.redis.service;

import com.exercise.redis.entity.EmployeeData;
import com.exercise.redis.repo.EmployeeRepo;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * @author VM-frescent
 * @version 1.0
 * @since 05/02/2026
 */
@Service
@RequiredArgsConstructor
@Transactional
@Slf4j
public class EmployeeServiceImpl implements EmployeeService{
    private final EmployeeRepo employeeRepo;

    @Override
    public EmployeeData save(EmployeeData data) {
        return employeeRepo.save(data);
    }

    @Override
    public List<EmployeeData> getEmployees() {
        return employeeRepo.findAll();
    }

    @Override
    @Cacheable(value = "employee", key = "#id")
    public EmployeeData getEmployeeById(Long id) {
        try {
            // sleep 3 seconds to test redis cache
            Thread.sleep(3000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        return employeeRepo.findById(id).orElse(null);
    }
}
