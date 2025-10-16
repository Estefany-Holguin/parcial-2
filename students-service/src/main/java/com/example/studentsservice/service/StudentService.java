package com.example.studentsservice.service;

import com.example.studentsservice.model.Student;
import com.example.studentsservice.repository.StudentRepository;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Service
public class StudentService {
    private final StudentRepository repo;

    public StudentService(StudentRepository repo) {
        this.repo = repo;
    }

    public Flux<Student> findAll() {
        return repo.findAll();
    }

    public Mono<Student> findById(Long id) {
        return repo.findById(id);
    }

    public Mono<Student> create(Student student) {
        // ensure id null for auto-generation
        return repo.save(student);
    }

    public Mono<Student> update(Long id, Student student) {
        return repo.findById(id)
                .flatMap(existing -> {
                    Student updated = new Student(existing.id(), student.name(), student.email(), student.phone());
                    return repo.save(updated);
                });
    }

    public Mono<Void> delete(Long id) {
        return repo.deleteById(id);
    }
}
