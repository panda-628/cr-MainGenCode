package academicprogram;

import java.util.ArrayList;
import java.util.List;

/**
 * Represents an academic program with courses, instructors, and student enrollment.
 */
 class AcademicProgram {
    private List<Course> courses;
    private List<Instructor> instructors;
    private List<Classroom> classrooms;

    public AcademicProgram() {
        this.courses = new ArrayList<>();
        this.instructors = new ArrayList<>();
        this.classrooms = new ArrayList<>();
    }

    /**
     * Gets the total capacity of all classrooms used in the program.
     * @return The total classroom capacity.
     */
    public int getTotalClassroomCapacity() {
        int total = 0;
        for (Classroom classroom : classrooms) {
            total += classroom.getCapacity();
        }
        return total;
    }

    /**
     * Gets the number of students enrolled in all courses of a specific instructor.
     * @param instructor The instructor whose courses to query.
     * @return The total number of students.
     */
    public int numberOfStudentsInInstructorCourses(Instructor instructor) {
        int totalStudents = 0;
        for (Course course : instructor.getCourses()) {
            totalStudents += course.getEnrolledStudents().size();
        }
        return totalStudents;
    }

    /**
     * Gets the average student grade in a course of an academic program.
     * @param course The course for which to calculate the average grade.
     * @return The average grade of students in the course.
     */
    public double averageStudentGrade(Course course) {
        if (course.getEnrolledStudents().isEmpty()) {
            throw new IllegalArgumentException("No students enrolled in this course.");
        }
        double sum = 0;
        int count = 0;
        for (Student student : course.getEnrolledStudents()) {
            sum += student.getGrade();
            count++;
        }
        return sum / count;
    }

    /**
     * Gets the number of courses taught on a specific day.
     * @param day The day of the week to query.
     * @return The number of courses taught on the specified day.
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

    /**
     * Gets the remaining quota for all courses of a specific instructor.
     * @param instructor The instructor whose courses to query.
     * @return The total remaining quota across all courses.
     */
    public int instructorCoursesRemainingQuota(Instructor instructor) {
        int remaining = 0;
        for (Course course : instructor.getCourses()) {
            if (course.getCapacity() > course.getEnrolledStudents().size()) {
                remaining += course.getCapacity() - course.getEnrolledStudents().size();
            }
        }
        return remaining;
    }

    /**
     * Adds a student to a course.
     * @param course The course where the student will be enrolled.
     * @param student The student to enroll.
     */
    public void addStudentToCourse(Course course, Student student) {
        course.addStudent(student);
    }

    /**
     * Removes a student from a course.
     * @param course The course where the student will be removed.
     * @param student The student to remove.
     */
    public void removeStudentFromCourse(Course course, Student student) {
        course.removeStudent(student);
    }

    /**
     * Gets the list of students enrolled in a course.
     * @param course The course to query.
     * @return The list of enrolled students.
     */
    public List<Student> getEnrolledStudents(Course course) {
        return course.getEnrolledStudents();
    }

    /**
     * Adds a course to the academic program.
     * @param course The course to add.
     */
    public void addCourse(Course course) {
        courses.add(course);
    }

    /**
     * Removes a course from the academic program.
     * @param course The course to remove.
     */
    public void removeCourse(Course course) {
        courses.remove(course);
    }

    /**
     * Gets the list of courses in the academic program.
     * @return The list of courses.
     */
    public List<Course> getCourses() {
        return courses;
    }

    /**
     * Gets the list of instructors in the academic program.
     * @return The list of instructors.
     */
    public List<Instructor> getInstructors() {
        return instructors;
    }

    /**
     * Gets the list of classrooms in the academic program.
     * @return The list of classrooms.
     */
    public List<Classroom> getClassrooms() {
        return classrooms;
    }
}

package academicprogram;

import java.util.ArrayList;
import java.util.List;

/**
 * Represents a course with its enrolled students, days, and related instructors.
 */
 class Course {
    private String name;
    private String code;
    private String start;
    private String end;
    private String[] days;
    private Classroom classroom;
    private List<Instructor> instructors;
    private List<Student> enrolledStudents;
    private double[] grades;

    public Course() {
        this.name = "";
        this.code = "";
        this.start = "";
        this.end = "";
        this.days = new String[0];
        this.classroom = null;
        this.instructors = new ArrayList<>();
        this.enrolledStudents = new ArrayList<>();
        this.grades = new double[0];
    }

    public Course(String name, String code, String start, String end, String[] days, Classroom classroom, List<Instructor> instructors) {
        this.name = name;
        this.code = code;
        this.start = start;
        this.end = end;
        this.days = days;
        this.classroom = classroom;
        this.instructors = instructors;
        this.enrolledStudents = new ArrayList<>();
        this.grades = new double[0];
    }

    public void addStudent(Student student) {
        enrolledStudents.add(student);
        grades = addGrade(student.getGrade());
    }

    public void removeStudent(Student student) {
        enrolledStudents.remove(student);
        grades = removeGrade(student.getGrade());
    }

    public List<Student> getEnrolledStudents() {
        return enrolledStudents;
    }

    public void calculateGradeAverage() {
        if (enrolledStudents.isEmpty()) {
            throw new IllegalArgumentException("No students enrolled in this course.");
        }
        double sum = 0;
        int count = 0;
        for (double grade : grades) {
            sum += grade;
            count++;
        }
        return sum / count;
    }

    private double[] addGrade(double grade) {
        double[] newGrades = new double[enrolledStudents.size() + 1];
        newGrades[0] = grade;
        System.arraycopy(grades, 0, newGrades, 1, grades.length);
        return newGrades;
    }

    private double[] removeGrade(double grade) {
        double[] newGrades = new double[enrolledStudents.size() - 1];
        for (int i = 0; i < newGrades.length; i++) {
            newGrades[i] = grades[i];
        }
        return newGrades;
    }

    public String getName() {
        return name;
    }

    public String getCode() {
        return code;
    }

    public String[] getDays() {
        return days;
    }

    public String getWidth() {
        return classroom.getWidth();
    }

    public String getHeight() {
        return classroom.getHeight();
    }

    public String getStart() {
        return start;
    }

    public String getEnd() {
        return end;
    }

    public String[] getDays() {
        return days;
    }

    public void setStart(String start) {
        this.start = start;
    }

    public void setEnd(String end) {
        this.end = end;
    }

    public void setDays(String[] days) {
        this.days = days;
    }

    public void setClassroom(Classroom classroom) {
        this.classroom = classroom;
    }

    public void setInstructors(List<Instructor> instructors) {
        this.instructors = instructors;
    }

    public void setEnrolledStudents(List<Student> enrolledStudents) {
        this.enrolledStudents = enrolledStudents;
    }

    public void setGrades(double[] grades) {
        this.grades = grades;
    }
}

