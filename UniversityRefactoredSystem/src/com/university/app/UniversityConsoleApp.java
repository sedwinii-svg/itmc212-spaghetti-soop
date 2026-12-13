package com.university.app;

import com.university.interfaces.Auditable;
import com.university.interfaces.Enrollable;
import com.university.interfaces.GrantEligible;
import com.university.model.ExternalAuditor;
import com.university.model.GraduateStudent;
import com.university.model.InternationalExchangeStudent;
import com.university.model.RegularUndergrad;
import com.university.model.TeachingAssistant;
import com.university.model.UniversityMember;
import com.university.service.UniversityRegistryService;
import java.util.List;
import java.util.Scanner;

public class UniversityConsoleApp {
    private final UniversityRegistryService registry;
    private final Scanner scanner;

    public UniversityConsoleApp() {
        this.registry = new UniversityRegistryService();
        this.scanner = new Scanner(System.in);
    }

    public static void main(String[] args) {
        new UniversityConsoleApp().run();
    }

    public void run() {
        boolean running = true;
        while (running) {
            printMenu();
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    listAllRecords();
                    break;
                case "2":
                    registerNewPerson();
                    break;
                case "3":
                    enrollCourse();
                    break;
                case "4":
                    dropCourse();
                    break;
                case "5":
                    assessTuitionAndGrant();
                    break;
                case "6":
                    processPayment();
                    break;
                case "7":
                    viewRecordAndClearance();
                    break;
                case "8":
                    specialAdminUpdate();
                    break;
                case "0":
                    running = false;
                    System.out.println("Shutting down University Enrollment & Billing System...");
                    break;
                default:
                    System.out.println("[ERROR] Invalid option. Please select 0-8.");
                    break;
            }
        }
        scanner.close();
    }

    private void printMenu() {
        System.out.println("\n=======================================================");
        System.out.println("   UNIVERSITY ENROLLMENT & BILLING SYSTEM (MODULAR v2) ");
        System.out.println("=======================================================");
        System.out.println("1. List All Registered Records");
        System.out.println("2. Register New Person");
        System.out.println("3. Enroll Course");
        System.out.println("4. Drop Course");
        System.out.println("5. Assess Tuition / Billing & Apply Grant");
        System.out.println("6. Process Payment");
        System.out.println("7. View Official Record & Check Clearance");
        System.out.println("8. Special Administrative Update");
        System.out.println("0. Exit System");
        System.out.print("Select option: ");
    }

    private void listAllRecords() {
        List<UniversityMember> members = registry.getAllMembers();
        if (members.isEmpty()) {
            System.out.println("[INFO] No records registered yet.");
            return;
        }
        for (int i = 0; i < members.size(); i++) {
            System.out.println(i + ": " + members.get(i).getSummaryLine());
        }
    }

    private void registerNewPerson() {
        System.out.print("Type (1=Undergrad, 2=Grad, 3=Exchange, 4=TA, 5=Auditor): ");
        String type = scanner.nextLine().trim();
        System.out.print("Enter ID: ");
        String id = scanner.nextLine().trim();
        System.out.print("Enter Full Name: ");
        String name = scanner.nextLine().trim();

        try {
            UniversityMember newMember = null;
            switch (type) {
                case "1":
                    System.out.print("Enter Degree Program: ");
                    newMember = new RegularUndergrad(id, name, scanner.nextLine().trim());
                    break;
                case "2":
                    System.out.print("Enter Thesis Topic: ");
                    newMember = new GraduateStudent(id, name, scanner.nextLine().trim());
                    break;
                case "3":
                    System.out.print("Enter Home University: ");
                    String uni = scanner.nextLine().trim();
                    System.out.print("Enter Visa Status (ACTIVE/EXPIRED): ");
                    String visa = scanner.nextLine().trim();
                    newMember = new InternationalExchangeStudent(id, name, uni, visa);
                    break;
                case "4":
                    System.out.print("Enter Assigned Course to Assist: ");
                    newMember = new TeachingAssistant(id, name, scanner.nextLine().trim());
                    break;
                case "5":
                    System.out.print("Enter External Organization: ");
                    newMember = new ExternalAuditor(id, name, scanner.nextLine().trim());
                    break;
                default:
                    System.out.println("[ERROR] Unknown type.");
                    return;
            }
            registry.registerMember(newMember);
        } catch (IllegalArgumentException e) {
            System.out.println("[ERROR] Registration failed: " + e.getMessage());
        }
    }

    private void enrollCourse() {
        UniversityMember member = selectMember();
        if (member == null) return;

        System.out.print("Course Code (e.g., IT202): ");
        String code = scanner.nextLine().trim();
        int units = 0;
        if (member instanceof Enrollable) {
            units = readInt("Units: ");
            if (units == Integer.MIN_VALUE) return;
        }
        registry.enrollOrAudit(member, code, units);
    }

    private void dropCourse() {
        UniversityMember member = selectMember();
        if (member == null) return;

        if (!(member instanceof Enrollable) && !(member instanceof Auditable)) {
            System.out.println("[ERROR] This member type cannot drop or remove audit courses.");
            return;
        }

        System.out.print("Course Code to Drop/Remove: ");
        String code = scanner.nextLine().trim();
        registry.dropOrRemoveAudit(member, code);
    }

    private void assessTuitionAndGrant() {
        UniversityMember member = selectMember();
        if (member == null) return;

        double initialDue = member.calculateAssessment();
        System.out.println("[ASSESSMENT] Initial Computed Amount: PHP " + initialDue);

        if (member instanceof GrantEligible) {
            GrantEligible grantEligible = (GrantEligible) member;
            System.out.print("Apply Grant/Discount? (y/n): ");
            if (scanner.nextLine().trim().equalsIgnoreCase("y")) {
                double val = readDouble(grantEligible.getGrantPrompt());
                if (!Double.isFinite(val)) return;
                grantEligible.applyGrant(val);
                System.out.println("[ASSESSMENT] Updated Amount: PHP " + member.calculateAssessment());
            } else {
                System.out.println("[ASSESSMENT] No grant applied. Final Amount: PHP " + initialDue);
            }
        }
    }

    private void processPayment() {
        UniversityMember member = selectMember();
        if (member == null) return;

        double amt = readDouble("Enter Payment Amount (PHP): ");
        if (!Double.isFinite(amt)) return;
        member.processPayment(amt);
    }

    private void viewRecordAndClearance() {
        UniversityMember member = selectMember();
        if (member == null) return;

        member.issueOfficialRecord();
        member.approveClearance();
    }

    private void specialAdminUpdate() {
        UniversityMember target = selectMember();
        if (target == null) return;

        System.out.println("1. Update Thesis Topic (Grad Only)");
        System.out.println("2. Update Visa Status (Exchange Only)");
        System.out.println("3. Update Stipend Amount (TA Only)");
        System.out.print("Select update option: ");
        String sub = scanner.nextLine().trim();

        try {
            switch (sub) {
                case "1":
                    System.out.print("New Thesis Topic: ");
                    String topic = scanner.nextLine().trim();
                    if (registry.updateThesisTopic(target, topic)) {
                        System.out.println("Updated successfully.");
                    } else {
                        System.out.println("[INFO] No update applied.");
                    }
                    break;
                case "2":
                    System.out.print("New Visa Status (ACTIVE/EXPIRED): ");
                    String visa = scanner.nextLine().trim();
                    if (registry.updateVisaStatus(target, visa)) {
                        System.out.println("Updated successfully.");
                    } else {
                        System.out.println("[INFO] No update applied.");
                    }
                    break;
                case "3":
                    double stipend = readDouble("New Monthly Stipend: ");
                    if (!Double.isFinite(stipend)) return;
                    if (registry.updateMonthlyStipend(target, stipend)) {
                        System.out.println("Updated successfully.");
                    } else {
                        System.out.println("[INFO] No update applied.");
                    }
                    break;
                default:
                    System.out.println("[ERROR] Invalid update option.");
                    break;
            }
        } catch (IllegalArgumentException e) {
            System.out.println("[ERROR] Update failed: " + e.getMessage());
        }
    }

    private UniversityMember selectMember() {
        int count = registry.getMemberCount();
        if (count == 0) {
            System.out.println("[INFO] No records registered yet.");
            return null;
        }

        int idx = readInt("Enter Record Index (0 to " + (count - 1) + "): ");
        if (idx == Integer.MIN_VALUE) return null;

        UniversityMember member = registry.getMember(idx);
        if (member == null) {
            System.out.println("[ERROR] Invalid index.");
        }
        return member;
    }

    private int readInt(String prompt) {
        System.out.print(prompt);
        try {
            return Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            System.out.println("[ERROR] Invalid integer input.");
            return Integer.MIN_VALUE;
        }
    }

    private double readDouble(String prompt) {
        System.out.print(prompt);
        try {
            double val = Double.parseDouble(scanner.nextLine().trim());
            if (!Double.isFinite(val)) {
                System.out.println("[ERROR] Invalid numeric input.");
                return Double.NaN;
            }
            return val;
        } catch (NumberFormatException e) {
            System.out.println("[ERROR] Invalid numeric input.");
            return Double.NaN;
        }
    }
}