package com.university.interfaces;

import java.util.List;

public interface Enrollable {
    void enrollCourse(String courseCode, int units);
    void dropCourse(String courseCode);
    int getTotalUnits();
    List<String> getCourses();
}
