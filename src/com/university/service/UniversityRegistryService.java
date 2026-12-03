package com.university.service;

import com.university.interfaces.Auditable;
import com.university.interfaces.Enrollable;
import com.university.model.ExternalAuditor;
import com.university.model.GraduateStudent;
import com.university.model.InternationalExchangeStudent;
import com.university.model.RegularUndergrad;
import com.university.model.TeachingAssistant;
import com.university.model.UniversityMember;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class UniversityRegistryService {
    private final List<UniversityMember> database = new ArrayList<>();

    public UniversityRegistryService() {
        seedInitialData();
    }

    private void seedInitialData() {
        database.add(new RegularUndergrad("2026-001", "Maria Santos", "BS Information Technology"));
        database.add(new GraduateStudent("2026-002", "Juan Dela Cruz", "AI in Distributed Systems"));
        database.add(new InternationalExchangeStudent("2026-003", "Kenji Takahashi", "Tokyo Tech", "ACTIVE"));
        database.add(new TeachingAssistant("2026-004", "Elena Reyes", "CS101 - Intro to Programming"));
        database.add(new ExternalAuditor("2026-005", "Carlos Mendoza", "Department of Science and Tech"));
    }

    public List<UniversityMember> getAllMembers() {
        return Collections.unmodifiableList(database);
    }

    public int getMemberCount() {
        return database.size();
    }

    public UniversityMember getMember(int index) {
        if (index < 0 || index >= database.size()) {
            return null;
        }
        return database.get(index);
    }

    public void registerMember(UniversityMember member) {
        member.registerToSystem();
        database.add(member);
    }

    public void enrollOrAudit(UniversityMember member, String courseCode, int units) {
        if (member instanceof Enrollable) {
            ((Enrollable) member).enrollCourse(courseCode, units);
        } else if (member instanceof Auditable) {
            ((Auditable) member).addAuditCourse(courseCode);
        } else {
            System.out.println("[ERROR] This member type cannot enroll or audit courses.");
        }
    }

    public boolean updateThesisTopic(UniversityMember target, String newTopic) {
        if (!(target instanceof GraduateStudent)) {
            System.out.println("[ERROR] Selected record is not a Graduate Student.");
            return false;
        }
        ((GraduateStudent) target).setThesisTopic(newTopic);
        return true;
    }

    public boolean updateVisaStatus(UniversityMember target, String newVisaStatus) {
        if (!(target instanceof InternationalExchangeStudent)) {
            System.out.println("[ERROR] Selected record is not an International Exchange Student.");
            return false;
        }
        ((InternationalExchangeStudent) target).setVisaStatus(newVisaStatus);
        return true;
    }

    public boolean updateMonthlyStipend(UniversityMember target, double newStipend) {
        if (!(target instanceof TeachingAssistant)) {
            System.out.println("[ERROR] Selected record is not a Teaching Assistant.");
            return false;
        }
        ((TeachingAssistant) target).setMonthlyStipend(newStipend);
        return true;
    }
}
