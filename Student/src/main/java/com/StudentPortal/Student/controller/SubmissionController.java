package com.StudentPortal.Student.controller;

import com.StudentPortal.Student.Entity.Submission;
import com.StudentPortal.Student.service.SubmissionService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/submissions")
public class SubmissionController {
    private final SubmissionService submissionService;

    public SubmissionController(SubmissionService submissionService) {
        this.submissionService = submissionService;
    }

    @GetMapping
    public List<Submission> getAllSubmissions() {
        return submissionService.getAllSubmissions();
    }

    @GetMapping("/{id}")
    public Submission getSubmissionById(@PathVariable String id) {
        return submissionService.getSubmissionById(id);
    }

    @PostMapping
    public void addSubmission(@RequestBody Submission submission) {
        submissionService.addSubmission(submission);
    }

    @PutMapping("/{id}")
    public void updateSubmission(@PathVariable String id, @RequestBody Submission submission) {
        submissionService.updateSubmission(id, submission);
    }

    @DeleteMapping("/{id}")
    public void deleteSubmission(@PathVariable String id) {
        submissionService.deleteSubmission(id);
    }
}
