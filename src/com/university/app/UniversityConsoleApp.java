package com.university.app;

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
                    assessTuitionAndGrant();
                    break;
                case "5":
                    processPayment();
                    break;
                case "6":
                    viewRecordAndClearance();
                    break;
                case "7":
                    specialAdminUpdate();
                    break;
                case "0":
                    running = false;
                    System.out.println("Shutting down University Enrollment & Billing System...");
                    break;
                default:
                    System.out.println("[ERROR] Invalid option. Please select 0-7.");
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
        System.out.println("4. Assess Tuition / Billing & Apply Grant");
        System.out.println("5. Process Payment");
        System.out.println("6. View Official Record & Check Clearance");
        System.out.println("7. Special Administrative Update");
        System.out.println("0. Exit System");
        System.out.print("Select option: ");
    }

    private void listAllRecords() {
        List<UniversityMember> members = registry.getAllMembers();
        for (int i = 0; i < members.size(); i++) {
            System.out.println(i + ": " + members.get(i).getSummaryLine());
        }
    }

    private void registerNewPerson() {
        System.out.print("Type (1=Undergrad, 2=Grad, 3=Exchange, 4=TA, 5=Auditor): ");
        String type = scanner.nextLine().trim();
        System.out.print("Enter ID: ");
        String id = scanner.nextLine();
        System.out.print("Enter Full Name: ");
        String name = scanner.nextLine();

        try {
            UniversityMember newMember = null;
            switch (type) {
                case "1":
                    System.out.print("Enter Degree Program: ");
                    newMember = new RegularUndergrad(id, name, scanner.nextLine());
                    break;
                case "2":
                    System.out.print("Enter Thesis Topic: ");
                    newMember = new GraduateStudent(id, name, scanner.nextLine());
                    break;
                case "3":
                    System.out.print("Enter Home University: ");
                    String uni = scanner.nextLine();
                    System.out.print("Enter Visa Status (ACTIVE/EXPIRED): ");
                    String visa = scanner.nextLine();
                    newMember = new InternationalExchangeStudent(id, name, uni, visa);
                    break;
                case "4":
                    System.out.print("Enter Assigned Course to Assist: ");
                    newMember = new TeachingAssistant(id, name, scanner.nextLine());
                    break;
                case "5":
                    System.out.print("Enter External Organization: ");
                    newMember = new ExternalAuditor(id, name, scanner.nextLine());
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
        String code = scanner.nextLine();
        int units = 0;
        if (member instanceof Enrollable) {
            units = readInt("Units: ");
            if (units == Integer.MIN_VALUE) return;
        }
        registry.enrollOrAudit(member, code, units);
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
                if (val == Double.NEGATIVE_INFINITY) return;
                grantEligible.applyGrant(val);
                System.out.println("[ASSESSMENT] Updated Amount: PHP " + member.calculateAssessment());
            }
        }
    }

    private void processPayment() {
        UniversityMember member = selectMember();
        if (member == null) return;

        double amt = readDouble("Enter Payment Amount (PHP): ");
        if (amt == Double.NEGATIVE_INFINITY) return;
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
                    String topic = scanner.nextLine();
                    if (registry.updateThesisTopic(target, topic)) {
                        System.out.println("Updated successfully.");
                    }
                    break;
                case "2":
                    System.out.print("New Visa Status (ACTIVE/EXPIRED): ");
                    String visa = scanner.nextLine();
                    if (registry.updateVisaStatus(target, visa)) {
                        System.out.println("Updated successfully.");
                    }
                    break;
                case "3":
                    double stipend = readDouble("New Monthly Stipend: ");
                    if (stipend == Double.NEGATIVE_INFINITY) return;
                    if (registry.updateMonthlyStipend(target, stipend)) {
                        System.out.println("Updated successfully.");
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
        int idx = readInt("Enter Record Index (0 to " + (registry.getMemberCount() - 1) + "): ");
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
            return Double.parseDouble(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            System.out.println("[ERROR] Invalid numeric input.");
            return Double.NEGATIVE_INFINITY;
        }
    }
}
