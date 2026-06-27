package com.student.studentapi;

import java.util.ArrayList;
import java.util.List;

import org.springframework.web.bind.annotation.*;

@RestController
public class StudentController {

    List<Student> students = new ArrayList<>();

    public StudentController() {
        students.add(new Student(1, "Preeti", "Java"));
        students.add(new Student(2, "Rahul", "Python"));
        students.add(new Student(3, "Anjali", "Web Development"));
    }

    @GetMapping("/student")
    public Student getStudent() {
        return students.get(0);
    }

    @GetMapping("/students")
    public List<Student> getAllStudents() {
        return students;
    }

    @GetMapping("/students/{id}")
    public Student getStudentById(@PathVariable int id) {

        for (Student student : students) {
            if (student.getId() == id) {
                return student;
            }
        }

        return null;
    }

    @PostMapping("/students")
    public Student addStudent(@RequestBody Student student) {

        students.add(student);

        return student;
    }
@PutMapping("/students/{id}")
public Student updateStudent(@PathVariable int id, @RequestBody Student updatedStudent) {

    for (Student student : students) {
        if (student.getId() == id) {
            student.setName(updatedStudent.getName());
            student.setCourse(updatedStudent.getCourse());
            return student;
        }
    }

    return null;
}
@DeleteMapping("/students/{id}")
public String deleteStudent(@PathVariable int id) {

    for (Student student : students) {
        if (student.getId() == id) {
            students.remove(student);
            return "Student deleted successfully!";
        }
    }

    return "Student not found!";
}
}