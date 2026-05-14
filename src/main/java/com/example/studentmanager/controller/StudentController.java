package com.example.studentmanager.controller;

import com.example.studentmanager.pojo.Student;
import com.example.studentmanager.service.StudentService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/student")
public class StudentController {

    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @GetMapping("/listWithClass")
    public List<Student> listAll() {
        return studentService.listAllWithClass();
    }

    @GetMapping("/search")
    public List<Student> searchByName(@RequestParam("sname") String sname) {
        return studentService.searchByName(sname);
    }

    @GetMapping("/get/{id}")
    public Student getById(@PathVariable("id") Integer id) {
        return studentService.getById(id);
    }

    @PostMapping("/add")
    public String add(@RequestBody Student student) {
        studentService.addStudent(student);
        return "success";
    }

    @PutMapping("/update/{id}")
    public String update(@PathVariable("id") Integer id, @RequestBody Student student) {
        student.setSid(id);
        studentService.updateStudent(student);
        return "success";
    }

    @PostMapping("/delete/{id}")
    public String delete(@PathVariable("id") Integer id) {
        studentService.deleteStudent(id);
        return "success";
    }
}
