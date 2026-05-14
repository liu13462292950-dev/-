package com.example.studentmanager.service;

import com.example.studentmanager.pojo.Student;
import java.util.List;

public interface StudentService {
    List<Student> listAllWithClass();
    List<Student> searchByName(String sname);
    Student getById(Integer id);
    void addStudent(Student student);
    void updateStudent(Student student);
    void deleteStudent(Integer id);
}