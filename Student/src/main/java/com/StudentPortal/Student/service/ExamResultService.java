package com.StudentPortal.Student.service;

import com.StudentPortal.Student.Entity.ExamResult;
import java.util.List;

public interface ExamResultService {
    void addExamResult(ExamResult result);
    ExamResult getExamResultById(String id);
    List<ExamResult> getAllExamResults();
    void updateExamResult(String id, ExamResult result);
    void deleteExamResult(String id);
}
