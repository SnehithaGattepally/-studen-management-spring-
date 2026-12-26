package com.training.student;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.training.student.config.AppConfig;
import com.training.student.model.Student;
import com.training.student.service.StudentService;

public class Main {

    public static void main(String[] args) {

        // Start Spring IoC Container
        AnnotationConfigApplicationContext context =
                new AnnotationConfigApplicationContext(
                        AppConfig.class
                );

        // Get Service Bean
        StudentService service =
                context.getBean(StudentService.class);

        System.out.println(
                "===== STUDENT MANAGEMENT SYSTEM ====="
        );

        // CREATE
        System.out.println("\n===== ADD STUDENTS =====");

        service.addStudent(
                new Student(1, "Rahul",
                        "rahul@gmail.com", "Java", 22)
        );

        service.addStudent(
                new Student(2, "Priya",
                        "priya@gmail.com", "Python", 21)
        );

        service.addStudent(
                new Student(3, "Arun",
                        "arun@gmail.com", "Angular", 23)
        );

        System.out.println("3 Students added successfully!");

        // READ ALL
        System.out.println("\n===== ALL STUDENTS =====");

        service.getAllStudents().forEach(System.out::println);

        // SEARCH EXISTING STUDENT
        System.out.println("\n===== SEARCH STUDENT =====");

        service.getStudentById(2).ifPresentOrElse(
                System.out::println,
                () -> System.out.println("Student not found!")
        );

        // SEARCH NON-EXISTING STUDENT
        System.out.println("\n===== SEARCH MISSING STUDENT =====");

        service.getStudentById(10).ifPresentOrElse(
                System.out::println,
                () -> System.out.println("Student not found!")
        );

        // UPDATE
        System.out.println("\n===== UPDATE STUDENT =====");

        Student updatedStudent =
                new Student(
                        2,
                        "Priya Sharma",
                        "priya@gmail.com",
                        "Java Full Stack",
                        22
                );

        if (service.updateStudent(updatedStudent)) {

            System.out.println("Student updated successfully!");

        } else {

            System.out.println("Student not found!");
        }

        // UPDATE MISSING STUDENT
        System.out.println("\n===== UPDATE MISSING STUDENT =====");

        Student missingStudent =
                new Student(
                        10,
                        "Kiran",
                        "kiran@gmail.com",
                        "Python",
                        23
                );

        if (service.updateStudent(missingStudent)) {

            System.out.println("Student updated successfully!");

        } else {

            System.out.println("Student not found!");
        }

        // DISPLAY AFTER UPDATE
        System.out.println("\n===== STUDENTS AFTER UPDATE =====");

        service.getAllStudents().forEach(System.out::println);

        // DELETE
        System.out.println("\n===== DELETE STUDENT =====");

        if (service.deleteStudent(3)) {

            System.out.println("Student deleted successfully!");

        } else {

            System.out.println("Student not found!");
        }

        // DELETE MISSING STUDENT
        System.out.println("\n===== DELETE MISSING STUDENT =====");

        if (service.deleteStudent(10)) {

            System.out.println("Student deleted successfully!");

        } else {

            System.out.println("Student not found!");
        }

        // DISPLAY AFTER DELETE
        System.out.println("\n===== STUDENTS AFTER DELETE =====");

        service.getAllStudents().forEach(System.out::println);

        // VALIDATION TEST
        System.out.println("\n===== VALIDATION TEST =====");

        try {

            service.addStudent(
                    new Student(
                            4,
                            "",
                            "invalidemail",
                            "Java",
                            20
                    )
            );

        } catch (IllegalArgumentException e) {

            System.out.println(
                    "Validation Error: " + e.getMessage()
            );
        }

        // DUPLICATE ID TEST
        System.out.println("\n===== DUPLICATE ID TEST =====");

        try {

            service.addStudent(
                    new Student(
                            1,
                            "Ravi",
                            "ravi@gmail.com",
                            "Java",
                            22
                    )
            );

        } catch (IllegalArgumentException e) {

            System.out.println(
                    "Validation Error: " + e.getMessage()
            );
        }

        // Close Spring Container
        context.close();

        System.out.println("\nSpring Container Closed!");
    }
}