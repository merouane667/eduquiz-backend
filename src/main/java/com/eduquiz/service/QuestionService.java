package com.eduquiz.service;

import com.eduquiz.dto.QuestionRequest;
import com.eduquiz.model.Question;
import com.eduquiz.model.Quiz;
import com.eduquiz.repository.QuestionRepository;
import com.eduquiz.repository.QuizRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class QuestionService {

    private final QuestionRepository questionRepository;
    private final QuizRepository quizRepository;

    public QuestionService(QuestionRepository questionRepository, QuizRepository quizRepository) {
        this.questionRepository = questionRepository;
        this.quizRepository = quizRepository;
    }

    public List<Question> listByQuiz(Long quizId) {
        if (!quizRepository.existsById(quizId)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Quiz not found");
        }
        return questionRepository.findByQuizId(quizId);
    }

    public Question findById(Long id) {
        return questionRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Question not found"));
    }

    public Question create(Long quizId, QuestionRequest req) {
        Quiz quiz = quizRepository.findById(quizId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.BAD_REQUEST, "Quiz not found"));

        validateCorrectAnswer(req.getCorrectAnswer());

        Question q = new Question();
        q.setQuiz(quiz);
        q.setText(req.getText());
        q.setOptionA(req.getOptionA());
        q.setOptionB(req.getOptionB());
        q.setOptionC(req.getOptionC());
        q.setOptionD(req.getOptionD());
        q.setCorrectAnswer(req.getCorrectAnswer());
        q.setExplanation(req.getExplanation());
        return questionRepository.save(q);
    }

    public Question update(Long id, QuestionRequest req) {
        Question existing = questionRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Question not found"));

        if (req.getText() != null) existing.setText(req.getText());
        if (req.getOptionA() != null) existing.setOptionA(req.getOptionA());
        if (req.getOptionB() != null) existing.setOptionB(req.getOptionB());
        if (req.getOptionC() != null) existing.setOptionC(req.getOptionC());
        if (req.getOptionD() != null) existing.setOptionD(req.getOptionD());
        if (req.getCorrectAnswer() != null) {
            validateCorrectAnswer(req.getCorrectAnswer());
            existing.setCorrectAnswer(req.getCorrectAnswer());
        }
        if (req.getExplanation() != null) existing.setExplanation(req.getExplanation());

        return questionRepository.save(existing);
    }

    public void delete(Long id) {
        if (!questionRepository.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Question not found");
        }
        questionRepository.deleteById(id);
    }

    private void validateCorrectAnswer(String c) {
        if (c == null) return;
        String upper = c.trim().toUpperCase();
        if (!(upper.equals("A") || upper.equals("B") || upper.equals("C") || upper.equals("D"))) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "correctAnswer must be one of A, B, C or D");
        }
    }
}