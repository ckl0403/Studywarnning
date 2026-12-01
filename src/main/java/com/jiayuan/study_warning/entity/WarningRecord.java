package com.jiayuan.study_warning.entity;

import lombok.Data;

import java.time.LocalDateTime;

/**
 * 预警记录表 warning_record
 */
@Data
public class WarningRecord {
    private Long id;
    private Long studentId;

    /** 红色预警 / 黄色预警 */
    private String level;

    /** 触发原因，例如「不及格 2 门：高等数学、C 语言程序设计」 */
    private String reason;

    /** 处理建议 */
    private String suggestion;

    /** 待跟进 / 处理中 / 已解除 */
    private String status;

    private LocalDateTime createTime;

    /** 联表查询带出来的学生姓名，不对应 warning_record 表的列 */
    private String studentName;
}
