package com.exercise.redis.repo;

import com.exercise.redis.entity.EmployeeData;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.stream.LongStream;

/**
 * @author VM-frescent
 * @version 1.0
 * @since 05/02/2026
 */
public interface EmployeeRepo extends JpaRepository<EmployeeData, Long> {

}
