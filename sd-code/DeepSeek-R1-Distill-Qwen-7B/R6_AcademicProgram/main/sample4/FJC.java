package academicprogram;

import java.util.ArrayList;
import java.util.List;

/**
 * Represents an Academic Program with courses, instructors, and students.
 */
 class AcademicProgram {
    private final List<Course> courses;
    private final List<Instructor> instructors;
    private final List<Student> students;
    private final List<Room> classrooms;

    public AcademicProgram() {
        this.courses = new ArrayList<>();
        this.instructors = new ArrayList<>();
        this.students = new ArrayList<>();
        this.classrooms = new ArrayList<>();
    }

    /**
     * Adds a new course to the academic program.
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
     * Gets all classrooms used in the academic program.
     * @return A list of classrooms.
     */
    public List<Room> getClassrooms() {
        return classrooms;
    }

    /**
     * Sets the classrooms for the academic program.
     * @param classrooms The new list of classrooms.
     */
    public void setClassrooms(List<Room> classrooms) {
        this.classrooms = classrooms;
    }

    /**
     * Gets all students enrolled in the academic program.
     * @return A list of students.
     */
    public List<Student> getStudents() {
        return students;
    }

    /**
     * Sets the students for the academic program.
     * @param students The new list of students.
     */
    public void setStudents(List<Student> students) {
        this.students = students;
    }

    /**
     * Calculates the total capacity of all classrooms in the academic program.
     * @return The total capacity.
     */
    public int-totalClassroomCapacity() {
        int total = 0;
        for (Room room : classrooms) {
            total += room.getCapacity();
        }
        return total;
    }

    /**
     * Determines the total number of students enrolled in all courses of a specific instructor.
     * @param instructor The instructor whose courses to query.
     * @return The total number of students.
     */
    public int-instructorCourseStudentCount(Instructor instructor) {
        int count = 0;
        for (Course course : courses) {
            if (course.getInstructors().contains(instructor)) {
                count += course.getEnrolledStudentCount();
            }
        }
        return count;
    }

    /**
     * Calculates the average student grade in a course within an academic program.
     * @param course The course to query.
     * @return The average grade or 0 if no students are enrolled.
     */
    public double-courseAverageGrade(Course course) {
        List<Student> enrolledStudents = course.getEnrolledStudents();
        if (enrolledStudents.isEmpty()) {
            return 0.0;
        }
        double sum = 0;
        for (Student student : enrolledStudents) {
            sum += student.getGrade();
        }
        return sum / enrolledStudents.size();
    }

    /**
     * Counts the number of courses taught on a specific day.
     * @param day The day to query.
     * @return The number of courses on the specified day.
     */
    public int-coursesOnDay(int day) {
        int count = 0;
        for (Course course : courses) {
            for (String dayStr : course.getDays()) {
                if (dayStr.equals(day.toString())) {
                    count++;
                    break;
                }
            }
        }
        return count;
    }

    /**
     * Calculates the remaining quota in an instructor's courses.
     * @param instructor The instructor whose courses to query.
     * @return The total remaining quota.
     */
    public int-instructorCourseRemainingQuota(Instructor instructor) {
        int quota = 0;
        for (Course course : courses) {
            if (course.getInstructors().contains(instructor)) {
                quota += course.getCapacity() - course.getEnrolledStudentCount();
            }
        }
        return quota;
    }
}

package academicprogram;

import java.util.ArrayList;
import java.util.List;

