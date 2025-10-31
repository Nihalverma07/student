package com.StudentPortal.Student.controller;

import com.StudentPortal.Student.Entity.ExamResult;
import com.StudentPortal.Student.service.ExamResultService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/exam-results")
public class ExamResultController {
    private final ExamResultService examResultService;

    public ExamResultController(ExamResultService examResultService) {
        this.examResultService = examResultService;
    }

    @GetMapping
    public List<ExamResult> getAllExamResults() {
        return examResultService.getAllExamResults();
    }

    @GetMapping("/{id}")
    public ExamResult getExamResultById(@PathVariable String id) {
        return examResultService.getExamResultById(id);
    }

    @PostMapping
    public void addExamResult(@RequestBody ExamResult result) {
        examResultService.addExamResult(result);
    }

    @PutMapping("/{id}")
    public void updateExamResult(@PathVariable String id, @RequestBody ExamResult result) {
        examResultService.updateExamResult(id, result);
    }

    @DeleteMapping("/{id}")
    public void deleteExamResult(@PathVariable String id) {
        examResultService.deleteExamResult(id);
    }
}
