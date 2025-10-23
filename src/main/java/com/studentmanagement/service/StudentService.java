package com.studentmanagement.service;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.studentmanagement.model.Student;
import jakarta.annotation.PostConstruct;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.io.File;
import java.io.IOException;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import java.util.stream.Collectors;

@Service
public class StudentService {

    private static final Logger logger = LoggerFactory.getLogger(StudentService.class);
    private static final String DATA_FILE_PATH = "students-data.json";

    private final Map<String, Student> studentDatabase = new ConcurrentHashMap<>();
    private final AtomicInteger idCounter = new AtomicInteger(1);
    private final ObjectMapper objectMapper = new ObjectMapper();
    private final ReadWriteLock fileLock = new ReentrantReadWriteLock();

    @PostConstruct
    public void init() {
        loadFromFile();
    }

    public Student createStudent(Student student) {
        String id = "STU" + String.format("%04d", idCounter.getAndIncrement());
        student.setId(id);
        studentDatabase.put(id, student);
        saveToFile();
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
        
        if (!updatedStudents.isEmpty()) {
            saveToFile();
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
        
        if (!idsToDelete.isEmpty()) {
            saveToFile();
        }
        
        return !idsToDelete.isEmpty();
    }

    public List<Student> getAllStudents() {
        return new ArrayList<>(studentDatabase.values());
    }

    private void saveToFile() {
        fileLock.writeLock().lock();
        try {
            File file = new File(DATA_FILE_PATH);
            List<Student> students = new ArrayList<>(studentDatabase.values());
            objectMapper.writerWithDefaultPrettyPrinter().writeValue(file, students);
            logger.info("Student data saved to file: {}", DATA_FILE_PATH);
        } catch (IOException e) {
            logger.error("Error saving student data to file: {}", e.getMessage(), e);
        } finally {
            fileLock.writeLock().unlock();
        }
    }

    private void loadFromFile() {
        fileLock.writeLock().lock();
        try {
            File file = new File(DATA_FILE_PATH);
            if (file.exists()) {
                List<Student> students = objectMapper.readValue(file, new TypeReference<List<Student>>() {});
                studentDatabase.clear();
                
                int maxId = 0;
                for (Student student : students) {
                    studentDatabase.put(student.getId(), student);
                    
                    String idStr = student.getId().replace("STU", "");
                    int currentId = Integer.parseInt(idStr);
                    if (currentId > maxId) {
                        maxId = currentId;
                    }
                }
                
                idCounter.set(maxId + 1);
                logger.info("Loaded {} students from file: {}", students.size(), DATA_FILE_PATH);
            } else {
                logger.info("No existing data file found. Starting with empty database.");
            }
        } catch (IOException e) {
            logger.error("Error loading student data from file: {}", e.getMessage(), e);
        } finally {
            fileLock.writeLock().unlock();
        }
    }
}
