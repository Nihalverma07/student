package com.StudentPortal.Student.service;

import com.StudentPortal.Student.Entity.Submission;
import java.util.List;

public interface SubmissionService {
    void addSubmission(Submission submission);
    Submission getSubmissionById(String id);
    List<Submission> getAllSubmissions();
    void updateSubmission(String id, Submission submission);
    void deleteSubmission(String id);
}
