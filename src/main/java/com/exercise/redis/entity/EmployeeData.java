package com.exercise.redis.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.*;

import java.io.Serializable;

/**
 * @author VM-frescent
 * @version 1.0
 * @since 05/02/2026
 */
@Entity
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class EmployeeData implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long employeeId;
    private String name;
    private Integer age;
}
