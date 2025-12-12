package com.eduquiz.model;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.DoubleSummaryStatistics;

@Entity
@Table(name = "quizzes")
public class Quiz {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 150)
    private String title;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "category_id")
    private Category category;

    @Enumerated(EnumType.STRING)
    private Difficulty difficulty;

    @Column(name = "created_at")
    private LocalDateTime createdAt = LocalDateTime.now();

    @OneToMany(mappedBy = "quiz", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    @JsonManagedReference
    private List<Question> questions = new ArrayList<>();

    // --- NEW: comments and ratings ---
    @OneToMany(mappedBy = "quiz", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    @JsonManagedReference
    private List<Comment> comments = new ArrayList<>();

    @OneToMany(mappedBy = "quiz", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    @JsonManagedReference
    private List<Rating> ratings = new ArrayList<>();
    // --- end new ---

    public Quiz() {}

    public Quiz(Long id, String title, Category category, Difficulty difficulty,
                LocalDateTime createdAt, List<Question> questions) {
        this.id = id;
        this.title = title;
        this.category = category;
        this.difficulty = difficulty;
        this.createdAt = createdAt;
        this.questions = questions != null ? questions : new ArrayList<>();
    }

    // getters/setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public Category getCategory() { return category; }
    public void setCategory(Category category) { this.category = category; }

    public Difficulty getDifficulty() { return difficulty; }
    public void setDifficulty(Difficulty difficulty) { this.difficulty = difficulty; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

    public List<Question> getQuestions() { return questions; }
    public void setQuestions(List<Question> questions) { this.questions = questions; }

    public void addQuestion(Question q) {
        questions.add(q);
        q.setQuiz(this);
    }

    public void removeQuestion(Question q) {
        questions.remove(q);
        q.setQuiz(null);
    }

    // --- comments helpers ---
    public List<Comment> getComments() { return comments; }
    public void setComments(List<Comment> comments) { this.comments = comments; }

    public void addComment(Comment c) {
        comments.add(c);
        c.setQuiz(this);
    }

    public void removeComment(Comment c) {
        comments.remove(c);
        c.setQuiz(null);
    }

    // --- ratings helpers ---
    public List<Rating> getRatings() { return ratings; }
    public void setRatings(List<Rating> ratings) { this.ratings = ratings; }

    public void addRating(Rating r) {
        ratings.add(r);
        r.setQuiz(this);
    }

    public void removeRating(Rating r) {
        ratings.remove(r);
        r.setQuiz(null);
    }

    @Transient
    public Double getAverageRating() {
        if (ratings == null || ratings.isEmpty()) return null;
        double sum = ratings.stream().mapToDouble(Rating::getValue).sum();
        return sum / ratings.size();
    }
}