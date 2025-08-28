package academicprogram;

import java.util.ArrayList;
import java.util.List;

/**
 * Represents an Academic Program in a Software Engineering Department.
 */
 class AcademicProgram {
    private String name;
    private String description;
    private List<Course> courses;
    private List<Instructor> instructors;

public AcademicProgram() {
        this.courses = new ArrayList<>();
        this.instructors = new ArrayList<>();
    }
    public AcademicProgram(String name, String description) {
        this.name = name;
        this.description = description;
        this.courses = new ArrayList<>();
        this.instructors = new ArrayList<>();
    }

    /**
     * Gets the list of courses in this academic program.
     * @return List of courses
     */
    public List<Course> getCourses() {
        return courses;
    }

    /**
     * Gets the list of instructors in this academic program.
     * @return List of instructors
     */
    public List<Instructor> getInstructors() {
        return instructors;
    }

    /**
     * Calculates the total classroom capacity.
     * @return Total capacity of all classrooms
     */
    public int getTotalClassroomCapacity() {
        int total = 0;
        for (Classroom classroom : getBuildings()) {
            total += classroom.getCapsity();
        }
        return total;
    }

    // Helper methods
    public List<Course> getCourses() {
        return courses;
    }

    public void addCourse(Course course) {
        courses.add(course);
    }

    public void removeCourse(Course course) {
        courses.remove(course);
    }

    public void addInstructor(Instructor instructor) {
        instructors.add(instructor);
    }

    public void removeInstructor(Instructor instructor) {
        instructors.remove(instructor);
    }
}

