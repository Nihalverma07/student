package com.StudentPortal.Student.Entity;

import jakarta.persistence.*;

@Entity
@Table(name = "exam_results")
public class ExamResult {
    @Id
    private String examId;
    private String studentId;
    private int score;
    private String grade;

    public ExamResult() {}

    public ExamResult(String examId, String studentId, int score, String grade) {
        this.examId = examId;
        this.studentId = studentId;
        this.score = score;
        this.grade = grade;
    }

    public String getExamId() { return examId; }
    public void setExamId(String examId) { this.examId = examId; }
    public String getStudentId() { return studentId; }
    public void setStudentId(String studentId) { this.studentId = studentId; }
    public int getScore() { return score; }
    public void setScore(int score) { this.score = score; }
    public String getGrade() { return grade; }
    public void setGrade(String grade) { this.grade = grade; }
    public String getId() { return examId; }
}
