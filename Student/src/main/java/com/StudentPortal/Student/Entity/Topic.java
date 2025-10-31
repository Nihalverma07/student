package com.StudentPortal.Student.Entity;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "topics")
public class Topic {
    @Id
    private String title;
    private String content;
    private String attachmentPath;
    private LocalDate date;

    public Topic() {}

    public Topic(String title, String content, String attachmentPath, LocalDate date) {
        this.title = title;
        this.content = content;
        this.attachmentPath = attachmentPath;
        this.date = date;
    }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getContent() { return content; }
    public void setContent(String content) { this.content = content; }
    public String getAttachmentPath() { return attachmentPath; }
    public void setAttachmentPath(String attachmentPath) { this.attachmentPath = attachmentPath; }
    public LocalDate getDate() { return date; }
    public void setDate(LocalDate date) { this.date = date; }
    public String getId() { return title; }
}
