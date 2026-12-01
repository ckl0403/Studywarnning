package com.jiayuan.study_warning.entity;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class Student {
    private Long id;
    private String studentNo;
    private String name;
    private String grade;
    private String major;
    private String className;
    private LocalDateTime createTime;
}