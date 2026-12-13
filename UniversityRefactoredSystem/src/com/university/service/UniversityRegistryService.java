package com.university.service;

import com.university.interfaces.Auditable;
import com.university.interfaces.Enrollable;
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
        database.add(new RegularUndergrad("202501236", "Daniel Benedict A. Banks", "BS Information Technology"));
        database.add(new RegularUndergrad("202500674", "Jann Tristan F. Belleza", "BS Information Technology"));
        database.add(new RegularUndergrad("202300809", "Jeremy Adrian A. Eusebio", "BS Information Technology"));
        database.add(new RegularUndergrad("202301017", "Edwin C. Sario II", "BS Information Technology"));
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
        if (member == null) {
            throw new IllegalArgumentException("Member cannot be null.");
        }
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

    public void dropOrRemoveAudit(UniversityMember member, String courseCode) {
        if (member instanceof Enrollable) {
            ((Enrollable) member).dropCourse(courseCode);
        } else if (member instanceof Auditable) {
            ((Auditable) member).removeAuditCourse(courseCode);
        } else {
            System.out.println("[ERROR] This member type cannot drop or remove audit courses.");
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
