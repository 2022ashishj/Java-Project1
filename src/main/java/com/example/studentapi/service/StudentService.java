package com.example.studentapi.service;

import com.example.studentapi.dto.StudentRequest;
import com.example.studentapi.exception.StudentNotFoundException;
import com.example.studentapi.model.Student;
import com.example.studentapi.repository.StudentRepository;
import java.util.List;
import org.springframework.stereotype.Service;

/** SERVICE: the application's rules. It knows nothing about HTTP. */
@Service
public class StudentService {

    private final StudentRepository repository;

    // Dependency injection: Spring creates the repository and passes it in.
    public StudentService(StudentRepository repository) {
        this.repository = repository;
    }

    public List<Student> findAll() {
        return repository.findAll();
    }

    public Student findById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new StudentNotFoundException(id));
    }

    public Student create(StudentRequest request) {
        return repository.save(
                new Student(request.name(), request.email(), request.course()));
    }

    public Student update(Long id, StudentRequest request) {
        Student student = findById(id);
        student.setName(request.name());
        student.setEmail(request.email());
        student.setCourse(request.course());
        return repository.save(student);
    }

    public void delete(Long id) {
        repository.delete(findById(id));
    }
}
