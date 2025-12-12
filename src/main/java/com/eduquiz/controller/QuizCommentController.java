package com.eduquiz.controller;

import com.eduquiz.dto.CommentRequest;
import com.eduquiz.dto.CommentResponse;
import com.eduquiz.service.CommentService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/quizzes/{quizId}/comments")
public class QuizCommentController {

    private final CommentService commentService;

    public QuizCommentController(CommentService commentService) {
        this.commentService = commentService;
    }

    @GetMapping
    public ResponseEntity<List<CommentResponse>> list(@PathVariable Long quizId) {
        return ResponseEntity.ok(commentService.listForQuiz(quizId));
    }

    @PostMapping
    public ResponseEntity<CommentResponse> add(@PathVariable Long quizId, @RequestBody CommentRequest req) {
        CommentResponse created = commentService.addComment(quizId, req);
        return ResponseEntity.created(URI.create("/api/quizzes/" + quizId + "/comments/" + created.getId())).body(created);
    }

    @DeleteMapping("/{commentId}")
    public ResponseEntity<Void> delete(@PathVariable Long quizId, @PathVariable Long commentId) {
        commentService.deleteComment(quizId, commentId);
        return ResponseEntity.noContent().build();
    }
}