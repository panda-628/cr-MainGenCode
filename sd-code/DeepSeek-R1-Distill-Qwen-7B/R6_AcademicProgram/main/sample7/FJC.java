package academic program;

import java.util.ArrayList;
import java.util.List;

/**
 * Represents an academic program with courses, instructors, and students.
 */
 class AcademicProgram {
    private final int id;
    private final String name;
    private List<Course> courses;
    private int totalCapacity;

public AcademicProgram() {
        this.courses = new ArrayList<>();
        this.totalCapacity = 0;
    }
    public AcademicProgram(int id, String name) {
        this.id = id;
        this.name = name;
        this.courses = new ArrayList<>();
        this.totalCapacity = 0;
    }

    /**
     * Gets the id of the academic program.
     * @return the id
     */
    public int getId() {
        return id;
    }

    /**
     * Gets the name of the academic program.
     * @return the name
     */
    public String getName() {
        return name;
    }

    /**
     * Gets the list of courses in the academic program.
     * @return the list of courses
     */
    public List<Course> getCourses() {
        return courses;
    }

    /**
     * Gets the total capacity of all classrooms in the academic program.
     * @return the total capacity
     */
    public int getTotalCapacity() {
        return totalCapacity;
    }

    /**
     * Sets the total capacity of the academic program based on classrooms.
     * @param capacity the total capacity
     */
    public void setTotalCapacity(int capacity) {
        totalCapacity = capacity;
    }

    /**
     * Adds a course to the academic program.
     * @param course the course to add
     */
    public void addCourse(Course course) {
        courses.add(course);
    }

    /**
     * Removes a course from the academic program.
     * @param course the course to remove
     */
    public void removeCourse(Course course) {
        courses.remove(course);
    }
}

/**
 * Represents a course with its schedule and enrolled students.
 */
 class Course {
    private final String name;
    private final String code;
    private int start;
    private int end;
    private List<Integer> days;
    private Classroom classroom;
    private List<Instructor> instructors;
    private int enrolledStudents;
    private double averageGrade;

public Course() {
        this.enrolledStudents = 0;
        this.averageGrade = 0.0;
    }
    public Course(String name, String code, int start, int end, List<Integer> days, Classroom classroom, List<Instructor> instructors) {
        this.name = name;
        this.code = code;
        this.start = start;
        this.end = end;
        this.days = days;
        this.classroom = classroom;
        this.instructors = instructors;
        this.enrolledStudents = 0;
        this.averageGrade = 0.0;
    }

    /**
     * Gets the name of the course.
     * @return the name
     */
    public String getName() {
        return name;
    }

    /**
     * Gets the code of the course.
     * @return the code
     */
    public String getCode() {
        return code;
    }

    /**
     * Gets the start time of the course.
     * @return the start time
     */
    public int[start] {
        return start;
    }

    /**
     * Gets the end time of the course.
     * @return the end time
     */
    public int[end] {
        return end;
    }

    /**
     * Gets the list of days the course is offered.
     * @return the list of days
     */
    public List<Integer>[days] {
        return days;
    }

    /**
     * Gets the classroom for the course.
     * @return the classroom
     */
    public Classroom getClassroom() {
        return classroom;
    }

    /**
     * Gets the list of instructors for the course.
     * @return the list of instructors
     */
    public List<Instructor>[instructors] {
        return instructors;
    }

    /**
     * Gets the number of students enrolled in the course.
     * @return the number of enrolled students
     */
    public int getEnrolledStudents() {
        return enrolledStudents;
    }

    /**
     * Sets the number of students enrolled in the course.
     * @param enrolledStudents the new number of students
     */
    public void setEnrolledStudents(int enrolledStudents) {
        this.enrolledStudents = enrolledStudents;
    }

    /**
     * Gets the average grade of students in the course.
     * @return the average grade
     */
    public double getAverageGrade() {
        return averageGrade;
    }

    /**
     * Sets the average grade of students in the course.
     * @param averageGrade the new average grade
     */
    public void setAverageGrade(double averageGrade) {
        this.averageGrade = averageGrade;
    }

    /**
     * Adds a student to the course.
     * @param student the student to add
     */
    public void addStudent(Student student) {
        // Implementation to add student to course
    }

    /**
     * Removes a student from the course.
     * @param student the student to remove
     */
    public void removeStudent(Student student) {
        // Implementation to remove student from course
    }

    /**
     * Updates the average grade for the course.
     * @param student the student whose grade is being updated
     * @param grade the new grade
     */
    public void updateGrade(Student student, double grade) {
        // Implementation to update grade
    }

    /**
     * Adds a transcript for the student's grade in the course.
     * @param student the student
     * @param grade the grade
     */
    public void addTranscript(Student student, double grade) {
        // Implementation to add transcript
    }
}

