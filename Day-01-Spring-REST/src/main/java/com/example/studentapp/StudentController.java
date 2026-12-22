package com.example.studentapp;

import java.util.ArrayList;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/students")
public class StudentController {

    // storing data in a list for now, database comes in the next lab
    private List<Student> students = new ArrayList<>();

    public StudentController() {
        students.add(new Student(1, "Sravya", "CSE", "sravya@gmail.com", 91));
        students.add(new Student(2, "Praneetha", "CSE", "pranee@gmail.com", 89));
    }

    @GetMapping
    public List<Student> getAll() {
        return students;
    }

    @GetMapping("/{id}")
    public ResponseEntity<Student> getById(@PathVariable int id) {
        Student s = find(id);
        if (s == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(s);
    }

    @PostMapping
    public ResponseEntity<Student> add(@RequestBody Student student) {
        if (find(student.getStudentId()) != null) {
            return ResponseEntity.status(HttpStatus.CONFLICT).build();
        }
        students.add(student);
        return ResponseEntity.status(HttpStatus.CREATED).body(student);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Student> update(@PathVariable int id, @RequestBody Student student) {
        Student s = find(id);
        if (s == null) {
            return ResponseEntity.notFound().build();
        }
        s.setStudentName(student.getStudentName());
        s.setDepartment(student.getDepartment());
        s.setEmail(student.getEmail());
        s.setMarks(student.getMarks());
        return ResponseEntity.ok(s);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(@PathVariable int id) {
        Student s = find(id);
        if (s == null) {
            return ResponseEntity.notFound().build();
        }
        students.remove(s);
        return ResponseEntity.ok("Student deleted");
    }

    private Student find(int id) {
        for (Student s : students) {
            if (s.getStudentId() == id) {
                return s;
            }
        }
        return null;
    }
}
