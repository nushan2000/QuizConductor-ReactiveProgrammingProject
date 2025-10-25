package com.example.reactiveProject.service;

import com.example.reactiveProject.model.Quiz;
import com.example.reactiveProject.repository.QuizRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Service
public class QuizService {

    private final QuizRepository quizRepository;

    public QuizService(QuizRepository quizRepository) {
        this.quizRepository = quizRepository;
    }

    public Mono<Quiz> createQuiz(Quiz quiz) {
        return quizRepository.save(quiz);
    }

    public Flux<Quiz> getAllQuizzes() {
        return quizRepository.findAll();
    }

    public Mono<Quiz> getQuizById(Long id) {
        return quizRepository.findById(id);
    }

    // Stream quizzes continuously (SSE simulation)
    public Flux<Quiz> streamAllQuizzes() {
        return quizRepository.findAll().repeatWhen(flux -> flux.delayElements(java.time.Duration.ofSeconds(5)));
    }
}
