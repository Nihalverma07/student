package com.StudentPortal.Student.service;

import com.StudentPortal.Student.Entity.Exam;
import com.StudentPortal.Student.Entity.ExamResult;
import java.util.List;

public interface ExamService {
    void createExam(Exam exam);
    List<Exam> getAvailableExams();
    void submitExamResult(ExamResult result);
    List<ExamResult> getResultsForStudent(String studentId);
    // CRUD
    void addExam(Exam exam);
    Exam getExamById(String id);
    List<Exam> getAllExams();
    void updateExam(String id, Exam exam);
    void deleteExam(String id);
}
