package com.cognizant.ormlearn.model;

import java.time.LocalDateTime;
import java.util.List;

import jakarta.persistence.*;

@Entity
@Table(name = "attempt")
public class Attempt {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private LocalDateTime attemptedDate;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

    @OneToMany(mappedBy = "attempt")
    private List<AttemptQuestion> attemptQuestions;

    public int getId() {
        return id;
    }

    public User getUser() {
        return user;
    }

    public LocalDateTime getAttemptedDate() {
        return attemptedDate;
    }

    public List<AttemptQuestion> getAttemptQuestions() {
        return attemptQuestions;
    }
}
