package com.StudentPortal.Student.service;

import com.StudentPortal.Student.Entity.Instructor;
import java.util.List;

public interface InstructorService {
    void addInstructor(Instructor instructor);
    Instructor getInstructorById(String id);
    List<Instructor> getAllInstructors();
    void updateInstructor(String id, Instructor instructor);
    void deleteInstructor(String id);
}
