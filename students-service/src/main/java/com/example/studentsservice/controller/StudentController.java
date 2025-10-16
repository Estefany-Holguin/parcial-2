package com.example.studentsservice.controller;

import com.example.studentsservice.model.Student;
import com.example.studentsservice.service.StudentService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
        import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/students")
public class StudentController {
    private final StudentService service;

    public StudentController(StudentService service) {
        this.service = service;
    }

    @GetMapping
    public Flux<Student> all() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public Mono<ResponseEntity<Student>> getById(@PathVariable Long id) {
        return service.findById(id)
                .map(ResponseEntity::ok)
                .defaultIfEmpty(ResponseEntity.notFound().build());
    }

    @PostMapping
    public Mono<Student> create(@RequestBody Student s) {
        return service.create(s);
    }

    @PutMapping("/{id}")
    public Mono<ResponseEntity<Student>> update(@PathVariable Long id, @RequestBody Student s) {
        return service.update(id, s).map(ResponseEntity::ok)
                .defaultIfEmpty(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public Mono<ResponseEntity<Void>> delete(@PathVariable Long id) {
        return service.delete(id).thenReturn(ResponseEntity.noContent().build());
    }
}
