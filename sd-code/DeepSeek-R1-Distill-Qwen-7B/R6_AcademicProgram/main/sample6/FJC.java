package academicprogram;

import java.util.*;

/**
 * Represents an Academic Program that contains courses and manages their enrollments.
 */
 class AcademicProgram {
    private final Set<Course> courses;
    private final Set<Instructor> instructors;

    public AcademicProgram() {
        this.courses = new HashSet<>();
        this.instructors = new HashSet<>();
    }

    /**
     * Gets the courses in the academic program.
     * @return Set of courses
     */
    public Set<Course> getCourses() {
        return courses;
    }

    /**
     * Sets the courses in the academic program.
     * @param courses the courses to add
     */
    public void setCourses(Set<Course> courses) {
        this.courses = courses;
    }

    /**
     * Gets the instructors in the academic program.
     * @return Set of instructors
     */
    public Set<Instructor> getInstructors() {
        return instructors;
    }

    /**
     * Sets the instructors in the academic program.
     * @param instructors the instructors to add
     */
    public void setInstructors(Set<Instructor> instructors) {
        this.instructors = instructors;
    }

    /**
     * Calculates the total capacity of all classrooms used in the academic program.
     * @return Total classroom capacity
     */
    public int-totalClassroomCapacity() {
        int total = 0;
        for (Course course : courses) {
            total += course"classroom".capacity;
        }
        return total;
    }

    /**
     * Determines the total number of students enrolled in all courses of a specific instructor.
     * @param instructor the instructor
     * @return Total number of students
     */
    public int-instructorTotalStudents(Instructor instructor) {
        int total = 0;
        for (Course course : getCourses()) {
            if (course.instructors.contains(instructor)) {
                total += course.students.size();
            }
        }
        return total;
    }

    /**
     * Calculates the average grade of students enrolled in a specific course.
     * @param course the course
     * @return Average grade
     */
    public double-courseAverageGrade(Course course) {
        List<Student> students = new ArrayList<>();
        for (Course c : getCourses()) {
            if (c.instructors.contains(course.instructor)) {
                students.addAll(c.students);
            }
        }
        if (students.isEmpty()) {
            return 0.0;
        }
        double sum = 0;
        for (Student student : students) {
            sum += student.grades.get(course.name);
        }
        return sum / students.size();
    }

    /**
     * Finds the number of courses taught on a specific day.
     * @param day the day
     * @return Number of courses
     */
    public int-coursesOnSpecificDay(int day) {
        int count = 0;
        for (Course course : getCourses()) {
            if (course.days.contains(day)) {
                count++;
            }
        }
        return count;
    }

    /**
     * Calculates the remaining quota for all courses of a specific instructor.
     * @param instructor the instructor
     * @return Remaining quota
     */
    public int-instructorRemainingQuota(Instructor instructor) {
        int total = 0;
        for (Course course : getCourses()) {
            if (course.instructors.contains(instructor)) {
                total += course.remainingQuota;
            }
        }
        return total;
    }
}

package academicprogram;

import java.util.*;

/**
 * Represents a Course with its details and associated instructors.
 */
 class Course {
    private final String name;
    private final String code;
    private final int start;
    private final int end;
    private final Set<Integer> days;
    private final String classroom;
    private final Set<Instructor> instructors;

public Course() {
    }
    public Course(String name, String code, int start, int end, Set<Integer> days, String classroom, Set<Instructor> instructors) {
        this.name = name;
        this.code = code;
        this.start = start;
        this.end = end;
        this.days = days;
        this.classroom = classroom;
        this.instructors = instructors;
    }

    /**
     * Gets the name of the course
     * @return name
     */
    public String getName() {
        return name;
    }

    /**
     * Gets the code of the course
     * @return code
     */
    public String getCode() {
        return code;
    }

    /**
     * Gets the start time of the course
     * @return start time
     */
    public int[startTime()] {
        return start;
    }

    /**
     * Gets the end time of the course
     * @return end time
     */
    public int[endTime()] {
        return end;
    }

    /**
     * Gets the days the course is taught
     * @return Set of days
     */
    public Set<Day> getDays() {
        return days;
    }

    /**
     * Gets the classroom of the course
     * @return classroom
     */
    public String getClassroom() {
        return classroom;
    }

    /**
     * Gets the list of instructors for the course
     * @return Set of instructors
     */
    public Set<Instructor> getInstructors() {
        return instructors;
    }

    public void addCourse(Course newCourse) {
        if (!getCourses().contains(newCourse)) {
            add(newCourse);
        }
    }

    public void removeCourse(Course course) {
        if (getCourses().contains(course)) {
            remove(course);
        }
    }

    public void addInstructor(Instructor newInstructor) {
        if (!getInstructors().contains(newInstructor)) {
            add(newInstructor);
        }
    }

    public void removeInstructor(Instructor instructor) {
        if (getInstructors().contains(instructor)) {
            remove(instructor);
        }
    }
}

