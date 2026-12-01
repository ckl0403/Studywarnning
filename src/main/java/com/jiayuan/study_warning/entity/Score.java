package com.jiayuan.study_warning.entity;

import lombok.Data;

import java.math.BigDecimal;

/**
 * 成绩表 score
 * 注意：is_fail 在入库前由 Service 根据 score_value 是否小于 60 计算好，
 *      不要把业务判断塞进 SQL 里，方便以后改及格线（比如改成 50 分及格）。
 */
@Data
public class Score {
    private Long id;
    private Long studentId;
    private String courseName;
    private Integer credit;
    private BigDecimal scoreValue;
    private String semester;
    private Boolean isFail;

    /** 联表查询带出来的学生姓名，不对应 score 表的列 */
    private String studentName;
}
