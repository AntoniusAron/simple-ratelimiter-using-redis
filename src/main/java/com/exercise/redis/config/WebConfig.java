package com.exercise.redis.config;

import com.exercise.redis.interceptor.RateLimiterInterceptor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

/**
 * @author VM-frescent
 * @version 1.0
 * @since 10/02/2026
 */
@Configuration
public class WebConfig implements WebMvcConfigurer {

    @Autowired
    private RateLimiterInterceptor rateLimiterInterceptor;

    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        // Daftarkan interceptor untuk SEMUA path yang diawali /api/
        registry.addInterceptor(rateLimiterInterceptor).addPathPatterns("/api/**");
    }
}
