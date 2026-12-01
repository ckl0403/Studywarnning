package com.jiayuan.study_warning.mapper;

import org.apache.ibatis.annotations.Mapper;

/**
 * 缺勤表 attendance：本阶段只用到「某个学生缺勤几次」，
 * 完整的增删改查等做到 attendance 模块时再补。
 */
@Mapper
public interface AttendanceMapper {

    int countByStudentId(Long studentId);
}
