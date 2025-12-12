package com.eduquiz.controller;

import com.eduquiz.dto.QuizRequest;
import com.eduquiz.model.Quiz;
import com.eduquiz.model.Difficulty;
import com.eduquiz.service.QuizService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/quizzes")
public class QuizController {

    private final QuizService service;

    public QuizController(QuizService service) {
        this.service = service;
    }

    // Public: list quizzes, optional filters ?categoryId=&difficulty=
    @GetMapping
    public ResponseEntity<List<Quiz>> list(@RequestParam(required = false) Long categoryId,
                                           @RequestParam(required = false) Difficulty difficulty) {
        return ResponseEntity.ok(service.listAll(categoryId, difficulty));
    }

    // Public: get quiz with questions (questions fetched via EntityGraph in repository)
    @GetMapping("/{id}")
    public ResponseEntity<Quiz> get(@PathVariable Long id) {
        return ResponseEntity.ok(service.findById(id));
    }

    // Admin: create
    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Quiz> create(@RequestBody QuizRequest req) {
        Quiz created = service.create(req.getTitle(), req.getCategoryId(), req.getDifficulty());
        return ResponseEntity.created(URI.create("/api/quizzes/" + created.getId())).body(created);
    }

    // Admin: update
    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Quiz> update(@PathVariable Long id, @RequestBody QuizRequest req) {
        Quiz updated = service.update(id, req.getTitle(), req.getCategoryId(), req.getDifficulty());
        return ResponseEntity.ok(updated);
    }

    // Admin: delete
    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}