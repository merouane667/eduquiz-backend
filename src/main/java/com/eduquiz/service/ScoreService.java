package com.eduquiz.service;

import com.eduquiz.dto.AnswerDto;
import com.eduquiz.dto.PlayQuizDetail;
import com.eduquiz.dto.PlayQuizRequest;
import com.eduquiz.dto.PlayQuizResponse;
import com.eduquiz.model.Question;
import com.eduquiz.model.Quiz;
import com.eduquiz.model.User;
import com.eduquiz.model.UserScore;
import com.eduquiz.repository.QuestionRepository;
import com.eduquiz.repository.QuizRepository;
import com.eduquiz.repository.UserRepository;
import com.eduquiz.repository.UserScoreRepository;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;

import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class ScoreService {

    private final QuizRepository quizRepository;
    private final QuestionRepository questionRepository;
    private final UserRepository userRepository;
    private final UserScoreRepository userScoreRepository;

    public ScoreService(QuizRepository quizRepository,
                        QuestionRepository questionRepository,
                        UserRepository userRepository,
                        UserScoreRepository userScoreRepository) {
        this.quizRepository = quizRepository;
        this.questionRepository = questionRepository;
        this.userRepository = userRepository;
        this.userScoreRepository = userScoreRepository;
    }

    @Transactional
    public PlayQuizResponse playQuiz(Long quizId, PlayQuizRequest request, String usernameOrEmail) {
        Quiz quiz = quizRepository.findById(quizId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Quiz not found"));

        User user = userRepository.findByEmail(usernameOrEmail)
                .orElseThrow(() -> new UsernameNotFoundException("User not found: " + usernameOrEmail));

        // load questions for quiz (lazy list may be available via entity graph in QuizRepo; fallback to questionRepository)
        List<Question> questions = quiz.getQuestions();
        if (questions == null || questions.isEmpty()) {
            // fallback: query by quiz id
            questions = questionRepository.findByQuizId(quizId);
        }

        Map<Long, Question> questionMap = questions.stream()
                .collect(Collectors.toMap(Question::getId, q -> q));

        List<AnswerDto> answers = Optional.ofNullable(request.getAnswers()).orElse(List.of());

        int maxScore = questions.size();
        int score = 0;
        List<PlayQuizDetail> details = new ArrayList<>();

        for (AnswerDto a : answers) {
            if (a.getQuestionId() == null) continue;
            Question q = questionMap.get(a.getQuestionId());
            if (q == null) {
                // submitted question not in quiz -> reject
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Question " + a.getQuestionId() + " does not belong to quiz " + quizId);
            }
            String submitted = a.getAnswer() == null ? "" : a.getAnswer().trim().toUpperCase();
            String correct = q.getCorrectAnswer() == null ? "" : q.getCorrectAnswer().trim().toUpperCase();
            boolean correctFlag = !correct.isEmpty() && correct.equals(submitted);
            if (correctFlag) score++;
            PlayQuizDetail d = new PlayQuizDetail();
            d.setQuestionId(q.getId());
            d.setSubmittedAnswer(submitted);
            d.setCorrect(correctFlag);
            d.setCorrectAnswer(correct);
            d.setExplanation(q.getExplanation());
            details.add(d);
        }

        // if user didn't submit some questions, they count as wrong; we already counted submitted correct ones.
        double percentage = maxScore == 0 ? 0.0 : (100.0 * score) / maxScore;

        // persist UserScore
        UserScore userScore = new UserScore();
        userScore.setUser(user);
        userScore.setQuiz(quiz);
        userScore.setScore(score);
        userScore.setMaxScore(maxScore);
        userScore.setPercentage(Math.round(percentage * 100.0) / 100.0); // save 2 decimals
        userScore.setCreatedAt(LocalDateTime.now());
        userScoreRepository.save(userScore);

        // update user's aggregate total score (optional behaviour)
        try {
            Integer total = user.getScoreTotal();
            if (total == null) total = 0;
            user.setScoreTotal(total + score);
            userRepository.save(user);
        } catch (Exception ignored) {}

        PlayQuizResponse resp = new PlayQuizResponse();
        resp.setQuizId(quiz.getId());
        resp.setUserId(user.getId());
        resp.setScore(score);
        resp.setMaxScore(maxScore);
        resp.setPercentage(Math.round(percentage * 100.0) / 100.0);
        resp.setDetails(details);

        return resp;
    }

    public List<com.eduquiz.model.UserScore> getUserScores(Long userId) {
        return userScoreRepository.findByUserId(userId);
    }

    public List<com.eduquiz.model.UserScore> getTopScoresForQuiz(Long quizId, int limit) {
        List<com.eduquiz.model.UserScore> list = userScoreRepository.findByQuizIdOrderByScoreDesc(quizId);
        if (limit > 0 && list.size() > limit) return list.subList(0, limit);
        return list;
    }
}