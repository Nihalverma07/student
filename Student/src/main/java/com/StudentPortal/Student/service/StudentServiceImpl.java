package com.StudentPortal.Student.service;

import com.StudentPortal.Student.Entity.Student;
import org.springframework.stereotype.Service;
import java.util.*;

@Service
public class StudentServiceImpl implements StudentService {
    private final Map<String, Student> students = new HashMap<>();

    @Override
    public void addStudent(Student student) {
        students.put(student.getId(), student);
    }

    @Override
    public Student getStudentById(String id) {
        return students.get(id);
    }

    @Override
    public List<Student> getAllStudents() {
        return new ArrayList<>(students.values());
    }

    @Override
    public void updateStudent(String id, Student student) {
        students.put(id, student);
    }

    @Override
    public void deleteStudent(String id) {
        students.remove(id);
    }
}
