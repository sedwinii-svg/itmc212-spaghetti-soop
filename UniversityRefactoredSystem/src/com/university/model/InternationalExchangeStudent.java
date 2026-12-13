package com.university.model;

public class InternationalExchangeStudent extends AcademicStudent {
    private static final int MAX_UNITS = 18;
    private static final double RATE_PER_UNIT = 1500.0;
    private static final double ADMIN_FEE = 5000.0;
    private static final double FOREIGN_SURCHARGE = 7500.0;

    private String homeUniversity;
    private String visaStatus;
    private double surchargeDiscountRate = 0.0;

    public InternationalExchangeStudent(String id, String fullName, String homeUniversity, String visaStatus) {
        super(id, fullName);
        setHomeUniversity(homeUniversity);
        setVisaStatus(visaStatus);
    }

    public String getHomeUniversity() {
        return homeUniversity;
    }

    public void setHomeUniversity(String homeUniversity) {
        if (homeUniversity == null || homeUniversity.trim().isEmpty()) {
            throw new IllegalArgumentException("Home university cannot be blank.");
        }
        this.homeUniversity = homeUniversity.trim();
    }

    public String getVisaStatus() {
        return visaStatus;
    }

    public void setVisaStatus(String visaStatus) {
        if (visaStatus == null || (!visaStatus.equalsIgnoreCase("ACTIVE") && !visaStatus.equalsIgnoreCase("EXPIRED"))) {
            throw new IllegalArgumentException("Visa status must be ACTIVE or EXPIRED.");
        }
        this.visaStatus = visaStatus.trim().toUpperCase();
    }

    @Override
    protected int getMaxUnitLoad() {
        return MAX_UNITS;
    }

    @Override
    protected boolean canEnroll() {
        if (!"ACTIVE".equalsIgnoreCase(visaStatus)) {
            System.out.println("[ERROR] Cannot enroll. Visa is not ACTIVE.");
            return false;
        }
        return true;
    }

    @Override
    public void registerToSystem() {
        System.out.println("[REG] Exchange Student " + getFullName() + " from " + homeUniversity + " (Visa: " + visaStatus + ")");
    }

    @Override
    public double calculateAssessment() {
        double unitTuition = getTotalUnits() * RATE_PER_UNIT;
        double netSurcharge = FOREIGN_SURCHARGE - (FOREIGN_SURCHARGE * surchargeDiscountRate);
        setBalance(Math.max(0.0, unitTuition + ADMIN_FEE + netSurcharge));
        return getBalance();
    }

    @Override
    public void applyGrant(double percentage) {
        if (percentage < 0.0 || percentage > 1.0) {
            System.out.println("[ERROR] Discount rate must be between 0.0 and 1.0.");
            return;
        }
        this.surchargeDiscountRate = percentage;
        System.out.println("[GRANT] Applied partner MOU discount (" + (percentage * 100) + "%) to surcharge.");
    }

    @Override
    public String getGrantPrompt() {
        return "Enter MOU discount rate (e.g., 0.20 for 20%): ";
    }

    @Override
    public void issueOfficialRecord() {
        System.out.println("=== EXCHANGE RECORD: " + getFullName() + " (" + homeUniversity + ") ===");
        System.out.println("Visa: " + visaStatus + " | Courses: " + getCourses() + " | Due: PHP " + getBalance());
    }

    @Override
    public boolean approveClearance() {
        if (getBalance() <= 0 && "ACTIVE".equalsIgnoreCase(visaStatus)) {
            setCleared(true);
            System.out.println("[CLEARANCE] Exchange student cleared for departure/exams.");
        } else {
            setCleared(false);
            System.out.println("[CLEARANCE] HOLD: Check balance (PHP " + getBalance() + ") or visa status (" + visaStatus + ").");
        }
        return isCleared();
    }

    @Override
    protected String getRoleTag() {
        return "[EXCHANGE]";
    }

    @Override
    protected String getDetailSummary() {
        return homeUniversity;
    }
}
