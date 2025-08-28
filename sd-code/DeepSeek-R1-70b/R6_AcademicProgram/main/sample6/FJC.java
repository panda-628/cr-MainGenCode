package com.academicprogram;

import java.util.ArrayList;
import java.util.List;

/**
 * Represents an academic program with courses and related data.
 */
 class AcademicProgram {
    private List<Course> courses;

    public AcademicProgram() {
        this.courses = new ArrayList<>();
    }

    public List<Course> getCourses() {
        return courses;
    }

    public void setCourses(List<Course> courses) {
        this.courses = courses;
    }

    /**
     * Calculate the total capacity of all classrooms used in the academic program.
     * @return The total capacity of all classrooms.
     */
    public int totalClassroomCapacity() {
        int totalCapacity = 0;
        for (Course course : courses) {
            totalCapacity += course.getClassroom().getCapacity();
        }
        return totalCapacity;
    }

    /**
     * Find the number of courses taught on a specific day in the academic program.
     * @param day The day to check for courses.
     * @return The number of courses on the specified day.
     */
    public int coursesOnSpecificDay(String day) {
        int count = 0;
        for (Course course : courses) {
            if (course.getDays().contains(day)) {
                count++;
            }
        }
        return count;
    }
}

/**
 * Represents a course with its properties and methods.
 */
class Course {
    private String name;
    private String code;
    private String startTime;
    private String endTime;
    private List<String> days;
    private Classroom classroom;
    private List<Instructor> instructors;
    private int quota;
    private int enrolledStudents;
    private List<Student> students;
    private List<Double> studentGrades;

public Course() {
        this.instructors = new ArrayList<>();
        this.enrolledStudents = 0;
        this.students = new ArrayList<>();
        this.studentGrades = new ArrayList<>();
    }
    public Course(String name, String code, String startTime, String endTime, List<String> days, Classroom classroom, int quota) {
        this.name = name;
        this.code = code;
        this.startTime = startTime;
        this.endTime = endTime;
        this.days = days;
        this.classroom = classroom;
        this.instructors = new ArrayList<>();
        this.quota = quota;
        this.enrolledStudents = 0;
        this.students = new ArrayList<>();
        this.studentGrades = new ArrayList<>();
    }

    // Getters and Setters
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getCode() { return code; }
    public void setCode(String code) { this.code = code; }
    public String getStartTime() { return startTime; }
    public void setStartTime(String startTime) { this.startTime = startTime; }
    public String getEndTime() { return endTime; }
    public void setEndTime(String endTime) { this.endTime = endTime; }
    public List<String> getDays() { return days; }
    public void setDays(List<String> days) { this.days = days; }
    public Classroom getClassroom() { return classroom; }
    public void setClassroom(Classroom classroom) { this.classroom = classroom; }
    public List<Instructor> getInstructors() { return instructors; }
    public void setInstructors(List<Instructor> instructors) { this.instructors = instructors; }
    public int getQuota() { return quota; }
    public void setQuota(int quota) { this.quota = quota; }
    public int getEnrolledStudents() { return enrolledStudents; }
    public void setEnrolledStudents(int enrolledStudents) { this.enrolledStudents = enrolledStudents; }
    public List<Student> getStudents() { return students; }
    public void setStudents(List<Student> students) { this.students = students; }
    public List<Double> getStudentGrades() { return studentGrades; }
    public void setStudentGrades(List<Double> studentGrades) { this.studentGrades = studentGrades; }

    /**
     * Adds a student to the course if there is remaining quota.
     * @param student The student to enroll.
     * @return true if enrollment is successful, false otherwise.
     */
    public boolean addStudent(Student student) {
        if (enrolledStudents < quota) {
            students.add(student);
            enrolledStudents++;
            return true;
        }
        return false;
    }

    /**
     * Removes a student from the course.
     * @param student The student to drop.
     * @return true if removal is successful, false otherwise.
     */
    public boolean removeStudent(Student student) {
        if (students.remove(student)) {
            enrolledStudents--;
            return true;
        }
        return false;
    }

    /**
     * Adds a grade for a student in this course.
     * @param grade The grade to add.
     */
    public void addStudentGrade(double grade) {
        studentGrades.add(grade);
    }

    /**
     * Calculate the average grade of students in this course.
     * @return The average grade, or 0 if no grades are present.
     */
    public double calculateAverageGrade() {
        if (studentGrades.isEmpty()) {
            return 0.0;
        }
        double sum = 0;
        for (double grade : studentGrades) {
            sum += grade;
        }
        return sum / studentGrades.size();
    }
}

/**
 * Represents a classroom with its properties.
 */
class Classroom {
    private String id;
    private int capacity;
    private int floor;
    private String block;

public Classroom() {
    }
    public Classroom(String id, int capacity, int floor, String block) {
        this.id = id;
        this.capacity = capacity;
        this.floor = floor;
        this.block = block;
    }

    // Getters and Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public int getCapacity() { return capacity; }
    public void setCapacity(int capacity) { this.capacity = capacity; }
    public int getFloor() { return floor; }
    public void setFloor(int floor) { this.floor = floor; }
    public String getBlock() { return block; }
    public void setBlock(String block) { this.block = block; }
}

/**
 * Represents an instructor with their properties and methods.
 */
class Instructor {
    private String name;
    private String surname;
    private String title;
    private String specialty;
    private List<Course> courses;

public Instructor() {
        this.courses = new ArrayList<>();
    }
    public Instructor(String name, String surname, String title, String specialty) {
        this.name = name;
        this.surname = surname;
        this.title = title;
        this.specialty = specialty;
        this.courses = new ArrayList<>();
    }

    // Getters and Setters
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getSurname() { return surname; }
    public void setSurname(String surname) { this.surname = surname; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getSpecialty() { return specialty; }
    public void setSpecialty(String specialty) { this.specialty = specialty; }
    public List<Course> getCourses() { return courses; }
    public void setCourses(List<Course> courses) { this.courses = courses; }

    /**
     * Adds a course to the instructor's list.
     * @param course The course to add.
     */
    public void addCourse(Course course) {
        courses.add(course);
        course.getInstructors().add(this);
    }

    /**
     * Removes a course from the instructor's list.
     * @param course The course to remove.
     */
    public void removeCourse(Course course) {
        courses.remove(course);
        course.getInstructors().remove(this);
    }

    /**
     * Calculate the number of students enrolled in all of this instructor's courses.
     * @return The total number of students.
     */
    public int getNumberOfStudents() {
        int totalStudents = 0;
        for (Course course : courses) {
            totalStudents += course.getEnrolledStudents();
        }
        return totalStudents;
    }

    /**
     * Calculate the remaining quota for all courses of this instructor.
     * @return The total remaining quota.
     */
    public int getRemainingQuota() {
        int remaining = 0;
        for (Course course : courses) {
            remaining += (course.getQuota() - course.getEnrolledStudents());
        }
        return remaining;
    }
}

/**
 * Represents a student with basic properties.
 */
class Student {
    private String name;
    private String surname;
    private String studentId;

public Student() {
    }
    public Student(String name, String surname, String studentId) {
        this.name = name;
        this.surname = surname;
        this.studentId = studentId;
    }

    // Getters and Setters
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getSurname() { return surname; }
    public void setSurname(String surname) { this.surname = surname; }
    public String getStudentId() { return studentId; }
    public void setStudentId(String studentId) { this.studentId = studentId; }
}
/*=== COMPILE LOG ===
2025-06-29 22:11:25
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
