package com.university.model;

import com.university.interfaces.Auditable;
import com.university.interfaces.GrantEligible;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ExternalAuditor extends UniversityMember implements Auditable, GrantEligible {
    private static final double FEE_PER_AUDITED_COURSE = 2000.0;

    private String organization;
    private final List<String> auditedCourses = new ArrayList<>();
    private double discountRate = 0.0;

    public ExternalAuditor(String id, String fullName, String organization) {
        super(id, fullName);
        setOrganization(organization);
    }

    public String getOrganization() {
        return organization;
    }

    public void setOrganization(String organization) {
        if (organization == null || organization.trim().isEmpty()) {
            throw new IllegalArgumentException("Organization cannot be blank.");
        }
        this.organization = organization.trim();
    }

    @Override
    public void addAuditCourse(String courseCode) {
        if (courseCode == null || courseCode.trim().isEmpty()) {
            System.out.println("[ERROR] Course code cannot be blank.");
            return;
        }
        String entry = courseCode.trim().toUpperCase() + " [AUDIT]";
        if (auditedCourses.contains(entry)) {
            System.out.println("[WARN] Already auditing " + courseCode.trim().toUpperCase());
            return;
        }
        auditedCourses.add(entry);
        System.out.println("[AUDIT] Added " + courseCode.trim().toUpperCase() + " to audit list.");
    }

    @Override
    public void removeAuditCourse(String courseCode) {
        if (courseCode == null || courseCode.trim().isEmpty()) {
            System.out.println("[WARN] Course code cannot be blank.");
            return;
        }
        String prefix = courseCode.trim().toUpperCase();
        boolean removed = auditedCourses.removeIf(c -> c.startsWith(prefix + " "));
        if (removed) {
            System.out.println("[AUDIT] Removed " + prefix);
        } else {
            System.out.println("[WARN] Audited course " + prefix + " not found.");
        }
    }

    @Override
    public List<String> getAuditedCourses() {
        return Collections.unmodifiableList(auditedCourses);
    }

    @Override
    public void registerToSystem() {
        System.out.println("[REG] External Auditor " + getFullName() + " from " + organization);
    }

    @Override
    public double calculateAssessment() {
        double gross = auditedCourses.size() * FEE_PER_AUDITED_COURSE;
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
        System.out.println("[BILLING] Corporate partner discount (" + (percentage * 100) + "%) applied.");
    }

    @Override
    public String getGrantPrompt() {
        return "Enter corporate discount rate (e.g., 0.20 for 20%): ";
    }

    @Override
    public void issueOfficialRecord() {
        System.out.println("=== CERTIFICATE OF ATTENDANCE (NO CREDIT): " + getFullName() + " ===");
        System.out.println("Organization: " + organization + " | Audited Courses: " + auditedCourses);
        System.out.println("Current Balance: PHP " + getBalance());
    }

    @Override
    public boolean approveClearance() {
        boolean active = getBalance() <= 0;
        setCleared(active);
        System.out.println("[CLEARANCE] Library/Campus pass " + (active ? "ACTIVE" : "SUSPENDED"));
        return active;
    }

    @Override
    protected String getRoleTag() {
        return "[AUDITOR]";
    }

    @Override
    protected String getDetailSummary() {
        return organization;
    }
}
