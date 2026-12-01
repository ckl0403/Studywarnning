 package com.jiayuan.study_warning.controller;

import com.jiayuan.study_warning.entity.Student;
import com.jiayuan.study_warning.mapper.StudentMapper;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/students")
public class StudentController {

    private final StudentMapper studentMapper;

    public StudentController(StudentMapper studentMapper) {
        this.studentMapper = studentMapper;
    }

    @GetMapping
    public List<Student> list() {
        return studentMapper.selectAll();
    }

    @GetMapping("/{id}")
    public Student detail(@PathVariable Long id) {
        return studentMapper.selectById(id);
    }
    @GetMapping ("/findByStudentNo/{studentNo}")
    public Student findByStudentNo(@PathVariable String studentNo) {
        return studentMapper.findByStudentNo(studentNo);
    }

    @PostMapping
    public int add(@RequestBody Student student) {
        return studentMapper.insert(student);
    }

    @PutMapping
    public int edit(@RequestBody Student student) {
        return studentMapper.update(student);
    }

    @DeleteMapping("/{id}")
    public int del(@PathVariable Long id) {
        return studentMapper.deleteById(id);
    }
    
}