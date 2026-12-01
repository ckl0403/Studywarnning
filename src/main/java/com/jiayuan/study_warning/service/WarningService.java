package com.jiayuan.study_warning.service;

import com.jiayuan.study_warning.entity.Score;
import com.jiayuan.study_warning.entity.Student;
import com.jiayuan.study_warning.entity.WarningRecord;
import com.jiayuan.study_warning.mapper.AttendanceMapper;
import com.jiayuan.study_warning.mapper.ScoreMapper;
import com.jiayuan.study_warning.mapper.StudentMapper;
import com.jiayuan.study_warning.mapper.WarningRecordMapper;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 学业预警的核心逻辑：读成绩/缺勤 → 判断等级 → 写 warning_record。
 *
 * 规则（可以先跟老师确认，改这里就行）：
 *   红色预警：不及格 ≥ 2 门
 *   黄色预警：不及格 = 1 门，或缺勤 ≥ 3 次
 *   其它情况：不生成预警
 *
 * 去重：同一个学生、同一等级，如果已经有「待跟进」的预警，就不再重复插入，
 *      否则每点一次「生成」就多一条，列表会很难看。
 */
@Service
public class WarningService {

    public static final String LEVEL_RED = "红色预警";
    public static final String LEVEL_YELLOW = "黄色预警";
    public static final String STATUS_PENDING = "待跟进";

    private static final int FAIL_COUNT_FOR_RED = 2;
    private static final int ABSENT_COUNT_FOR_YELLOW = 3;

    private final StudentMapper studentMapper;
    private final ScoreMapper scoreMapper;
    private final AttendanceMapper attendanceMapper;
    private final WarningRecordMapper warningRecordMapper;

    public WarningService(StudentMapper studentMapper,
                          ScoreMapper scoreMapper,
                          AttendanceMapper attendanceMapper,
                          WarningRecordMapper warningRecordMapper) {
        this.studentMapper = studentMapper;
        this.scoreMapper = scoreMapper;
        this.attendanceMapper = attendanceMapper;
        this.warningRecordMapper = warningRecordMapper;
    }

    /**
     * 给某个学生生成预警。
     * 返回 0 或 1 条：0 条表示「不满足条件」或「同等级预警已存在」，1 条表示新建成功。
     * 用 List 而不是返回 null，Controller 那边就不用判断空指针。
     */
    public List<WarningRecord> generateForStudent(Long studentId) {
        Student student = studentMapper.selectById(studentId);
        if (student == null) {
            throw new IllegalArgumentException("学生不存在：id=" + studentId);
        }

        List<Score> scores = scoreMapper.selectByStudentId(studentId);
        List<String> failedCourses = scores.stream()
                .filter(s -> Boolean.TRUE.equals(s.getIsFail()))
                .map(Score::getCourseName)
                .collect(Collectors.toList());
        int absentCount = attendanceMapper.countByStudentId(studentId);

        Trigger trigger = judge(failedCourses, absentCount);
        if (trigger == null) {
            return List.of();   // 成绩和缺勤都没到线，不需要预警
        }
        if (warningRecordMapper.countPending(studentId, trigger.level()) > 0) {
            return List.of();   // 已有同等级、未解除的预警，不重复生成
        }

        WarningRecord record = new WarningRecord();
        record.setStudentId(studentId);
        record.setLevel(trigger.level());
        record.setReason(trigger.reason());
        record.setSuggestion(trigger.suggestion());
        record.setStatus(STATUS_PENDING);
        warningRecordMapper.insert(record);

        WarningRecord saved = warningRecordMapper.selectById(record.getId());
        if (saved != null) {
            saved.setStudentName(student.getName());
        }
        return List.of(saved);
    }

    /** 给全部学生跑一遍规则，返回这次新生成的预警 */
    public List<WarningRecord> generateAll() {
        List<WarningRecord> created = new ArrayList<>();
        for (Student student : studentMapper.selectAll()) {
            created.addAll(generateForStudent(student.getId()));
        }
        return created;
    }

    public List<WarningRecord> listAll() {
        return warningRecordMapper.selectAll();
    }

    public List<WarningRecord> listByStudentId(Long studentId) {
        return warningRecordMapper.selectByStudentId(studentId);
    }

    public WarningRecord detail(Long id) {
        return warningRecordMapper.selectById(id);
    }

    /** 规则判断，返回 null 表示不需要预警 */
    private Trigger judge(List<String> failedCourses, int absentCount) {
        int failCount = failedCourses.size();

        if (failCount >= FAIL_COUNT_FOR_RED) {
            return new Trigger(
                    LEVEL_RED,
                    "不及格 " + failCount + " 门：" + String.join("、", failedCourses)
                            + (absentCount > 0 ? "；缺勤 " + absentCount + " 次" : ""),
                    "建议立即联系辅导员，安排补考或重修，并制定补课计划");
        }
        if (failCount == 1) {
            return new Trigger(
                    LEVEL_YELLOW,
                    "不及格 1 门：" + failedCourses.get(0)
                            + (absentCount > 0 ? "；缺勤 " + absentCount + " 次" : ""),
                    "建议关注该课程学习，参加答疑辅导");
        }
        if (absentCount >= ABSENT_COUNT_FOR_YELLOW) {
            return new Trigger(
                    LEVEL_YELLOW,
                    "缺勤 " + absentCount + " 次",
                    "建议联系班主任了解缺勤原因，避免影响平时成绩");
        }
        return null;
    }

    /** 规则判断的中间结果，只在本类内部用 */
    private record Trigger(String level, String reason, String suggestion) {
    }
}