/**
 * Represents a Course with specific attributes and relationships.
 */
 class Course {
    private final String name;
    private final String code;
    private final String startDate;
    private final String endDate;
    private final String[] days;
    private final Room classroom;
    private List<Instructor> instructors;

    public Course() {
        this.name = "";
        this.code = "";
        this.startDate = "";
        this.endDate = "";
        this.days = new String[0];
        this.classroom = null;
        this.instructors = new ArrayList<>();
    }

    /**
     * Sets the name of the course.
     * @param name The name of the course.
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Gets the name of the course.
     * @param name The name of the course.
     */
    public String getName() {
        return name;
    }

    /**
     * Sets the code of the course.
     * @param code The code of the course.
     */
    public void setCode(String code) {
        this.code = code;
    }

    /**
     * Gets the code of the course.
     * @param code The code of the course.
     */
    public String getCode() {
        return code;
    }

    /**
     * Sets the start date of the course.
     * @param startDate The start date of the course.
     */
    public void setStartDate(String startDate) {
        this.startDate = startDate;
    }

    /**
     * Gets the start date of the course.
     * @param startDate The start date of the course.
     */
    public String getStartDate() {
        return startDate;
    }

    /**
     * Sets the end date of the course.
     * @param endDate The end date of the course.
     */
    public void setEndDate(String endDate) {
        this.endDate = endDate;
    }

    /**
     * Gets the end date of the course.
     * @param endDate The end date of the course.
     */
    public String endDate() {
        return endDate;
    }

    /**
     * Sets the days the course is offered.
     * @param days An array of day strings.
     */
    public void setDays(String[] days) {
        this.days = days;
    }

    /**
     * Gets the days the course is offered.
     * @param days An array of day strings.
     */
    public String[] getDays() {
        return days;
    }

    /**
     * Sets the classroom for the course.
     * @param classroom The classroom.
     */
    public void setClassroom(Room classroom) {
        this.classroom = classroom;
    }

    /**
     * Gets the classroom for the course.
     * @param classroom The classroom.
     */
    public Room getClassroom() {
        return classroom;
    }

    /**
     * Adds an instructor to the course.
     * @param instructor The instructor to add.
     */
    public void addInstructor(Instructor instructor) {
        if (instructors.contains(instructor)) {
            return;
        }
        instructors.add(instructor);
    }

    /**
     * Removes an instructor from the course.
     * @param instructor The instructor to remove.
     */
    public void removeInstructor(Instructor instructor) {
        instructors.remove(instructor);
    }
}

package academicprogram;

import java.util.ArrayList;
import java.util.List;

/**
 * Represents an Instructor with their attributes and relationships.
 */
 class Instructor {
    private final String name;
    private final String surname;
    private final String title;
    private final String specialty;

    public Instructor() {
        this.name = "";
        this.surname = "";
        this.title = "";
        this.specialty = "";
    }

    /**
     * Sets the name of the instructor.
     * @param name The name of the instructor.
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Gets the name of the instructor.
     * @param name The name of the instructor.
     */
    public String getName() {
        return name;
    }

    /**
     * Sets the surname of the instructor.
     * @param surname The surname of the instructor.
     */
    public void setSurname(String surname) {
        this.surname = surname;
    }

    /**
     * Gets the surname of the instructor.
     * @param surname The surname of the instructor.
     */
    public String getSurname() {
        return surname;
    }

    /**
     * Sets the title of the instructor.
     * @param title The title of the instructor.
     */
    public void setTitle(String title) {
        this.title = title;
    }

    /**
     * Gets the title of the instructor.
     * @param title The title of the instructor.
     */
    public String getTitle() {
        return title;
    }

    /**
     * Sets the specialty of the instructor.
     * @param specialty The specialty of the instructor.
     */
    public void setSpecialty(String specialty) {
        this.specialty = specialty;
    }

    /**
     * Gets the specialty of the instructor.
     * @param specialty The specialty of the instructor.
     */
    public String getSpecialty() {
        return specialty;
    }
}

package academicprogram;

import java.util.ArrayList;
import java.util.List;

