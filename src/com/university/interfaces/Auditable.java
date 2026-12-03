package com.university.interfaces;

import java.util.List;

public interface Auditable {
    void addAuditCourse(String courseCode);
    void removeAuditCourse(String courseCode);
    List<String> getAuditedCourses();
}
