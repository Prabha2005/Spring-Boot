package com.cognizant.ormlearn.service;

import com.cognizant.ormlearn.model.Attempt;
import com.cognizant.ormlearn.repository.AttemptRepository;

import jakarta.transaction.Transactional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AttemptService {

    @Autowired
    private AttemptRepository attemptRepository;

    @Transactional
    public Attempt getAttempt(int userId, int attemptId) {
    	Attempt attempt = attemptRepository.fetchAttemptWithQuestions(userId, attemptId);
    	

        if (attempt == null) {
            throw new RuntimeException("Attempt not found for userId: " + userId + ", attemptId: " + attemptId);
        }
        attempt.getAttemptQuestions().forEach(aq -> aq.getAttemptOptions().size());
        return attempt;
    }



}
