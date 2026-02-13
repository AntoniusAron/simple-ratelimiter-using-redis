package com.exercise.redis.service;

import com.exercise.redis.entity.EmployeeData;
import com.exercise.redis.repo.EmployeeRepo;

import java.util.List;

/**
 * @author VM-frescent
 * @version 1.0
 * @since 05/02/2026
 */
public interface EmployeeService {
    EmployeeData save(EmployeeData data);
    List<EmployeeData> getEmployees();
    EmployeeData getEmployeeById(Long id);
}
