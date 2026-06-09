package com.casestudy;

import java.util.HashSet;
import java.util.Set;

public class CourseEnrollment {
    public static void main(String[] args) {

        Set<String> cseCourses = new HashSet<>();
        cseCourses.add("Java");
        cseCourses.add("Python");
        cseCourses.add("SQL");
        cseCourses.add("Machine Learning");

        Set<String> eceCourses = new HashSet<>();
        eceCourses.add("Java");
        eceCourses.add("PLSQL");
        eceCourses.add("Embedded Systems");
        eceCourses.add("VLSI");

        // Common Courses
        Set<String> commonCourses = new HashSet<>(cseCourses);
        commonCourses.retainAll(eceCourses);

        // Courses only selected by CSE
        Set<String> cseOnly = new HashSet<>(cseCourses);
        cseOnly.removeAll(eceCourses);

        // Courses only selected by ECE
        Set<String> eceOnly = new HashSet<>(eceCourses);
        eceOnly.removeAll(cseCourses);

        System.out.println("CSE Selected Courses: " + cseCourses);
        System.out.println("ECE Selected Courses: " + eceCourses);
        System.out.println("Common Selected Courses: " + commonCourses);
        System.out.println("Courses Selected Only by CSE: " + cseOnly);
        System.out.println("Courses Selected Only by ECE: " + eceOnly);
    }
}
