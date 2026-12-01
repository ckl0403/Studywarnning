package com.jiayuan.study_warning.mapper;

import com.jiayuan.study_warning.entity.Student;
import org.apache.ibatis.annotations.Mapper;
import java.util.List;

@Mapper
public interface StudentMapper {
    List<Student> selectAll();
    Student selectById(Long id);
    int insert(Student student);
    int update(Student student);
    int deleteById(Long id);
    Student findByStudentNo(String studentNo);
}