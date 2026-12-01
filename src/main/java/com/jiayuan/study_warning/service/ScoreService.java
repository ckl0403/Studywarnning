package com.jiayuan.study_warning.service;

import com.jiayuan.study_warning.entity.Score;
import com.jiayuan.study_warning.mapper.ScoreMapper;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

/**
 * 成绩相关的业务逻辑。
 * 只有「一条 SQL 就能搞定」的方法才直接调 Mapper；
 * 需要判断、计算、组装的地方放在这里（Service 层），Controller 只负责收参数、返回结果。
 */
@Service
public class ScoreService {

    /** 及格线：以后要改成 50 分或 60 分，只改这一处 */
    private static final BigDecimal PASS_LINE = new BigDecimal("60");

    private final ScoreMapper scoreMapper;

    public ScoreService(ScoreMapper scoreMapper) {
        this.scoreMapper = scoreMapper;
    }

    public List<Score> listByStudentId(Long studentId) {
        return scoreMapper.selectByStudentId(studentId);
    }

    public List<Score> listFailed() {
        return scoreMapper.selectFailed();
    }

    /**
     * 新增成绩：is_fail 由这里算好再入库，不让前端传，
     * 避免「传了 30 分但 is_fail=false」这种脏数据。
     */
    public Score add(Score score) {
        boolean fail = score.getScoreValue() != null
                && score.getScoreValue().compareTo(PASS_LINE) < 0;
        score.setIsFail(fail);
        scoreMapper.insert(score);
        return score;
    }
}
