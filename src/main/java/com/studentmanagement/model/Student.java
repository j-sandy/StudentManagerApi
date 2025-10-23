package com.studentmanagement.model;

public class Student {
    private String id;
    private String name;
    private int age;
    private String studentClass;
    private String section;

    public Student() {
    }

    public Student(String id, String name, int age, String studentClass, String section) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.studentClass = studentClass;
        this.section = section;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getStudentClass() {
        return studentClass;
    }

    public void setStudentClass(String studentClass) {
        this.studentClass = studentClass;
    }

    public String getSection() {
        return section;
    }

    public void setSection(String section) {
        this.section = section;
    }

    @Override
    public String toString() {
        return "Student{" +
                "id='" + id + '\'' +
                ", name='" + name + '\'' +
                ", age=" + age +
                ", studentClass='" + studentClass + '\'' +
                ", section='" + section + '\'' +
                '}';
    }
}
