package com.jiayuan.study_warning.mapper;

import com.jiayuan.study_warning.entity.Score;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface ScoreMapper {

    /** 某个学生的全部成绩 */
    List<Score> selectByStudentId(Long studentId);

    /** 所有不及格记录（联表带出学生姓名） */
    List<Score> selectFailed();

    /** 新增一条成绩 */
    int insert(Score score);

    /** 某个学生挂了几门 */
    int countFailedByStudentId(Long studentId);
}
