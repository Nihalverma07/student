package com.StudentPortal.Student.service;

import com.StudentPortal.Student.Entity.Task;
import com.StudentPortal.Student.Entity.Submission;
import java.util.List;

public interface TaskService {
    void assignTask(Task task);
    List<Task> getTasksForStudent(String studentId);
    void submitTask(Submission submission);
    List<Submission> getSubmissionsForTask(String taskId);
    void addTask(Task task);
    Task getTaskById(String id);
    List<Task> getAllTasks();
    void updateTask(String id, Task task);
    void deleteTask(String id);
}
