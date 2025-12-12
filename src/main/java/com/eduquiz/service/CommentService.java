package com.eduquiz.service;

import com.eduquiz.dto.CommentRequest;
import com.eduquiz.dto.CommentResponse;
import com.eduquiz.model.Comment;
import com.eduquiz.model.Quiz;
import com.eduquiz.repository.CommentRepository;
import com.eduquiz.repository.QuizRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class CommentService {

    private final CommentRepository commentRepository;
    private final QuizRepository quizRepository;

    public CommentService(CommentRepository commentRepository, QuizRepository quizRepository) {
        this.commentRepository = commentRepository;
        this.quizRepository = quizRepository;
    }

    @Transactional(readOnly = true)
    public List<CommentResponse> listForQuiz(Long quizId) {
        return commentRepository.findByQuizIdOrderByCreatedAtDesc(quizId)
                .stream()
                .map(c -> new CommentResponse(c.getId(), c.getUserId(), c.getContent(), c.getCreatedAt()))
                .collect(Collectors.toList());
    }

    @Transactional
    public CommentResponse addComment(Long quizId, CommentRequest req) {
        Quiz quiz = quizRepository.findById(quizId).orElseThrow(() -> new IllegalArgumentException("Quiz not found"));
        Comment c = new Comment(req.getUserId(), req.getContent());
        c.setQuiz(quiz);
        Comment saved = commentRepository.save(c);
        // attach to quiz in memory
        quiz.getComments().add(saved);
        return new CommentResponse(saved.getId(), saved.getUserId(), saved.getContent(), saved.getCreatedAt());
    }

    @Transactional
    public void deleteComment(Long quizId, Long commentId) {
        Comment c = commentRepository.findById(commentId).orElseThrow(() -> new IllegalArgumentException("Comment not found"));
        if (!c.getQuiz().getId().equals(quizId)) throw new IllegalArgumentException("Comment does not belong to quiz");
        commentRepository.delete(c);
    }
}