package com.university.model;

import com.university.interfaces.Enrollable;
import com.university.interfaces.GrantEligible;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public abstract class AcademicStudent extends UniversityMember implements Enrollable, GrantEligible {
    private final Map<String, Integer> enrolledCourses = new LinkedHashMap<>();
    private int totalUnits = 0;

    protected AcademicStudent(String id, String fullName) {
        super(id, fullName);
    }

    protected abstract int getMaxUnitLoad();

    protected boolean canEnroll() {
        return true;
    }

    @Override
    public void enrollCourse(String courseCode, int units) {
        if (courseCode == null || courseCode.trim().isEmpty()) {
            System.out.println("[ERROR] Course code cannot be blank.");
            return;
        }
        if (units <= 0) {
            System.out.println("[ERROR] Course units must be positive.");
            return;
        }
        if (!canEnroll()) {
            return;
        }
        String normalizedCode = courseCode.trim().toUpperCase();
        if (enrolledCourses.containsKey(normalizedCode)) {
            System.out.println("[WARN] Already enrolled in " + normalizedCode + ".");
            return;
        }
        if (totalUnits + units > getMaxUnitLoad()) {
            System.out.println("[ERROR] Max unit load (" + getMaxUnitLoad() + ") exceeded for " + getFullName());
            return;
        }
        enrolledCourses.put(normalizedCode, units);
        totalUnits += units;
        System.out.println("[ENROLL] Added " + normalizedCode + " (" + units + "u) to " + getFullName());
    }

    @Override
    public void dropCourse(String courseCode) {
        if (courseCode == null || courseCode.trim().isEmpty()) {
            System.out.println("[WARN] Course code cannot be blank.");
            return;
        }
        String normalizedCode = courseCode.trim().toUpperCase();
        Integer removedUnits = enrolledCourses.remove(normalizedCode);
        if (removedUnits != null) {
            totalUnits -= removedUnits;
            System.out.println("[DROP] Dropped " + normalizedCode + " (" + removedUnits + "u) for " + getFullName());
        } else {
            System.out.println("[WARN] Course " + normalizedCode + " not found.");
        }
    }

    @Override
    public int getTotalUnits() {
        return totalUnits;
    }

    @Override
    public List<String> getCourses() {
        List<String> formatted = new ArrayList<>();
        for (Map.Entry<String, Integer> entry : enrolledCourses.entrySet()) {
            formatted.add(entry.getKey() + " (" + entry.getValue() + "u)");
        }
        return Collections.unmodifiableList(formatted);
    }
}
