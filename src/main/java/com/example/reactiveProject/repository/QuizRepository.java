package com.example.reactiveProject.repository;

import com.example.reactiveProject.model.Quiz;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface QuizRepository extends ReactiveCrudRepository<Quiz, Long> {

}
