package com.StudentPortal.Student.service;

import com.StudentPortal.Student.Entity.Task;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class TaskServiceTest {

    private final TaskService taskService = new TaskServiceImpl();

    @Test
    void getTasksForStudentSkipsTaskWithoutAssignee() {
        LocalDate deadline = LocalDate.of(2026, 12, 31);
        taskService.addTask(new Task("t1", "Unassigned", "No assignee", deadline, null));
        taskService.addTask(new Task("t2", "Math", "Math homework", deadline, "student1"));
        taskService.addTask(new Task("t3", "Notice", "For all students", deadline, "ALL"));
        taskService.addTask(new Task("t4", "Science", "Science homework", deadline, "student2"));

        List<String> ids = taskService.getTasksForStudent("student1").stream()
                .map(Task::getId)
                .toList();

        assertEquals(2, ids.size());
        assertTrue(ids.contains("t2"));
        assertTrue(ids.contains("t3"));
        assertFalse(ids.contains("t1"));
        assertFalse(ids.contains("t4"));
    }
}
