package com.example.studentmanager.service.impl;

import com.example.studentmanager.mapper.StudentMapper;
import com.example.studentmanager.pojo.Student;
import com.example.studentmanager.service.StudentService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
public class StudentServiceImpl implements StudentService {

    private final StudentMapper studentMapper;

    public StudentServiceImpl(StudentMapper studentMapper) {
        this.studentMapper = studentMapper;
    }

    @Override
    public List<Student> listAllWithClass() {
        return studentMapper.listAllWithClass();
    }

    @Override
    public List<Student> searchByName(String sname) {
        return studentMapper.searchByName("%"+sname+"%");
    }

    @Override
    public Student getById(Integer id) {
        return studentMapper.getById(id);
    }

    @Override
    @Transactional
    public void addStudent(Student student) {
        studentMapper.addStudent(student);
    }

    @Override
    @Transactional
    public void updateStudent(Student student) {
        studentMapper.updateStudent(student);
    }

    @Override
    @Transactional
    public void deleteStudent(Integer id) {
        studentMapper.deleteStudent(id);
    }
}