package com.StudentPortal.Student.service;

import com.StudentPortal.Student.Entity.Instructor;
import org.springframework.stereotype.Service;
import java.util.*;

@Service
public class InstructorServiceImpl implements InstructorService {
    private final Map<String, Instructor> instructors = new HashMap<>();

    @Override
    public void addInstructor(Instructor instructor) {
        instructors.put(instructor.getId(), instructor);
    }

    @Override
    public Instructor getInstructorById(String id) {
        return instructors.get(id);
    }

    @Override
    public List<Instructor> getAllInstructors() {
        return new ArrayList<>(instructors.values());
    }

    @Override
    public void updateInstructor(String id, Instructor instructor) {
        instructors.put(id, instructor);
    }

    @Override
    public void deleteInstructor(String id) {
        instructors.remove(id);
    }
}