package academicprogram;

import java.util.ArrayList;
import java.util.List;

/**
 * Represents an instructor with their specialty and courses.
 */
 class Instructor {
    private String name;
    private String surname;
    private String title;
    private String specialty;
    private List<Course> courses;

    public Instructor() {
        this.name = "";
        this.surname = "";
        this.title = "";
        this.specialty = "";
        this.courses = new ArrayList<>();
    }

    public Instructor(String name, String surname, String title, String specialty, List<Course> courses) {
        this.name = name;
        this.surname = surname;
        this.title = title;
        this.specialty = specialty;
        this.courses = courses;
    }

    public void addCourse(Course course) {
        courses.add(course);
    }

    public void removeCourse(Course course) {
        courses.remove(course);
    }

    public List<Course> getCourses() {
        return courses;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setSurname(String surname) {
        this.surname = surname;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setSpecialty(String specialty) {
        this.specialty = specialty;
    }

    public void setCourses(List<Course> courses) {
        this.courses = courses;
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

    public String[] getCourses() {
        return courses.toArray(new Course[0]);
    }
}

package academicprogram;

import java.util.ArrayList;
import java.util.List;

/**
 * Represents a classroom with its capacity and location.
 */
 class Classroom {
    private int capacity;
    private String floor;
    private String block;
    private String classroomId;
    private String classroomCode;

    public Classroom() {
        this.capacity = 0;
        this.floor = "";
        this.block = "";
        this.classroomId = "";
        this.classroomCode = "";
    }

    public Classroom(int capacity, String floor, String block, String classroomId, String classroomCode) {
        this.capacity = capacity;
        this.floor = floor;
        this.block = block;
        this.classroomId = classroomId;
        this.classroomCode = classroomCode;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    public void setFloor(String floor) {
        this.floor = floor;
    }

    public void setBlock(String block) {
        this.block = block;
    }

    public void setClassroomId(String classroomId) {
        this.classroomId = classroomId;
    }

    public void setClassroomCode(String classroomCode) {
        this.classroomCode = classroomCode;
    }

    public int getCapacity() {
        return capacity;
    }

    public String getFloor() {
        return floor;
    }

    public String getBlock() {
        return block;
    }

    public String getClassroomId() {
        return classroomId;
    }

    public String getClassroomCode() {
        return classroomCode;
    }

    public String toString() {
        return String.format("Classroom ID: %s, Code: %s, Capacity: %d, Floor: %s, Block: %s",
                classroomId, classroomCode, capacity, floor, block);
    }
}
/*=== COMPILE LOG ===
2025-06-29 18:06:01
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R6_AcademicProgram_sample10\src\FJC.java:161: 错误: 需要 class、interface、enum 或 record
package academicprogram;
^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R6_AcademicProgram_sample10\src\FJC.java:163: 错误: 需要 class、interface、enum 或 record
import java.util.ArrayList;
^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R6_AcademicProgram_sample10\src\FJC.java:164: 错误: 需要 class、interface、enum 或 record
import java.util.List;
^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R6_AcademicProgram_sample10\src\FJC.java:307: 错误: 需要 class、interface、enum 或 record
package academicprogram;
^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R6_AcademicProgram_sample10\src\FJC.java:309: 错误: 需要 class、interface、enum 或 record
import java.util.ArrayList;
^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R6_AcademicProgram_sample10\src\FJC.java:310: 错误: 需要 class、interface、enum 或 record
import java.util.List;
^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R6_AcademicProgram_sample10\src\FJC.java:391: 错误: 需要 class、interface、enum 或 record
package academicprogram;
^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R6_AcademicProgram_sample10\src\FJC.java:393: 错误: 需要 class、interface、enum 或 record
import java.util.ArrayList;
^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R6_AcademicProgram_sample10\src\FJC.java:394: 错误: 需要 class、interface、enum 或 record
import java.util.List;
^
9 个错误
=== END COMPILE LOG ===*/
