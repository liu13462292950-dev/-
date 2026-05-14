package com.example.studentmanager.controller;

import com.example.studentmanager.mapper.ClassesMapper;
import com.example.studentmanager.pojo.Classes;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/class")
public class ClassController {

    @Autowired
    private ClassesMapper classesMapper;

    @GetMapping("/list")
    public List<Classes> list() {
        return classesMapper.findAll();
    }

    @GetMapping("/{id}")
    public Classes getById(@PathVariable Integer id) {
        return classesMapper.findById(id);
    }

    @GetMapping("/listWithCount")
    public List<Classes> listWithCount() {
        return classesMapper.findAllWithCount();
    }

    @PostMapping("/add")
    public String add(@RequestBody Classes classes) {
        return classesMapper.addClasses(classes) > 0 ? "新增成功" : "新增失败";
    }

    @PutMapping("/update/{id}")
    public String update(@PathVariable Integer id, @RequestBody Classes classes) {
        classes.setCid(id);
        return classesMapper.updateClasses(classes) > 0 ? "修改成功" : "修改失败";
    }

    @PostMapping("/delete/{id}")
    public String delete(@PathVariable Integer id) {
        return classesMapper.deleteClasses(id) > 0 ? "删除成功" : "删除失败";
    }
}