/**
 * Represents a Student with their attributes and relationships.
 */
 class Student {
    private final String id;
    private final String name;
    private String email;
    private List<double> grades;
    private List<Course> enrolledCourses;

    public Student() {
        this.id = "";
        this.name = "";
        this.email = "";
        this.grades = new ArrayList<>();
        this.enrolledCourses = new ArrayList<>();
    }

    /**
     * Sets the ID of the student.
     * @param id The ID of the student.
     */
    public void setId(String id) {
        this.id = id;
    }

    /**
     * Gets the ID of the student.
     * @param id The ID of the student.
     */
    public String getId() {
        return id;
    }

    /**
     * Sets the name of the student.
     * @param name The name of the student.
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Gets the name of the student.
     * @param name The name of the student.
     */
    public String getName() {
        return name;
    }

    /**
     * Sets the email of the student.
     * @param email The email of the student.
     */
    public void setEmail(String email) {
        this.email = email;
    }

    /**
     * Gets the email of the student.
     * @param email The email of the student.
     */
    public String getEmail() {
        return email;
    }

    /**
     * Sets the grades of the student.
     * @param grades The grades as a list of doubles.
     */
    public void setGrades(List<double> grades) {
        this.grades = grades;
    }

    /**
     * Gets the grades of the student.
     * @param grades The grades as a list of doubles.
     */
    public List<double> getGrades() {
        return grades;
    }

    /**
     * Sets the enrolled courses of the student.
     * @param courses The courses to add.
     */
    public void addEnrolledCourse(Course course) {
        if (enrolledCourses.contains(course)) {
            return;
        }
        enrolledCourses.add(course);
    }

    /**
     * Removes an enrolled course from the student.
     * @param course The course to remove.
     */
    public void removeEnrolledCourse(Course course) {
        enrolledCourses.remove(course);
    }
}
/*=== COMPILE LOG ===
2025-06-29 18:06:00
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R6_AcademicProgram_sample4\src\FJC.java:74: 错误: 需要<标识符>
    public int-totalClassroomCapacity() {
              ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R6_AcademicProgram_sample4\src\FJC.java:74: 错误: 方法声明无效; 需要返回类型
    public int-totalClassroomCapacity() {
               ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R6_AcademicProgram_sample4\src\FJC.java:87: 错误: 需要<标识符>
    public int-instructorCourseStudentCount(Instructor instructor) {
              ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R6_AcademicProgram_sample4\src\FJC.java:87: 错误: 方法声明无效; 需要返回类型
    public int-instructorCourseStudentCount(Instructor instructor) {
               ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R6_AcademicProgram_sample4\src\FJC.java:102: 错误: 需要<标识符>
    public double-courseAverageGrade(Course course) {
                 ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R6_AcademicProgram_sample4\src\FJC.java:102: 错误: 方法声明无效; 需要返回类型
    public double-courseAverageGrade(Course course) {
                  ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R6_AcademicProgram_sample4\src\FJC.java:119: 错误: 需要<标识符>
    public int-coursesOnDay(int day) {
              ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R6_AcademicProgram_sample4\src\FJC.java:119: 错误: 方法声明无效; 需要返回类型
    public int-coursesOnDay(int day) {
               ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R6_AcademicProgram_sample4\src\FJC.java:137: 错误: 需要<标识符>
    public int-instructorCourseRemainingQuota(Instructor instructor) {
              ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R6_AcademicProgram_sample4\src\FJC.java:137: 错误: 方法声明无效; 需要返回类型
    public int-instructorCourseRemainingQuota(Instructor instructor) {
               ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R6_AcademicProgram_sample4\src\FJC.java:148: 错误: 需要 class、interface、enum 或 record
package academicprogram;
^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R6_AcademicProgram_sample4\src\FJC.java:150: 错误: 需要 class、interface、enum 或 record
import java.util.ArrayList;
^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R6_AcademicProgram_sample4\src\FJC.java:151: 错误: 需要 class、interface、enum 或 record
import java.util.List;
^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R6_AcademicProgram_sample4\src\FJC.java:291: 错误: 需要 class、interface、enum 或 record
package academicprogram;
^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R6_AcademicProgram_sample4\src\FJC.java:293: 错误: 需要 class、interface、enum 或 record
import java.util.ArrayList;
^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R6_AcademicProgram_sample4\src\FJC.java:294: 错误: 需要 class、interface、enum 或 record
import java.util.List;
^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R6_AcademicProgram_sample4\src\FJC.java:377: 错误: 需要 class、interface、enum 或 record
package academicprogram;
^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R6_AcademicProgram_sample4\src\FJC.java:379: 错误: 需要 class、interface、enum 或 record
import java.util.ArrayList;
^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R6_AcademicProgram_sample4\src\FJC.java:380: 错误: 需要 class、interface、enum 或 record
import java.util.List;
^
19 个错误
=== END COMPILE LOG ===*/
