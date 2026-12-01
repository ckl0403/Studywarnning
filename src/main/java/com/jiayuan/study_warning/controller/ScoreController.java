package com.jiayuan.study_warning.controller;

import com.jiayuan.study_warning.entity.Score;
import com.jiayuan.study_warning.service.ScoreService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/scores")
public class ScoreController {

    private final ScoreService scoreService;

    public ScoreController(ScoreService scoreService) {
        this.scoreService = scoreService;
    }

    /** 某个学生的全部成绩 */
    @GetMapping("/student/{studentId}")
    public List<Score> listByStudent(@PathVariable Long studentId) {
        return scoreService.listByStudentId(studentId);
    }

    /** 全部不及格记录（带学生姓名），预警页面上「谁挂了几门」就用这个接口 */
    @GetMapping("/failed")
    public List<Score> failed() {
        return scoreService.listFailed();
    }

    /** 新增成绩：is_fail 不用传，Service 会按分数算好 */
    @PostMapping
    public Score add(@RequestBody Score score) {
        return scoreService.add(score);
    }
}
