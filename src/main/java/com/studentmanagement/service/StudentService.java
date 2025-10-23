package com.studentmanagement.service;

import com.studentmanagement.model.Student;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Collectors;

@Service
public class StudentService {

    private final Map<String, Student> studentDatabase = new ConcurrentHashMap<>();
    private final AtomicInteger idCounter = new AtomicInteger(1);

    public Student createStudent(Student student) {
        String id = "STU" + String.format("%04d", idCounter.getAndIncrement());
        student.setId(id);
        studentDatabase.put(id, student);
        return student;
    }

    public List<Student> getStudentsByClass(String studentClass) {
        return studentDatabase.values().stream()
                .filter(student -> student.getStudentClass().equalsIgnoreCase(studentClass))
                .collect(Collectors.toList());
    }

    public List<Student> getStudentsByClassAndSection(String studentClass, String section) {
        return studentDatabase.values().stream()
                .filter(student -> student.getStudentClass().equalsIgnoreCase(studentClass) 
                        && student.getSection().equalsIgnoreCase(section))
                .collect(Collectors.toList());
    }

    public List<Student> updateStudentsByClassAndSection(String studentClass, String section, Student updatedStudent) {
        List<Student> updatedStudents = new ArrayList<>();
        
        for (Student student : studentDatabase.values()) {
            if (student.getStudentClass().equalsIgnoreCase(studentClass) 
                    && student.getSection().equalsIgnoreCase(section)) {
                if (updatedStudent.getName() != null) {
                    student.setName(updatedStudent.getName());
                }
                if (updatedStudent.getAge() > 0) {
                    student.setAge(updatedStudent.getAge());
                }
                if (updatedStudent.getStudentClass() != null) {
                    student.setStudentClass(updatedStudent.getStudentClass());
                }
                if (updatedStudent.getSection() != null) {
                    student.setSection(updatedStudent.getSection());
                }
                updatedStudents.add(student);
            }
        }
        
        return updatedStudents;
    }

    public boolean deleteStudentsByClassAndSection(String studentClass, String section) {
        List<String> idsToDelete = studentDatabase.values().stream()
                .filter(student -> student.getStudentClass().equalsIgnoreCase(studentClass) 
                        && student.getSection().equalsIgnoreCase(section))
                .map(Student::getId)
                .collect(Collectors.toList());
        
        idsToDelete.forEach(studentDatabase::remove);
        
        return !idsToDelete.isEmpty();
    }

    public List<Student> getAllStudents() {
        return new ArrayList<>(studentDatabase.values());
    }
}
