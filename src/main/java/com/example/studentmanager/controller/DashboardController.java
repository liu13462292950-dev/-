package com.example.studentmanager.controller;

import com.example.studentmanager.mapper.ClassesMapper;
import com.example.studentmanager.mapper.StudentMapper;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/dashboard")
public class DashboardController {

    private final StudentMapper studentMapper;
    private final ClassesMapper classesMapper;

    public DashboardController(StudentMapper studentMapper, ClassesMapper classesMapper) {
        this.studentMapper = studentMapper;
        this.classesMapper = classesMapper;
    }

    @GetMapping("/stats")
    public Map<String, Object> stats() {
        Map<String, Object> result = new LinkedHashMap<>();
        result.put("totalStudents", studentMapper.countAll());
        result.put("totalClasses", classesMapper.findAll().size());
        result.put("maleCount", studentMapper.countMale());
        result.put("femaleCount", studentMapper.countFemale());
        Double avg = studentMapper.avgAge();
        result.put("avgAge", avg != null ? Math.round(avg * 10.0) / 10.0 : 0);
        result.put("classList", classesMapper.findAllWithCount());
        return result;
    }
}
