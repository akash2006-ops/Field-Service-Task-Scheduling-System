package com.examly.springapp.model;

import jakarta.persistence.*;

@Entity
public class Comment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String content;

    public Comment() {}

    public Long getId() { return id; }
    public String getContent() { return content; }

    public void setId(Long id) { this.id = id; }
    public void setContent(String content) { this.content = content; }
}
