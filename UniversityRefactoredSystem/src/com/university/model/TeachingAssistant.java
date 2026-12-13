package com.university.model;

import com.university.interfaces.StipendReceivable;

public class TeachingAssistant extends AcademicStudent implements StipendReceivable {
    private static final int MAX_UNITS = 12;
    private static final double RATE_PER_UNIT = 2800.0;
    private static final double LAB_AND_LIBRARY_FEE = 6000.0;

    private String assignedCourse;
    private double monthlyStipend = 18000.0;

    public TeachingAssistant(String id, String fullName, String assignedCourse) {
        super(id, fullName);
        setAssignedCourse(assignedCourse);
    }

    public String getAssignedCourse() {
        return assignedCourse;
    }

    public void setAssignedCourse(String assignedCourse) {
        if (assignedCourse == null || assignedCourse.trim().isEmpty()) {
            throw new IllegalArgumentException("Assigned course cannot be blank.");
        }
        this.assignedCourse = assignedCourse.trim();
    }

    @Override
    public double getMonthlyStipend() {
        return monthlyStipend;
    }

    @Override
    public void setMonthlyStipend(double monthlyStipend) {
        if (monthlyStipend < 0) {
            throw new IllegalArgumentException("Monthly stipend cannot be negative.");
        }
        this.monthlyStipend = monthlyStipend;
    }

    @Override
    protected int getMaxUnitLoad() {
        return MAX_UNITS;
    }

    @Override
    public void registerToSystem() {
        System.out.println("[REG] Teaching Assistant " + getFullName() + " assigned to assist " + assignedCourse);
    }

    @Override
    public double calculateAssessment() {
        double grossTuition = (getTotalUnits() * RATE_PER_UNIT) + LAB_AND_LIBRARY_FEE;
        setBalance(Math.max(0.0, grossTuition - monthlyStipend));
        return getBalance();
    }

    @Override
    public void applyGrant(double percentage) {
        if (percentage < 0.0 || percentage > 1.0) {
            System.out.println("[ERROR] Stipend adjustment rate must be between 0.0 and 1.0.");
            return;
        }
        this.monthlyStipend += (this.monthlyStipend * percentage);
        System.out.println("[PAYROLL] Increased TA stipend to PHP " + this.monthlyStipend);
    }

    @Override
    public String getGrantPrompt() {
        return "Enter stipend increase rate (e.g., 0.20 for 20%): ";
    }

    @Override
    public void issueOfficialRecord() {
        System.out.println("=== TA RECORD: " + getFullName() + " (Assisting: " + assignedCourse + ") ===");
        System.out.println("Enrolled: " + getCourses() + " | Stipend: PHP " + monthlyStipend + " | Net Ledger: PHP " + getBalance());
    }

    @Override
    protected String getRoleTag() {
        return "[TA]";
    }

    @Override
    protected String getDetailSummary() {
        return "Assisting: " + assignedCourse;
    }
}
