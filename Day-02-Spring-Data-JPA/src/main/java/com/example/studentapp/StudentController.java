package com.example.studentapp;

import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/students")
public class StudentController {

    private final StudentRepository repo;

    public StudentController(StudentRepository repo) {
        this.repo = repo;
    }

    @GetMapping
    public List<Student> getAll() {
        return repo.findAll();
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
        repo.save(student);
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
        repo.save(s);
        return ResponseEntity.ok(s);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(@PathVariable int id) {
        Student s = find(id);
        if (s == null) {
            return ResponseEntity.notFound().build();
        }
        repo.deleteById(id);
        return ResponseEntity.ok("Student deleted");
    }

    @GetMapping("/department/{department}")
    public List<Student> byDepartment(@PathVariable String department) {
        return repo.findByDepartment(department);
    }

    @GetMapping("/name/{name}")
    public List<Student> byName(@PathVariable String name) {
        return repo.findByStudentName(name);
    }

    @GetMapping("/marks/{marks}")
    public List<Student> byMarks(@PathVariable int marks) {
        return repo.findByMarksGreaterThan(marks);
    }

    private Student find(int id) {
        return repo.findById(id).orElse(null);
    }
}
