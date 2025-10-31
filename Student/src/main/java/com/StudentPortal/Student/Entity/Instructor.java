package com.StudentPortal.Student.Entity;

import jakarta.persistence.*;

@Entity
@Table(name = "instructors")
public class Instructor extends User {
    public Instructor() {}

    public Instructor(String id, String password, String name) {
        super(id, password, name);
    }
}