/**
 * Represents a Course in an academic program.
 */
 class Course {
    private String code;
    private String name;
    private String startTime;
    private String endTime;
    private List<Integer> days;
    private String classroom;
    private List<Instructor> instructors;

public Course() {
    }
    public Course(String code, String name, String startTime, String endTime, List<Integer> days, String classroom, List<Instructor> instructors) {
        this.code = code;
        this.name = name;
        this.startTime = startTime;
        this.endTime = endTime;
        this.days = days;
        this.classroom = classroom;
        this.instructors = instructors;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public String getStartTime() {
        return startTime;
    }

    public String getEndTime() {
        return endTime;
    }

    public List<Integer> getDays() {
        return days;
    }

    public String getClassroom() {
        return classroom;
    }

    public List<Instructor> getInstructors() {
        return instructors;
    }

    public void addStudent(int studentId) {
        // Implementation for adding a student to the course
    }

    public void removeStudent(int studentId) {
        // Implementation for removing a student from the course
    }

    public void addInstructor(Instructor instructor) {
        instructors.add(instructor);
    }

    public void removeInstructor(Instructor instructor) {
        instructors.remove(instructor);
    }

    public void addCourse(Course course) {
        // Implementation for adding a course to itself
    }

    public void removeCourse(Course course) {
        // Implementation for removing a course from itself
    }

    public List<Course> getCourses() {
        return courses;
    }

    public void addCourse(String code, String name, String startTime, String endTime, List<Integer> days, String classroom, List<Instructor> instructors) {
        Course course = new Course(code, name, startTime, endTime, days, classroom, instructors);
        addCourse(course);
    }

    public void removeCourse(String code) {
        // Implementation for removing a course by code
    }

    public void addStudent(String studentId, int grade) {
        // Implementation for adding a student with grade
    }

    public void removeStudent(String studentId) {
        // Implementation for removing a student by id
    }

    public void getStudents() {
        // Get all students in the course
    }

    public void getStudents(String instructorName) {
        // Get all students enrolled in courses taught by the instructor
    }

    public void setStudents(List<Student> students) {
        // Set the students in the course
    }

    public double getAverageGrade() {
        // Calculate and return average grade
    }

    public void setAverageGrade(double average) {
        // Set the average grade
    }

    public int getCoursesPerDay(int day) {
        // Count courses offered on a specific day
    }

    public void setCoursesPerDay(int day, int count) {
        // Set the number of courses for a specific day
    }

    public int getRemainingCapacity() {
        // Calculate remaining capacity
    }

    public void setRemainingCapacity(int remaining) {
        // Set the remaining capacity
    }
}

/**
 * Represents an instructor.
 */
 class Instructor {
    private String name;
    private String surname;
    private String title;
    private String specialty;

public Instructor() {
    }
    public Instructor(String name, String surname, String title, String specialty) {
        this.name = name;
        this.surname = surname;
        this.title = title;
        this.specialty = specialty;
    }

    public String getName() {
        return name;
    }

    public String getSurname() {
        return surname;
    }

    public String getTitle() {
        return title;
    }

    public String getSpecialty() {
        return specialty;
    }

    public void addCourse(String courseCode, int capacityLeft) {
        // Update course capacity
    }

    public void removeCourse(String courseCode) {
        // Remove a course
    }

    public void addStudent(int studentId) {
        // Add a student to the course
    }

    public void removeStudent(int studentId) {
        // Remove a student from the course
    }

    public void updateStudent(String studentId, String grade) {
        // Update a student's grade
    }

    public void addStudent(String studentId, int grade) {
        // Add a student with grade
    }

    public void removeStudent(String studentId) {
        // Remove a student by id
    }

    public void setTranscripts(String studentId) {
        // Set student's transcripts
    }

    public void removeTranscripts(String studentId) {
        // Remove student's transcripts
    }

    public void conductSurvey(int studentId, String question, int rating) {
        // Conduct a survey
    }

    public void setSurveyResults(int question, int averageRating) {
        // Set survey results
    }

    public void getStudents() {
        // Get all students in the instructor's courses
    }

    public void getStudentsByCourse(String courseCode) {
        // Get students in a specific course
    }

    public void setStudents(List<Student> students) {
        // Set the students in the instructor's courses
    }

    public double getAverageGrade() {
        // Calculate and return average grade
    }

    public void setAverageGrade(double average) {
        // Set the average grade
    }

    public int getNumCourses() {
        // Get number of courses
    }

    public void setNumCourses(int numCourses) {
        // Set number of courses
    }

    public int getNumStudents() {
        // Get number of students
    }

    public void setNumStudents(int numStudents) {
        // Set number of students
    }

    public double getAvgOverallGrade() {
        // Calculate average overall grade
    }

    public void setAvgOverallGrade(double avgOverallGrade) {
        // Set average overall grade
    }
}

/**
 * Represents a student.
 */
 class Student {
    private String id;
    private String name;
    private String surname;
    private int grade;

    public Student(String id, String name, String surname) {
        this.id = id;
        this.name = name;
        this.surname = surname;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSurname() {
        return surname;
    }

    public void setSurname(String surname) {
        this.surname = surname;
    }

    public void setGrade(int grade) {
        this.grade = grade;
    }

    public int getGrade() {
        return grade;
    }

    public void addGrade(int grade) {
        // Implementation for adding a grade
    }

    public void removeGrade(int grade) {
        // Implementation for removing a grade
    }

    public void addTranscripts(String courseCode) {
        // Add a transcript for a course
    }

    public void removeTranscripts(String courseCode) {
        // Remove a transcript for a course
    }

    public void conductSurvey(int rating) {
        // Conduct a survey
    }

    public void setSurveyResults(int rating) {
        // Set survey results
    }

    public void getGrades() {
        // Get all grades
    }

    public void getGrades(String courseCode) {
        // Get grades for a specific course
    }

    public void setGrades(List<Integer> grades) {
        // Set grades
    }

    public void addCourse(String courseCode, int capacityLeft) {
        // Add a course to the student's enrollment
    }

    public void removeCourse(String courseCode) {
        // Remove a course enrollment
    }

    public void addStudent() {
        // Add a student to the academic program
    }

    public void removeStudent(String id) {
        // Remove a student from the academic program
    }

    public void getEnrollments() {
        // Get all enrollments
    }

    public void getEnrollments(String courseCode) {
        // Get enrollments for a specific course
    }

    public void setEnrollments(List enrollments) {
        // Set enrollments
    }
}
/*=== COMPILE LOG ===
2025-06-29 18:05:53
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R6_AcademicProgram_sample1\src\FJC.java:51: 错误: 已在类 AcademicProgram中定义了方法 getCourses()
    public List<Course> getCourses() {
                        ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R6_AcademicProgram_sample1\src\FJC.java:44: 错误: 找不到符号
        for (Classroom classroom : getBuildings()) {
                                   ^
  符号:   方法 getBuildings()
  位置: 类 AcademicProgram
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R6_AcademicProgram_sample1\src\FJC.java:44: 错误: 找不到符号
        for (Classroom classroom : getBuildings()) {
             ^
  符号:   类 Classroom
  位置: 类 AcademicProgram
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R6_AcademicProgram_sample1\src\FJC.java:147: 错误: 找不到符号
        return courses;
               ^
  符号:   变量 courses
  位置: 类 Course
4 个错误
=== END COMPILE LOG ===*/
