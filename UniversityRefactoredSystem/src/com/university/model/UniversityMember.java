package com.university.model;

import com.university.interfaces.Billable;
import com.university.interfaces.ClearanceEligible;
import com.university.interfaces.RecordPrintable;

public abstract class UniversityMember implements Billable, ClearanceEligible, RecordPrintable {
    private final String id;
    private String fullName;
    private double balance;
    private boolean cleared;

    protected UniversityMember(String id, String fullName) {
        if (id == null || id.trim().isEmpty()) {
            throw new IllegalArgumentException("ID cannot be blank.");
        }
        if (fullName == null || fullName.trim().isEmpty()) {
            throw new IllegalArgumentException("Full name cannot be blank.");
        }
        this.id = id.trim();
        this.fullName = fullName.trim();
        this.balance = 0.0;
        this.cleared = false;
    }

    public String getId() {
        return id;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        if (fullName == null || fullName.trim().isEmpty()) {
            throw new IllegalArgumentException("Full name cannot be blank.");
        }
        this.fullName = fullName.trim();
    }

    @Override
    public double getBalance() {
        return balance;
    }

    protected void setBalance(double balance) {
        this.balance = balance;
    }

    @Override
    public boolean isCleared() {
        return cleared;
    }

    protected void setCleared(boolean cleared) {
        this.cleared = cleared;
    }

    @Override
    public void processPayment(double amount) {
        if (!Double.isFinite(amount) || amount <= 0) {
            System.out.println("[ERROR] Invalid payment amount. Payment must be greater than zero.");
            return;
        }
        this.balance -= amount;
        System.out.println("[BILLING] Payment of PHP " + amount + " received. Remaining balance: PHP " + this.balance);
    }

    @Override
    public boolean approveClearance() {
        if (this.balance <= 0) {
            this.cleared = true;
            System.out.println("[CLEARANCE] " + fullName + " is CLEARED for exams.");
        } else {
            this.cleared = false;
            System.out.println("[CLEARANCE] HOLD: " + fullName + " still owes PHP " + this.balance);
        }
        return this.cleared;
    }

    @Override
    public String getSummaryLine() {
        return getRoleTag() + " " + id + " - " + fullName + " (" + getDetailSummary() + ")";
    }

    public abstract void registerToSystem();
    protected abstract String getRoleTag();
    protected abstract String getDetailSummary();
}
