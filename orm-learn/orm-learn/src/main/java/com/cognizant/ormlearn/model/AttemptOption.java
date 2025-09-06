package com.cognizant.ormlearn.model;

import jakarta.persistence.*;

@Entity
@Table(name = "attempt_option")
public class AttemptOption {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private boolean isSelected;

    @ManyToOne
    @JoinColumn(name = "attempt_question_id")
    private AttemptQuestion attemptQuestion;

    @ManyToOne
    @JoinColumn(name = "option_id")
    private Option option;

    public Option getOption() {
        return option;
    }

    public boolean isSelected() {
        return isSelected;
    }

    public AttemptQuestion getAttemptQuestion() {
        return attemptQuestion;
    }

    public int getId() {
        return id;
    }
    

}
