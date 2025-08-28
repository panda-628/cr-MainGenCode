import java.util.ArrayList;
import java.util.List;

 class AcademicProgram {
    private List<Course> courses;

public AcademicProgram() {
    }
    public List<Course> getCourses() {
        return courses;
    }

    public void setCourses(List<Course> courses) {
        this.courses = courses;
    }

    /**
     * Calculate the total capacity of all classrooms used in an Academic Program.
     * @return Total capacity of all classrooms
     */
    public int calculateTotalClassroomCapacity() {
        int totalCapacity = 0;
        for (Course course : courses) {
            totalCapacity += course.getClassroom().getCapacity();
        }
        return totalCapacity;
    }

    /**
     * Find the total number of courses in an Academic Program that are taught on a given day.
     * @param day The specific day to check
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

 class Course {
    private String courseName;
    private String courseCode;
    private String startTime;
    private String endTime;
    private List<String> days;
    private Classroom classroom;
    private List<Instructor> instructors;
    private List<Student> enrolledStudents;

public Course() {
    }
    public Classroom getClassroom() {
        return classroom;
    }

    public void setClassroom(Classroom classroom) {
        this.classroom = classroom;
    }

    public List<Instructor> getInstructors() {
        return instructors;
    }

    public void setInstructors(List<Instructor> instructors) {
        this.instructors = instructors;
    }

    public List<Student> getEnrolledStudents() {
        return enrolledStudents;
    }

    public void setEnrolledStudents(List<Student> enrolledStudents) {
        this.enrolledStudents = enrolledStudents;
    }

    /**
     * Calculate the average grade of students enrolled in a specific Course within an Academic Program.
     * @return Average grade of students in the course
     */
    public double calculateAverageStudentGrade() {
        double totalGrade = 0;
        for (Student student : enrolledStudents) {
            totalGrade += student.getGrade();
        }
        return totalGrade / enrolledStudents.size();
    }
}

 class Classroom {
    private String classroomId;
    private int capacity;
    private int floor;
    private String block;

    // Getter and setter methods for properties

    // Other helper methods and fields as needed
public Classroom() {
    }
}

 class Instructor {
    private String name;
    private String surname;
    private String title;
    private String specialty;
    private List<Course> coursesTaught;

public Instructor() {
    }
    public List<Course> getCoursesTaught() {
        return coursesTaught;
    }

    public void setCoursesTaught(List<Course> coursesTaught) {
        this.coursesTaught = coursesTaught;
    }

    /**
     * Determine the total number of students enrolled in all courses of a specific Instructor.
     * @return Total number of students enrolled in instructor's courses
     */
    public int getTotalNumberOfStudents() {
        int totalStudents = 0;
        for (Course course : coursesTaught) {
            totalStudents += course.getEnrolledStudents().size();
        }
        return totalStudents;
    }

    /**
     * Calculate the remaining quota for all courses of a specific Instructor.
     * @return Remaining quota for instructor's courses
     */
    public int calculateRemainingQuota() {
        int remainingQuota = 0;
        for (Course course : coursesTaught) {
            remainingQuota += course.getQuota() - course.getEnrolledStudents().size();
        }
        return remainingQuota;
    }
}

 class Student {
    private String studentId;
    private String name;
    private List<Course> enrolledCourses;
    private List<String> transcripts;
    
    // Getter and setter methods for properties

    // Other helper methods and fields as needed
public Student() {
    }
}
/*=== COMPILE LOG ===
2025-06-29 16:06:12
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R6_AcademicProgram_sample3\src\FJC.java:22: 错误: 找不到符号
            totalCapacity += course.getClassroom().getCapacity();
                                                  ^
  符号:   方法 getCapacity()
  位置: 类 Classroom
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R6_AcademicProgram_sample3\src\FJC.java:35: 错误: 找不到符号
            if (course.getDays().contains(day)) {
                      ^
  符号:   方法 getDays()
  位置: 类型为Course的变量 course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R6_AcademicProgram_sample3\src\FJC.java:84: 错误: 找不到符号
            totalGrade += student.getGrade();
                                 ^
  符号:   方法 getGrade()
  位置: 类型为Student的变量 student
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R6_AcademicProgram_sample3\src\FJC.java:135: 错误: 找不到符号
            remainingQuota += course.getQuota() - course.getEnrolledStudents().size();
                                    ^
  符号:   方法 getQuota()
  位置: 类型为Course的变量 course
4 个错误
=== END COMPILE LOG ===*/
