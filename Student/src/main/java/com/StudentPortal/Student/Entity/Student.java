package com.StudentPortal.Student.Entity;

import jakarta.persistence.*;

@Entity
@Table(name = "students")
public class Student extends User {
    public Student() {}

    public Student(String id, String password, String name) {
        super(id, password, name);
    }
}