package academicprogram;

import java.util.*;

/**
 * Represents an Instructor with their details and capacity.
 */
 class Instructor {
    private final String name;
    private final String surname;
    private final String title;
    private final String specialty;
    private intquota;

public Instructor() {
    }
    public Instructor(String name, String surname, String title, String specialty, int quota) {
        this.name = name;
        this.surname = surname;
        this.title = title;
        this.specialty = specialty;
        this.quota = quota;
    }

    /**
     * Gets the name of the instructor
     * @return name
     */
    public String getName() {
        return name;
    }

    /**
     * Gets the surname of the instructor
     * @return surname
     */
    public String[surname()] {
        return surname;
    }

    /**
     * Gets the title of the instructor
     * @return title
     */
    public String<title> {
        return title;
    }

    /**
     * Gets the specialty of the instructor
     * @return specialty
     */
    public String[specialty] {
        return specialty;
    }

    /**
     * Gets the quota of the instructor
     * @return quota
     */
    public intquota() {
        return quota;
    }

    public void adjustQuota(int newQuota) {
        this.quota = newQuota;
    }

    public void addCourse(Course course) {
        if (course.remainingQuota > 0) {
            course.remainingQuota--;
            adjustQuota(course.remainingQuota);
        }
    }

    public void removeCourse(Course course) {
        if (course.remainingQuota >= 0) {
            course.remainingQuota++;
            adjustQuota(course.remainingQuota);
        }
    }
}

package academicprogram;

import java.util.*;

/**
 * Represents a Student with their academic details.
 */
 class Student {
    private final String id;
    private final String name;
    private List<double> grades;

public Student() {
    }
    public Student(String id, String name, List<double> grades) {
        this.id = id;
        this.name = name;
        this.grades = grades;
    }

    /**
     * Gets the student ID
     * @return id
     */
    public StringgetId() {
        return id;
    }

    /**
     * Gets the student name
     * @return name
     */
    public StringgetName() {
        return name;
    }

    /**
     * Adds a course to the student's enrollment
     * @param course the course to add
     */
    public void enroll(Course course) {
        if (!getGrades().contains(course.name)) {
            addGrade(course.name, 0.0);
        }
    }

    /**
     * Removes a course from the student's enrollment
     * @param course the course to remove
     */
    public void drop(Course course) {
        if (getGrades().contains(course.name)) {
            removeGrade(course.name);
        }
    }

    /**
     * Sends a transcript to an instructor
     * @param instructor the instructor to send the transcript to
     */
    public void sendTranscript(Instructor instructor) {
        if (!getGrades().isEmpty()) {
            instructor.addStudent(this);
        }
    }

    /**
     * Requests a document from a student
     * @param document the document to request
     */
    public void requestDocument(int document) {
        // Implementation to be added
    }

    /**
     * Receives a document from a student
     * @param document the document to receive
     */
    public void receiveDocument(int document) {
        // Implementation to be added
    }
}

package academicprogram;

import java.util.*;

/**
 * Represents a Document
 */
 class Document {
    private final int id;
    private final String name;
    private final String type;
    private final String department;
    private final String year;

public Document() {
    }
    public Document(int id, String name, String type, String department, String year) {
        this.id = id;
        this.name = name;
        this.type = type;
        this.department = department;
        this.year = year;
    }

    public StringgetId() {
        return id;
    }

    public StringgetName() {
        return name;
    }

    public StringgetType() {
        return type;
    }

    public StringgetDepartment() {
        return department;
    }

    public StringgetFullYear() {
        return year;
    }
}

package academicprogram;

import java.util.*;

