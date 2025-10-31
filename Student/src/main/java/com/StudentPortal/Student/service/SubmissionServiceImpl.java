package com.StudentPortal.Student.service;

import com.StudentPortal.Student.Entity.Submission;
import org.springframework.stereotype.Service;
import java.util.*;

@Service
public class SubmissionServiceImpl implements SubmissionService {
    private final Map<String, Submission> submissions = new HashMap<>();

    @Override
    public void addSubmission(Submission submission) {
        submissions.put(submission.getId(), submission);
    }

    @Override
    public Submission getSubmissionById(String id) {
        return submissions.get(id);
    }

    @Override
    public List<Submission> getAllSubmissions() {
        return new ArrayList<>(submissions.values());
    }

    @Override
    public void updateSubmission(String id, Submission submission) {
        submissions.put(id, submission);
    }

    @Override
    public void deleteSubmission(String id) {
        submissions.remove(id);
    }
}
