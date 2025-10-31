package com.StudentPortal.Student.controller;

import com.StudentPortal.Student.Entity.Exam;
import com.StudentPortal.Student.service.ExamService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/exams")
public class ExamController {
    private final ExamService examService;

    public ExamController(ExamService examService) {
        this.examService = examService;
    }

    @GetMapping
    public List<Exam> getAllExams() {
        return examService.getAllExams();
    }

    @GetMapping("/{id}")
    public Exam getExamById(@PathVariable String id) {
        return examService.getExamById(id);
    }

    @PostMapping
    public void addExam(@RequestBody Exam exam) {
        examService.addExam(exam);
    }

    @PutMapping("/{id}")
    public void updateExam(@PathVariable String id, @RequestBody Exam exam) {
        examService.updateExam(id, exam);
    }

    @DeleteMapping("/{id}")
    public void deleteExam(@PathVariable String id) {
        examService.deleteExam(id);
    }
}
