package com.jiayuan.study_warning.mapper;

import com.jiayuan.study_warning.entity.WarningRecord;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface WarningRecordMapper {

    List<WarningRecord> selectAll();

    WarningRecord selectById(Long id);

    List<WarningRecord> selectByStudentId(Long studentId);

    int insert(WarningRecord record);

    /** 该学生是否已有同等级、且还没解除的预警（用来防止每次点「生成」都重复插入） */
    int countPending(@Param("studentId") Long studentId, @Param("level") String level);
}
