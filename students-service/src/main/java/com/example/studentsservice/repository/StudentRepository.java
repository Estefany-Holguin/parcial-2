package com.example.studentsservice.repository;

import com.example.studentsservice.model.Student;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface StudentRepository extends ReactiveCrudRepository<Student, Long> {
    // puedes añadir consultas reactivas personalizadas si lo deseas
}
