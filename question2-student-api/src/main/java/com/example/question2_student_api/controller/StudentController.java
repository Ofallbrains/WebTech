package com.example.question2_student_api.controller;

import com.example.question2_student_api.model.Student;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/students")
public class StudentController {

    private List<Student> students = new ArrayList<>();

    // Create 5 sample students
    public StudentController() {
        students.add(new Student(1L, "Alice", "Smith",
                "alice@example.com", "Computer Science", 3.8));
        students.add(new Student(2L, "Bob", "Johnson",
                "bob@example.com", "Information Technology", 3.2));
        students.add(new Student(3L, "Carol", "Williams",
                "carol@example.com", "Computer Science", 3.5));
        students.add(new Student(4L, "David", "Brown",
                "david@example.com", "Business", 2.9));
        students.add(new Student(5L, "Eve", "Davis",
                "eve@example.com", "Engineering", 3.9));
    }

    // GET /api/students - Get all students
    @GetMapping
    public List<Student> getAllStudents() {
        return students;
    }

    // GET /api/students/{studentId} - Get student by ID
    @GetMapping("/{studentId}")
    public Student getStudentById(@PathVariable Long studentId) {
        return students.stream()
                .filter(student -> student.getStudentId().equals(studentId))
                .findFirst()
                .orElse(null);
    }

    // GET /api/students/major/{major} - Get students by major
    @GetMapping("/major/{major}")
    public List<Student> getStudentsByMajor(@PathVariable String major) {
        return students.stream()
                .filter(student -> student.getMajor().equalsIgnoreCase(major))
                .collect(Collectors.toList());
    }

    // GET /api/students/filter?gpa={minGpa}
    @GetMapping("/filter")
    public List<Student> filterByGpa(@RequestParam Double gpa) {
        return students.stream()
                .filter(student -> student.getGpa() >= gpa)
                .collect(Collectors.toList());
    }

    // POST /api/students - Register new student
    @PostMapping
    public Student addStudent(@RequestBody Student student) {
        students.add(student);
        return student;
    }

    // PUT /api/students/{studentId} - Update student info
    @PutMapping("/{studentId}")
    public Student updateStudent(@PathVariable Long studentId,
                                 @RequestBody Student updatedStudent) {

        for (Student student : students) {
            if (student.getStudentId().equals(studentId)) {
                student.setFirstName(updatedStudent.getFirstName());
                student.setLastName(updatedStudent.getLastName());
                student.setEmail(updatedStudent.getEmail());
                student.setMajor(updatedStudent.getMajor());
                student.setGpa(updatedStudent.getGpa());
                return student;
            }
        }
        return null;
    }
}
