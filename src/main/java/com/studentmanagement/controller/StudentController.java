package com.studentmanagement.controller;

import com.studentmanagement.model.Student;
import com.studentmanagement.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/students")
public class StudentController {

    @Autowired
    private StudentService studentService;

    @PostMapping
    public ResponseEntity<Map<String, Object>> createStudent(@RequestBody Student student) {
        Map<String, Object> response = new HashMap<>();
        
        if (student.getName() == null || student.getName().trim().isEmpty()) {
            response.put("error", "Student name is required");
            return ResponseEntity.badRequest().body(response);
        }
        
        if (student.getStudentClass() == null || student.getStudentClass().trim().isEmpty()) {
            response.put("error", "Student class is required");
            return ResponseEntity.badRequest().body(response);
        }
        
        if (student.getSection() == null || student.getSection().trim().isEmpty()) {
            response.put("error", "Student section is required");
            return ResponseEntity.badRequest().body(response);
        }
        
        Student createdStudent = studentService.createStudent(student);
        response.put("message", "Student created successfully");
        response.put("student", createdStudent);
        
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping("/class/{className}")
    public ResponseEntity<Map<String, Object>> getStudentsByClass(@PathVariable String className) {
        Map<String, Object> response = new HashMap<>();
        List<Student> students = studentService.getStudentsByClass(className);
        
        response.put("class", className);
        response.put("count", students.size());
        response.put("students", students);
        
        return ResponseEntity.ok(response);
    }

    @GetMapping("/class/{className}/section/{section}")
    public ResponseEntity<Map<String, Object>> getStudentsByClassAndSection(
            @PathVariable String className, 
            @PathVariable String section) {
        Map<String, Object> response = new HashMap<>();
        List<Student> students = studentService.getStudentsByClassAndSection(className, section);
        
        response.put("class", className);
        response.put("section", section);
        response.put("count", students.size());
        response.put("students", students);
        
        return ResponseEntity.ok(response);
    }

    @PutMapping("/class/{className}/section/{section}")
    public ResponseEntity<Map<String, Object>> updateStudentsByClassAndSection(
            @PathVariable String className, 
            @PathVariable String section,
            @RequestBody Student updatedStudent) {
        Map<String, Object> response = new HashMap<>();
        List<Student> students = studentService.updateStudentsByClassAndSection(className, section, updatedStudent);
        
        if (students.isEmpty()) {
            response.put("error", "No students found for the given class and section");
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
        }
        
        response.put("message", "Students updated successfully");
        response.put("count", students.size());
        response.put("students", students);
        
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/class/{className}/section/{section}")
    public ResponseEntity<Map<String, Object>> deleteStudentsByClassAndSection(
            @PathVariable String className, 
            @PathVariable String section) {
        Map<String, Object> response = new HashMap<>();
        boolean deleted = studentService.deleteStudentsByClassAndSection(className, section);
        
        if (!deleted) {
            response.put("error", "No students found for the given class and section");
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
        }
        
        response.put("message", "Students deleted successfully");
        response.put("class", className);
        response.put("section", section);
        
        return ResponseEntity.ok(response);
    }

    @GetMapping
    public ResponseEntity<Map<String, Object>> getAllStudents() {
        Map<String, Object> response = new HashMap<>();
        List<Student> students = studentService.getAllStudents();
        
        response.put("count", students.size());
        response.put("students", students);
        
        return ResponseEntity.ok(response);
    }
}
