package com.StudentPortal.Student.service;

import com.StudentPortal.Student.Entity.ExamResult;
import org.springframework.stereotype.Service;
import java.util.*;

@Service
public class ExamResultServiceImpl implements ExamResultService {
    private final Map<String, ExamResult> results = new HashMap<>();

    @Override
    public void addExamResult(ExamResult result) {
        results.put(result.getExamId(), result);
    }

    @Override
    public ExamResult getExamResultById(String id) {
        return results.get(id);
    }

    @Override
    public List<ExamResult> getAllExamResults() {
        return new ArrayList<>(results.values());
    }

    @Override
    public void updateExamResult(String id, ExamResult result) {
        results.put(id, result);
    }

    @Override
    public void deleteExamResult(String id) {
        results.remove(id);
    }
}
