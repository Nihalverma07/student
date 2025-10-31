package com.StudentPortal.Student.service;

import com.StudentPortal.Student.Entity.Student;
import java.util.List;

public interface StudentService {
    void addStudent(Student student);
    Student getStudentById(String id);
    List<Student> getAllStudents();
    void updateStudent(String id, Student student);
    void deleteStudent(String id);
}
