package com.exercise.redis;

import com.exercise.redis.entity.EmployeeData;
import com.exercise.redis.service.EmployeeService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.CacheManager;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.context.annotation.Bean;
import org.springframework.data.redis.cache.RedisCacheConfiguration;
import org.springframework.data.redis.cache.RedisCacheManager;
import org.springframework.data.redis.connection.RedisConnectionFactory;

import java.time.Duration;

@SpringBootApplication
@EnableCaching
public class RedisApplication {

	public static void main(String[] args) {
		SpringApplication.run(RedisApplication.class, args);
	}

	@Bean
	CommandLineRunner run(EmployeeService employeeService) {
		return args -> {
			EmployeeData john = new EmployeeData(null, "John", 27);
			EmployeeData bill = new EmployeeData(null, "Bill", 32);
			EmployeeData susan = new EmployeeData(null, "Susan", 31);
			EmployeeData clara = new EmployeeData(null, "Clara", 26);


			employeeService.save(john);
			employeeService.save(bill);
			employeeService.save(susan);
			employeeService.save(clara);
		};
	}

	@Bean
	public CacheManager cacheManager(RedisConnectionFactory connectionFactory) {
		RedisCacheConfiguration config = RedisCacheConfiguration.defaultCacheConfig()
				.entryTtl(Duration.ofMinutes(5)); // 5 minutes data kept in Redis

		return RedisCacheManager.builder(connectionFactory)
				.cacheDefaults(config)
				.withCacheConfiguration("rate-limit-buckets",
						RedisCacheConfiguration.defaultCacheConfig().entryTtl(Duration.ofMinutes(1)))
				.build();
	}

}