/**
 * Represents a Student Document
 */
 class StudentDocument {
    private final Student student;
    private final Document document;

public StudentDocument() {
    }
    public StudentDocument(Student student, Document document) {
        this.student = student;
        this.document = document;
    }

    public void setStudent(Student student) {
        this.student = student;
    }

    public void setDocument(Document document) {
        this.document = document;
    }

    public String getStudentName() {
        return this.student.getName();
    }

    public String getDocumentName() {
        return this.document.getName();
    }
}
/*=== COMPILE LOG ===
2025-06-29 18:05:52
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R6_AcademicProgram_sample6\src\FJC.java:53: 错误: 需要<标识符>
    public int-totalClassroomCapacity() {
              ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R6_AcademicProgram_sample6\src\FJC.java:53: 错误: 方法声明无效; 需要返回类型
    public int-totalClassroomCapacity() {
               ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R6_AcademicProgram_sample6\src\FJC.java:56: 错误: 需要';'
            total += course"classroom".capacity;
                           ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R6_AcademicProgram_sample6\src\FJC.java:56: 错误: 不是语句
            total += course"classroom".capacity;
                                       ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R6_AcademicProgram_sample6\src\FJC.java:66: 错误: 需要<标识符>
    public int-instructorTotalStudents(Instructor instructor) {
              ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R6_AcademicProgram_sample6\src\FJC.java:66: 错误: 方法声明无效; 需要返回类型
    public int-instructorTotalStudents(Instructor instructor) {
               ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R6_AcademicProgram_sample6\src\FJC.java:81: 错误: 需要<标识符>
    public double-courseAverageGrade(Course course) {
                 ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R6_AcademicProgram_sample6\src\FJC.java:81: 错误: 方法声明无效; 需要返回类型
    public double-courseAverageGrade(Course course) {
                  ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R6_AcademicProgram_sample6\src\FJC.java:103: 错误: 需要<标识符>
    public int-coursesOnSpecificDay(int day) {
              ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R6_AcademicProgram_sample6\src\FJC.java:103: 错误: 方法声明无效; 需要返回类型
    public int-coursesOnSpecificDay(int day) {
               ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R6_AcademicProgram_sample6\src\FJC.java:118: 错误: 需要<标识符>
    public int-instructorRemainingQuota(Instructor instructor) {
              ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R6_AcademicProgram_sample6\src\FJC.java:118: 错误: 方法声明无效; 需要返回类型
    public int-instructorRemainingQuota(Instructor instructor) {
               ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R6_AcademicProgram_sample6\src\FJC.java:129: 错误: 需要 class、interface、enum 或 record
package academicprogram;
^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R6_AcademicProgram_sample6\src\FJC.java:131: 错误: 需要 class、interface、enum 或 record
import java.util.*;
^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R6_AcademicProgram_sample6\src\FJC.java:175: 错误: 需要']'
    public int[startTime()] {
               ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R6_AcademicProgram_sample6\src\FJC.java:175: 错误: 需要';'
    public int[startTime()] {
                          ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R6_AcademicProgram_sample6\src\FJC.java:183: 错误: 需要']'
    public int[endTime()] {
               ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R6_AcademicProgram_sample6\src\FJC.java:183: 错误: 需要';'
    public int[endTime()] {
                        ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R6_AcademicProgram_sample6\src\FJC.java:236: 错误: 需要 class、interface、enum 或 record
package academicprogram;
^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R6_AcademicProgram_sample6\src\FJC.java:238: 错误: 需要 class、interface、enum 或 record
import java.util.*;
^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R6_AcademicProgram_sample6\src\FJC.java:248: 错误: 需要<标识符>
    private intquota;
                    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R6_AcademicProgram_sample6\src\FJC.java:270: 错误: 需要']'
    public String[surname()] {
                  ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R6_AcademicProgram_sample6\src\FJC.java:270: 错误: 需要';'
    public String[surname()] {
                           ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R6_AcademicProgram_sample6\src\FJC.java:278: 错误: 需要<标识符>
    public String<title> {
                        ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R6_AcademicProgram_sample6\src\FJC.java:286: 错误: 需要']'
    public String[specialty] {
                  ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R6_AcademicProgram_sample6\src\FJC.java:286: 错误: 需要';'
    public String[specialty] {
                           ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R6_AcademicProgram_sample6\src\FJC.java:294: 错误: 方法声明无效; 需要返回类型
    public intquota() {
           ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R6_AcademicProgram_sample6\src\FJC.java:317: 错误: 需要 class、interface、enum 或 record
package academicprogram;
^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R6_AcademicProgram_sample6\src\FJC.java:319: 错误: 需要 class、interface、enum 或 record
import java.util.*;
^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R6_AcademicProgram_sample6\src\FJC.java:339: 错误: 方法声明无效; 需要返回类型
    public StringgetId() {
           ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R6_AcademicProgram_sample6\src\FJC.java:347: 错误: 方法声明无效; 需要返回类型
    public StringgetName() {
           ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R6_AcademicProgram_sample6\src\FJC.java:398: 错误: 需要 class、interface、enum 或 record
package academicprogram;
^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R6_AcademicProgram_sample6\src\FJC.java:400: 错误: 需要 class、interface、enum 或 record
import java.util.*;
^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R6_AcademicProgram_sample6\src\FJC.java:420: 错误: 方法声明无效; 需要返回类型
    public StringgetId() {
           ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R6_AcademicProgram_sample6\src\FJC.java:424: 错误: 方法声明无效; 需要返回类型
    public StringgetName() {
           ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R6_AcademicProgram_sample6\src\FJC.java:428: 错误: 方法声明无效; 需要返回类型
    public StringgetType() {
           ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R6_AcademicProgram_sample6\src\FJC.java:432: 错误: 方法声明无效; 需要返回类型
    public StringgetDepartment() {
           ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R6_AcademicProgram_sample6\src\FJC.java:436: 错误: 方法声明无效; 需要返回类型
    public StringgetFullYear() {
           ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R6_AcademicProgram_sample6\src\FJC.java:441: 错误: 需要 class、interface、enum 或 record
package academicprogram;
^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R6_AcademicProgram_sample6\src\FJC.java:443: 错误: 需要 class、interface、enum 或 record
import java.util.*;
^
40 个错误
=== END COMPILE LOG ===*/
