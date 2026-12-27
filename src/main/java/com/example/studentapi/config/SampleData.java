package com.example.studentapi.config;

import com.example.studentapi.model.Student;
import com.example.studentapi.repository.StudentRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

/** Runs once at startup, so there is something to look at. */
@Component
public class SampleData implements CommandLineRunner {

    private final StudentRepository repository;

    public SampleData(StudentRepository repository) {
        this.repository = repository;
    }

    @Override
    public void run(String... args) {
        repository.save(new Student("Asha", "asha@example.com", "Java"));
        repository.save(new Student("Ravi", "ravi@example.com", "Spring Boot"));
    }
}
