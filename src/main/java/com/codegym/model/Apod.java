package com.codegym.model;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.util.List;

@Entity
@Table(name = "apod")
public class Apod {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true)
    private LocalDate date;

    private String title;

    @Column(columnDefinition = "TEXT")
    private String explanation;

    private String url;

    // Một APOD có nhiều Comment
    @OneToMany(mappedBy = "apod", cascade = CascadeType.ALL)
    private List<Comment> comments;

    public Apod() {}

    public Apod(LocalDate date, String title, String explanation, String url) {
        this.date = date;
        this.title = title;
        this.explanation = explanation;
        this.url = url;
    }

    // GETTER – SETTER
    public Long getId() { return id; }

    public void setId(Long id) { this.id = id; }

    public LocalDate getDate() { return date; }

    public void setDate(LocalDate date) { this.date = date; }

    public String getTitle() { return title; }

    public void setTitle(String title) { this.title = title; }

    public String getExplanation() { return explanation; }

    public void setExplanation(String explanation) { this.explanation = explanation; }

    public String getUrl() { return url; }

    public void setUrl(String url) { this.url = url; }

    public List<Comment> getComments() { return comments; }

    public void setComments(List<Comment> comments) { this.comments = comments; }
}
