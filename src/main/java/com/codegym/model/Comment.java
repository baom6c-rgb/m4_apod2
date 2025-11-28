package com.codegym.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "comments")
public class Comment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String author;

    @Column(columnDefinition = "TEXT")
    private String content;

    private LocalDateTime createdAt;

    @ManyToOne
    @JoinColumn(name = "apod_id")
    private Apod apod;

    public Comment() {
        this.createdAt = LocalDateTime.now();
    }

    public Comment(String author, String content, Apod apod) {
        this.author = author;
        this.content = content;
        this.apod = apod;
        this.createdAt = LocalDateTime.now();
    }

    // GETTER – SETTER
    public Long getId() { return id; }

    public void setId(Long id) { this.id = id; }

    public String getAuthor() { return author; }

    public void setAuthor(String author) { this.author = author; }

    public String getContent() { return content; }

    public void setContent(String content) { this.content = content; }

    public LocalDateTime getCreatedAt() { return createdAt; }

    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

    public Apod getApod() { return apod; }

    public void setApod(Apod apod) { this.apod = apod; }
}
