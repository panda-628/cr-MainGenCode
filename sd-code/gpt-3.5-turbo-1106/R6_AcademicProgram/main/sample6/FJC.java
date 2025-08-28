import java.util.ArrayList;
import java.util.List;

/**
 * The AcademicProgram class represents an academic program in the Software Engineering Department.
 */
 class AcademicProgram {
    private List<Course> courses;
    private List<Classroom> classrooms;
    private List<Instructor> instructors;
    private List<Student> students;

public AcademicProgram() {
    }
    public List<Course> getCourses() {
        return courses;
    }

    public void setCourses(List<Course> courses) {
        this.courses = courses;
    }

    public List<Classroom> getClassrooms() {
        return classrooms;
    }

    public void setClassrooms(List<Classroom> classrooms) {
        this.classrooms = classrooms;
    }

    public List<Instructor> getInstructors() {
        return instructors;
    }

    public void setInstructors(List<Instructor> instructors) {
        this.instructors = instructors;
    }

    public List<Student> getStudents() {
        return students;
    }

    public void setStudents(List<Student> students) {
        this.students = students;
    }

    /**
     * Calculate the total capacity of all classrooms used in an Academic Program.
     * @return Total classroom capacity
     */
    public int calculateTotalClassroomCapacity() {
        int totalCapacity = 0;
        for (Classroom classroom : classrooms) {
            totalCapacity += classroom.getCapacity();
        }
        return totalCapacity;
    }

    /**
     * Find the total number of courses in an Academic Program that are taught on a given day.
     * @param day The day for which to find the number of courses
     * @return Number of courses on the specified day
     */
    public int findCoursesOnSpecificDay(String day) {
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
 * The Course class represents a course in an Academic Program.
 */
 class Course {
    private String courseName;
    private String courseCode;
    private String startTime;
    private String endTime;
    private List<String> days;
    private Classroom classroom;
    private Instructor instructor;
    private List<Student> enrolledStudents;
    private List<Double> studentGrades;

    // Getters and setters for all properties

    /**
     * Calculate the average grade of students enrolled in this course.
     * @return Average student grade
     */
public Course() {
    }
    public double calculateAverageStudentGrade() {
        double totalGrade = 0;
        for (Double grade : studentGrades) {
            totalGrade += grade;
        }
        return totalGrade / studentGrades.size();
    }
}

/**
 * The Classroom class represents a classroom in an Academic Program.
 */
 class Classroom {
    private int classroomId;
    private int capacity;
    private int floor;
    private String block;

    // Getters and setters for all properties
public Classroom() {
    }
}

/**
 * The Instructor class represents an instructor in an Academic Program.
 */
 class Instructor {
    private String name;
    private String surname;
    private String title;
    private String specialty;
    private List<Course> coursesTaught;

    // Getters and setters for all properties

    /**
     * Calculate the remaining quota for all courses of this instructor.
     * @return Remaining quota
     */
public Instructor() {
    }
    public int calculateRemainingQuota() {
        int totalQuota = 0;
        for (Course course : coursesTaught) {
            totalQuota += course.getQuotaLimit() - course.getEnrolledStudents().size();
        }
        return totalQuota;
    }

    /**
     * Determine the total number of students enrolled in all courses of this instructor.
     * @return Total number of students
     */
    public int getTotalStudentsInCourses() {
        int totalStudents = 0;
        for (Course course : coursesTaught) {
            totalStudents += course.getEnrolledStudents().size();
        }
        return totalStudents;
    }
}

/**
 * The Student class represents a student in an Academic Program.
 */
 class Student {
    private String studentId;
    private String name;
    private String surname;
    private List<Course> enrolledCourses;

    // Getters and setters for all properties
public Student() {
    }
}
/*=== COMPILE LOG ===
2025-06-29 16:06:13
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R6_AcademicProgram_sample6\src\FJC.java:52: 错误: 找不到符号
            totalCapacity += classroom.getCapacity();
                                      ^
  符号:   方法 getCapacity()
  位置: 类型为Classroom的变量 classroom
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R6_AcademicProgram_sample6\src\FJC.java:65: 错误: 找不到符号
            if (course.getDays().contains(day)) {
                      ^
  符号:   方法 getDays()
  位置: 类型为Course的变量 course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R6_AcademicProgram_sample6\src\FJC.java:133: 错误: 找不到符号
            totalQuota += course.getQuotaLimit() - course.getEnrolledStudents().size();
                                ^
  符号:   方法 getQuotaLimit()
  位置: 类型为Course的变量 course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R6_AcademicProgram_sample6\src\FJC.java:133: 错误: 找不到符号
            totalQuota += course.getQuotaLimit() - course.getEnrolledStudents().size();
                                                         ^
  符号:   方法 getEnrolledStudents()
  位置: 类型为Course的变量 course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R6_AcademicProgram_sample6\src\FJC.java:145: 错误: 找不到符号
            totalStudents += course.getEnrolledStudents().size();
                                   ^
  符号:   方法 getEnrolledStudents()
  位置: 类型为Course的变量 course
5 个错误
=== END COMPILE LOG ===*/
