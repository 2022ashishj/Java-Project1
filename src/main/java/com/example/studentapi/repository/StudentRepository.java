package com.example.studentapi.repository;

import com.example.studentapi.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * REPOSITORY: talks to the database.
 * Spring writes the implementation for us: findAll, findById, save, delete...
 */
public interface StudentRepository extends JpaRepository<Student, Long> {
}
