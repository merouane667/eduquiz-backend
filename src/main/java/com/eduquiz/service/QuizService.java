package com.eduquiz.service;

import com.eduquiz.model.Category;
import com.eduquiz.model.Quiz;
import com.eduquiz.model.Difficulty;
import com.eduquiz.repository.CategoryRepository;
import com.eduquiz.repository.QuizRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class QuizService {

    private final QuizRepository quizRepository;
    private final CategoryRepository categoryRepository;

    public QuizService(QuizRepository quizRepository, CategoryRepository categoryRepository) {
        this.quizRepository = quizRepository;
        this.categoryRepository = categoryRepository;
    }

    public List<Quiz> listAll(Long categoryId, Difficulty difficulty) {
        if (categoryId != null && difficulty != null) {
            // filter by both
            return quizRepository.findByCategoryId(categoryId).stream()
                    .filter(q -> difficulty.equals(q.getDifficulty()))
                    .toList();
        } else if (categoryId != null) {
            return quizRepository.findByCategoryId(categoryId);
        } else if (difficulty != null) {
            return quizRepository.findByDifficulty(difficulty);
        } else {
            return quizRepository.findAll();
        }
    }

    public Quiz findById(Long id) {
        return quizRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Quiz not found"));
    }

    public Quiz create(String title, Long categoryId, Difficulty difficulty) {
        Category category = categoryRepository.findById(categoryId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.BAD_REQUEST, "Category not found"));

        Quiz quiz = new Quiz();
        quiz.setTitle(title);
        quiz.setCategory(category);
        quiz.setDifficulty(difficulty);
        quiz.setCreatedAt(LocalDateTime.now());
        return quizRepository.save(quiz);
    }

    public Quiz update(Long id, String title, Long categoryId, Difficulty difficulty) {
        Quiz existing = quizRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Quiz not found"));

        if (title != null) existing.setTitle(title);
        if (difficulty != null) existing.setDifficulty(difficulty);
        if (categoryId != null) {
            Category category = categoryRepository.findById(categoryId)
                    .orElseThrow(() -> new ResponseStatusException(HttpStatus.BAD_REQUEST, "Category not found"));
            existing.setCategory(category);
        }
        return quizRepository.save(existing);
    }

    public void delete(Long id) {
        if (!quizRepository.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Quiz not found");
        }
        quizRepository.deleteById(id);
    }
}