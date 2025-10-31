package com.StudentPortal.Student.Entity;

import jakarta.persistence.*;

@Entity
@Table(name = "submissions")
public class Submission {
    @Id
    private String taskId;
    private String studentId;
    private String filePath;
    private String status;
    private String feedback;
    private Integer grade;

    public Submission() {}

    public Submission(String taskId, String studentId, String filePath) {
        this.taskId = taskId;
        this.studentId = studentId;
        this.filePath = filePath;
        this.status = "Submitted";
    }

    public String getTaskId() { return taskId; }
    public void setTaskId(String taskId) { this.taskId = taskId; }
    public String getStudentId() { return studentId; }
    public void setStudentId(String studentId) { this.studentId = studentId; }
    public String getFilePath() { return filePath; }
    public void setFilePath(String filePath) { this.filePath = filePath; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public String getFeedback() { return feedback; }
    public void setFeedback(String feedback) { this.feedback = feedback; }
    public Integer getGrade() { return grade; }
    public void setGrade(Integer grade) { this.grade = grade; }
    public String getId() { return taskId; }
}
