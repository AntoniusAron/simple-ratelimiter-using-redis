package com.exercise.redis.controller;

import com.exercise.redis.entity.EmployeeData;
import com.exercise.redis.service.EmployeeService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

/**
 * @author VM-frescent
 * @version 1.0
 * @since 05/02/2026
 */
@RestController
@RequestMapping("/api/employee")
@RequiredArgsConstructor
public class EmployeeController {
    private final EmployeeService employeeService;

    @GetMapping("/getEmployees")
    public ResponseEntity<List<EmployeeData>> getEmployees() throws InterruptedException {
        return ResponseEntity.ok().body(employeeService.getEmployees());
    }

    @GetMapping("/getEmployee")
    public ResponseEntity<EmployeeData> getEmployee(
            @RequestParam("id") Long id,
            HttpServletRequest request,
            HttpServletResponse response
    ) throws InterruptedException {
        String clientIp = request.getRemoteAddr();

        response.addHeader("X-Client-IP", clientIp);
        return ResponseEntity.ok().body(employeeService.getEmployeeById(id));
    }

    @PostMapping("/save")
    public ResponseEntity<EmployeeData> saveEmployee(
            @RequestBody EmployeeData employeeData
    ) {
        EmployeeData savedData = employeeService.save(employeeData);
        URI uri = URI.create(ServletUriComponentsBuilder.fromCurrentContextPath().path("/api/employee/getEmployee?id={id}").buildAndExpand(savedData.getEmployeeId()).toUriString());
        return ResponseEntity.created(uri).body(savedData);
    }
}
