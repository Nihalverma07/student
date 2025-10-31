package com.StudentPortal.Student.service;

import com.StudentPortal.Student.Entity.Exam;
import com.StudentPortal.Student.Entity.ExamResult;
import org.springframework.stereotype.Service;
import java.util.*;

@Service
public class ExamServiceImpl implements ExamService {
    private final Map<String, Exam> exams = new HashMap<>();
    private final List<ExamResult> results = new ArrayList<>();

    @Override
    public void createExam(Exam exam) {
        exams.put(exam.getId(), exam);
    }

    @Override
    public List<Exam> getAvailableExams() {
        return new ArrayList<>(exams.values());
    }

    @Override
    public void submitExamResult(ExamResult result) {
        results.add(result);
    }

    @Override
    public List<ExamResult> getResultsForStudent(String studentId) {
        List<ExamResult> res = new ArrayList<>();
        for (ExamResult r : results) {
            if (r.getStudentId().equals(studentId)) res.add(r);
        }
        return res;
    }

    @Override
    public void addExam(Exam exam) {
        exams.put(exam.getId(), exam);
    }

    @Override
    public Exam getExamById(String id) {
        return exams.get(id);
    }

    @Override
    public List<Exam> getAllExams() {
        return new ArrayList<>(exams.values());
    }

    @Override
    public void updateExam(String id, Exam exam) {
        exams.put(id, exam);
    }

    @Override
    public void deleteExam(String id) {
        exams.remove(id);
    }
}