/**
 * Represents an instructor with their teaching specialty.
 */
 class Instructor {
    private final String name;
    private final String surname;
    private final String title;
    private final String specialty;
    private List<Course> courses;
    private int enrolledStudents;
    private int remaining_quota;

public Instructor() {
        this.courses = new ArrayList<>();
        this.enrolledStudents = 0;
        this.remaining_quota = 0;
    }
    public Instructor(String name, String surname, String title, String specialty) {
        this.name = name;
        this.surname = surname;
        this.title = title;
        this.specialty = specialty;
        this.courses = new ArrayList<>();
        this.enrolledStudents = 0;
        this.remaining_quota = 0;
    }

    /**
     * Gets the name of the instructor.
     * @return the name
     */
    public String getName() {
        return name;
    }

    /**
     * Gets the surname of the instructor.
     * @return the surname
     */
    public String getSurname() {
        return surname;
    }

    /**
     * Gets the title of the instructor.
     * @return the title
     */
    public String getTitle() {
        return title;
    }

    /**
     * Gets the specialty of the instructor.
     * @return the specialty
     */
    public String getSpecialty() {
        return specialty;
    }

    /**
     * Gets the list of courses the instructor teaches.
     * @return the list of courses
     */
    public List<Course>[courses] {
        return courses;
    }

    /**
     * Adds a course to the instructor's list.
     * @param course the course to add
     */
    public void addCourse(Course course) {
        courses.add(course);
    }

    /**
     * Removes a course from the instructor's list.
     * @param course the course to remove
     */
    public void removeCourse(Course course) {
        courses.remove(course);
    }

    /**
     * Gets the number of students enrolled in all courses.
     * @return the total number of students
     */
    public int getTotalEnrolledStudents() {
        int total = 0;
        for (Course course : courses) {
            total += course.getEnrolledStudents();
        }
        return total;
    }

    /**
     * Gets the remaining quota for all courses.
     * @return the remaining quota
     */
    public int getRemainingQuota() {
        int total = 0;
        for (Course course : courses) {
            total += course.getCapacity() - course.getEnrolledStudents();
        }
        return total;
    }
}

/**
 * Represents a student with their enrolled courses and transcript.
 */
 class Student {
    private final String id;
    private String name;
    private String email;
    private List<Course> enrolledCourses;
    private List<Transcript> transcripts;

public Student() {
        this.enrolledCourses = new ArrayList<>();
    }
    public Student(String id, String name, String email) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.enrolledCourses = new ArrayList<>();
        this transcriptions = new ArrayList<>();
    }

    /**
     * Gets the id of the student.
     * @return the id
     */
    public String getId() {
        return id;
    }

    /**
     * Gets the name of the student.
     * @return the name
     */
    public String getName() {
        return name;
    }

    /**
     * Gets the email of the student.
     * @return the email
     */
    public String getEmail() {
        return email;
    }

    /**
     * Enrolls the student in a course.
     * @param course the course to enroll in
     */
    public void enroll(Course course) {
        enrolledCourses.add(course);
    }

    /**
     * Drops the student from a course.
     * @param course the course to drop
     */
    public void drop(Course course) {
        enrolledCourses.remove(course);
    }

    /**
     * Adds a grade for a course.
     * @param course the course
     * @param grade the grade to add
     */
    public void addGrade(Course course, double grade) {
        // Implementation to add grade
    }

    /**
     * Generates a transcript for the student.
     * @param transcript the transcript
     */
    public void generateTranscript() {
        // Implementation to generate transcript
    }
}

/**
 * Represents a transcript of a student's grades.
 */
 class Transcript {
    private final Student student;
    private final Course course;
    private double grade;

public Transcript() {
    }
    public Transcript(Student student, Course course, double grade) {
        this.student = student;
        this.course = course;
        this.grade = grade;
    }

    /**
     * Gets the student's name.
     * @return the student's name
     */
    public String getStudentName() {
        return student.getName();
    }

    /**
     * Gets the course's name.
     * @return the course's name
     */
    public String getCOURSEName() {
        return course.getName();
    }

    /**
     * Gets the grade.
     * @return the grade
     */
    public double getGrade() {
        return grade;
    }
}
/*=== COMPILE LOG ===
2025-06-29 18:05:54
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R6_AcademicProgram_sample7\src\FJC.java:1: 错误: 需要';'
package academic program;
                ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R6_AcademicProgram_sample7\src\FJC.java:125: 错误: 需要']'
    public int[start] {
               ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R6_AcademicProgram_sample7\src\FJC.java:125: 错误: 需要';'
    public int[start] {
                    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R6_AcademicProgram_sample7\src\FJC.java:133: 错误: 需要']'
    public int[end] {
               ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R6_AcademicProgram_sample7\src\FJC.java:133: 错误: 需要';'
    public int[end] {
                  ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R6_AcademicProgram_sample7\src\FJC.java:141: 错误: 需要']'
    public List<Integer>[days] {
                         ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R6_AcademicProgram_sample7\src\FJC.java:141: 错误: 需要';'
    public List<Integer>[days] {
                             ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R6_AcademicProgram_sample7\src\FJC.java:157: 错误: 需要']'
    public List<Instructor>[instructors] {
                            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R6_AcademicProgram_sample7\src\FJC.java:157: 错误: 需要';'
    public List<Instructor>[instructors] {
                                       ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R6_AcademicProgram_sample7\src\FJC.java:286: 错误: 需要']'
    public List<Course>[courses] {
                        ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R6_AcademicProgram_sample7\src\FJC.java:286: 错误: 需要';'
    public List<Course>[courses] {
                               ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R6_AcademicProgram_sample7\src\FJC.java:346: 错误: 不是语句
        this transcriptions = new ArrayList<>();
        ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R6_AcademicProgram_sample7\src\FJC.java:346: 错误: 需要';'
        this transcriptions = new ArrayList<>();
            ^
13 个错误
=== END COMPILE LOG ===*/
