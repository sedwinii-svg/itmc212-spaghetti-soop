package com.university.interfaces;

public interface Billable {
    double calculateAssessment();
    void processPayment(double amount);
    double getBalance();
}
