package com.jiayuan.study_warning.controller;

import com.jiayuan.study_warning.entity.WarningRecord;
import com.jiayuan.study_warning.service.WarningService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/warnings")
public class WarningController {

    private final WarningService warningService;

    public WarningController(WarningService warningService) {
        this.warningService = warningService;
    }

    /** 给单个学生生成预警：返回空数组表示「没到线」或「同等级预警已存在」 */
    @PostMapping("/generate/{studentId}")
    public List<WarningRecord> generateForStudent(@PathVariable Long studentId) {
        return warningService.generateForStudent(studentId);
    }

    /** 给全部学生批量生成，返回这次新增的预警 */
    @PostMapping("/generate")
    public List<WarningRecord> generateAll() {
        return warningService.generateAll();
    }

    /** 全部预警，最新的在前 */
    @GetMapping
    public List<WarningRecord> list() {
        return warningService.listAll();
    }

    /** 某个学生的预警历史 */
    @GetMapping("/student/{studentId}")
    public List<WarningRecord> listByStudent(@PathVariable Long studentId) {
        return warningService.listByStudentId(studentId);
    }

    @GetMapping("/{id}")
    public WarningRecord detail(@PathVariable Long id) {
        return warningService.detail(id);
    }

    /** 学生 id 不存在时返回 400 而不是 500，方便前端/测试看出是参数问题 */
    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<Map<String, String>> handleIllegalArgument(IllegalArgumentException ex) {
        return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body(Map.of("message", ex.getMessage()));
    }
}
