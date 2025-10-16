package com.example.studentsservice.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;

@Table("students")
public record Student(
        @Id Long id,
        String name,
        String email,
        String phone
) {}

