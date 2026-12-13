package com.university.model;

public class RegularUndergrad extends AcademicStudent {
    private static final int MAX_UNITS = 24;
    private static final double RATE_PER_UNIT = 1500.0;
    private static final double MISC_FEE = 4500.0;

    private String program;
    private double discountRate = 0.0;

    public RegularUndergrad(String id, String fullName, String program) {
        super(id, fullName);
        setProgram(program);
    }

    public String getProgram() {
        return program;
    }

    public void setProgram(String program) {
        if (program == null || program.trim().isEmpty()) {
            throw new IllegalArgumentException("Degree program cannot be blank.");
        }
        this.program = program.trim();
    }

    public double getDiscountRate() {
        return discountRate;
    }

    @Override
    protected int getMaxUnitLoad() {
        return MAX_UNITS;
    }

    @Override
    public void registerToSystem() {
        System.out.println("[REG] Undergrad " + getFullName() + " (" + getId() + ") registered under " + program);
    }

    @Override
    public double calculateAssessment() {
        double gross = (getTotalUnits() * RATE_PER_UNIT) + MISC_FEE;
        double net = gross - (gross * discountRate);
        setBalance(Math.max(0.0, net));
        return getBalance();
    }

    @Override
    public void applyGrant(double percentage) {
        if (percentage < 0.0 || percentage > 1.0) {
            System.out.println("[ERROR] Discount rate must be between 0.0 and 1.0.");
            return;
        }
        this.discountRate = percentage;
        System.out.println("[GRANT] Applied " + (percentage * 100) + "% discount to " + getFullName());
    }

    @Override
    public String getGrantPrompt() {
        return "Enter discount rate (e.g., 0.20 for 20%): ";
    }

    @Override
    public void issueOfficialRecord() {
        System.out.println("=== OFFICIAL RECORD: " + getFullName() + " [" + getId() + "] ===");
        System.out.println("Program: " + program + " | Units: " + getTotalUnits());
        System.out.println("Courses: " + getCourses());
        System.out.println("Current Balance: PHP " + getBalance());
    }

    @Override
    protected String getRoleTag() {
        return "[UNDERGRAD]";
    }

    @Override
    protected String getDetailSummary() {
        return program;
    }
}
