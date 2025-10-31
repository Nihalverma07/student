package com.StudentPortal.Student.controller;

import com.StudentPortal.Student.Entity.Task;
import com.StudentPortal.Student.Entity.Submission;
import com.StudentPortal.Student.service.TaskService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/tasks")
public class TaskController {
    private final TaskService taskService;

    @Autowired
    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }

    @GetMapping
    public List<Task> getAllTasks() {
        return taskService.getAllTasks();
    }

    @GetMapping("/{id}")
    public Task getTaskById(@PathVariable String id) {
        return taskService.getTaskById(id);
    }

    @PostMapping
    public void addTask(@RequestBody Task task) {
        taskService.addTask(task);
    }

    @PutMapping("/{id}")
    public void updateTask(@PathVariable String id, @RequestBody Task task) {
        taskService.updateTask(id, task);
    }

    @DeleteMapping("/{id}")
    public void deleteTask(@PathVariable String id) {
        taskService.deleteTask(id);
    }

    @PostMapping("/assign")
    public void assignTask(@RequestBody Task task) {
        taskService.assignTask(task);
    }

    @GetMapping("/student/{studentId}")
    public List<Task> getTasksForStudent(@PathVariable String studentId) {
        return taskService.getTasksForStudent(studentId);
    }

    @PostMapping("/submit")
    public void submitTask(@RequestBody Submission submission) {
        taskService.submitTask(submission);
    }

    @GetMapping("/{taskId}/submissions")
    public List<Submission> getSubmissionsForTask(@PathVariable String taskId) {
        return taskService.getSubmissionsForTask(taskId);
    }
}
