package com.exercise.redis.service;

import com.exercise.redis.entity.EmployeeData;

/**
 * @author VM-frescent
 * @version 1.0
 * @since 13/02/2026
 */
public interface RateLimiterService {
    boolean isAllowed(String key);
}
