package com.StudentPortal.Student.service;

import com.StudentPortal.Student.Entity.Task;
import com.StudentPortal.Student.Entity.Submission;
import org.springframework.stereotype.Service;
import java.util.*;

@Service
public class TaskServiceImpl implements TaskService {
    private final Map<String, Task> tasks = new HashMap<>();
    private final List<Submission> submissions = new ArrayList<>();

    @Override
    public void assignTask(Task task) {
        tasks.put(task.getId(), task);
    }

    @Override
    public List<Task> getTasksForStudent(String studentId) {
        List<Task> result = new ArrayList<>();
        for (Task t : tasks.values()) {
            String assignedTo = t.getAssignedTo();
            if (assignedTo != null && (assignedTo.equals(studentId) || assignedTo.equals("ALL"))) {
                result.add(t);
            }
        }
        return result;
    }

    @Override
    public void submitTask(Submission submission) {
        submissions.add(submission);
    }

    @Override
    public List<Submission> getSubmissionsForTask(String taskId) {
        List<Submission> result = new ArrayList<>();
        for (Submission s : submissions) {
            if (s.getTaskId().equals(taskId)) result.add(s);
        }
        return result;
    }

    @Override
    public void addTask(Task task) {
        tasks.put(task.getId(), task);
    }

    @Override
    public Task getTaskById(String id) {
        return tasks.get(id);
    }

    @Override
    public List<Task> getAllTasks() {
        return new ArrayList<>(tasks.values());
    }

    @Override
    public void updateTask(String id, Task task) {
        tasks.put(id, task);
    }

    @Override
    public void deleteTask(String id) {
        tasks.remove(id);
    }
}
