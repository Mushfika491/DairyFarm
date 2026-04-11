package com.example.dairyfarm.Nazia.Retailer;

import java.io.Serializable;

public class Feedback implements Serializable {

    private String feedback, rate;

    public Feedback(String feedback, String rate) {
        this.feedback = feedback;
        this.rate = rate;
    }

    public String getFeedback() {
        return feedback;
    }

    public void setFeedback(String feedback) {
        this.feedback = feedback;
    }

    public String getRate() {
        return rate;
    }

    public void setRate(String rate) {
        this.rate = rate;
    }

    @Override
    public String toString() {
        return "Feedback{" +
                "feedback='" + feedback + '\'' +
                ", rate='" + rate + '\'' +
                '}';
    }

}
