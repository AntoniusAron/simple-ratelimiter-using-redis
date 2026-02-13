package com.exercise.redis.service;

import com.exercise.redis.entity.EmployeeData;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;
import org.springframework.util.Assert;

import java.time.Duration;

/**
 * @author VM-frescent
 * @version 1.0
 * @since 13/02/2026
 */
@Service
@RequiredArgsConstructor
@Slf4j
public class RateLimiterServiceImpl implements RateLimiterService{
    private final StringRedisTemplate stringRedisTemplate;

    public static final Duration EXPIRE_TIME = Duration.ofSeconds(30);
    public static final Long MAX_REQUEST = 3L;

    @Override
    public boolean isAllowed(String key) {
        Long increment = stringRedisTemplate.opsForValue().increment(key);
        Assert.notNull(increment, "Increment value must not be null");
        if(increment == 1L)
            stringRedisTemplate.expire(key, EXPIRE_TIME);

        return increment <= MAX_REQUEST;
    }
}
