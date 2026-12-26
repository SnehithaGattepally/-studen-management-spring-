package com.training.student.repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import com.training.student.model.Student;

public class InMemoryStudentRepository
        implements StudentRepository {

    private List<Student> students = new ArrayList<>();

    @Override
    public Student save(Student student) {

        students.add(student);

        return student;
    }

    @Override
    public List<Student> findAll() {

        return new ArrayList<>(students);
    }

    @Override
    public Optional<Student> findById(int id) {

        return students.stream()
                .filter(student -> student.getId() == id)
                .findFirst();
    }

    @Override
    public boolean update(Student updatedStudent) {

        for (int i = 0; i < students.size(); i++) {

            if (students.get(i).getId()
                    == updatedStudent.getId()) {

                students.set(i, updatedStudent);

                return true;
            }
        }

        return false;
    }

    @Override
    public boolean deleteById(int id) {

        return students.removeIf(
                student -> student.getId() == id
        );
    }
}