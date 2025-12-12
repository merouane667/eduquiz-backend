package com.eduquiz.controller;

import com.eduquiz.dto.QuestionRequest;
import com.eduquiz.model.Question;
import com.eduquiz.service.QuestionService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
public class QuestionController {

    private final QuestionService service;

    public QuestionController(QuestionService service) {
        this.service = service;
    }

    // List questions for a quiz (public read)
    @GetMapping("/api/quizzes/{quizId}/questions")
    public ResponseEntity<List<Question>> listByQuiz(@PathVariable Long quizId) {
        return ResponseEntity.ok(service.listByQuiz(quizId));
    }

    // Get a single question by id
    @GetMapping("/api/questions/{id}")
    public ResponseEntity<Question> get(@PathVariable Long id) {
        return ResponseEntity.ok(service.findById(id));
    }

    // Admin: create a question under a quiz
    @PostMapping("/api/quizzes/{quizId}/questions")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Question> create(@PathVariable Long quizId, @RequestBody QuestionRequest req) {
        Question created = service.create(quizId, req);
        return ResponseEntity.created(URI.create("/api/questions/" + created.getId())).body(created);
    }

    // Admin: update
    @PutMapping("/api/questions/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Question> update(@PathVariable Long id, @RequestBody QuestionRequest req) {
        return ResponseEntity.ok(service.update(id, req));
    }

    // Admin: delete
    @DeleteMapping("/api/questions/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}