package com.training.student.service;

import java.util.List;
import java.util.Optional;

import com.training.student.model.Student;
import com.training.student.repository.StudentRepository;

public class StudentService {

    private final StudentRepository repository;

    // Constructor Injection
    public StudentService(StudentRepository repository) {

        this.repository = repository;
    }

    // Add Student
    public Student addStudent(Student student) {

        validateStudent(student);

        if (repository.findById(student.getId()).isPresent()) {

            throw new IllegalArgumentException(
                    "Student ID already exists!"
            );
        }

        return repository.save(student);
    }

    // Display All Students
    public List<Student> getAllStudents() {

        return repository.findAll();
    }

    // Search Student
    public Optional<Student> getStudentById(int id) {

        return repository.findById(id);
    }

    // Update Student
    public boolean updateStudent(Student student) {

        validateStudent(student);

        if (!repository.findById(student.getId()).isPresent()) {

            return false;
        }

        return repository.update(student);
    }

    // Delete Student
    public boolean deleteStudent(int id) {

        return repository.deleteById(id);
    }

    // Validate Student Details
    private void validateStudent(Student student) {

        if (student == null) {

            throw new IllegalArgumentException(
                    "Student cannot be null!"
            );
        }

        if (student.getId() <= 0) {

            throw new IllegalArgumentException(
                    "ID must be positive!"
            );
        }

        if (student.getFullName() == null ||
                student.getFullName().trim().isEmpty()) {

            throw new IllegalArgumentException(
                    "Name cannot be empty!"
            );
        }

        if (student.getEmail() == null ||
                !student.getEmail().matches(
                        "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$")) {

            throw new IllegalArgumentException(
                    "Invalid email!"
            );
        }

        if (student.getCourse() == null ||
                student.getCourse().trim().isEmpty()) {

            throw new IllegalArgumentException(
                    "Course cannot be empty!"
            );
        }

        if (student.getAge() <= 0) {

            throw new IllegalArgumentException(
                    "Age must be positive!"
            );
        }
    }
}