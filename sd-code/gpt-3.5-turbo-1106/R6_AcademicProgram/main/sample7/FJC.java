import java.util.ArrayList;
import java.util.List;

 class AcademicProgram {
    private List<Course> courses;
    private List<Instructor> instructors;
    private List<Classroom> classrooms;

public AcademicProgram() {
    }
    public List<Course> getCourses() {
        return courses;
    }

    public void setCourses(List<Course> courses) {
        this.courses = courses;
    }

    public List<Instructor> getInstructors() {
        return instructors;
    }

    public void setInstructors(List<Instructor> instructors) {
        this.instructors = instructors;
    }

    public List<Classroom> getClassrooms() {
        return classrooms;
    }

    public void setClassrooms(List<Classroom> classrooms) {
        this.classrooms = classrooms;
    }

    /**
     * Calculate the total capacity of all classrooms used in an Academic Program.
     * @return Total capacity of all classrooms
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
     * @param day The specified day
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
    private Instructor instructor;
    private List<Student> students;

    // Getters and Setters

    /**
     * Calculate the average grade of students enrolled in a specific Course within an Academic Program.
     * @return Average grade of students in the course
     */
public Course() {
    }
    public double calculateAverageStudentGrade() {
        double totalGrade = 0;
        for (Student student : students) {
            totalGrade += student.getGrade();
        }
        return totalGrade / students.size();
    }
}

 class Classroom {
    private int classroomId;
    private int capacity;
    private int floor;
    private String block;

    // Getters and Setters
public Classroom() {
    }
}

 class Instructor {
    private String name;
    private String surname;
    private String title;
    private String specialty;
    private List<Course> courses;

    // Getters and Setters

    /**
     * Determine the total number of students enrolled in all courses of a specific Instructor.
     * @return Total number of students in instructor's courses
     */
public Instructor() {
    }
    public int getTotalNumberOfStudents() {
        int totalStudents = 0;
        for (Course course : courses) {
            totalStudents += course.getStudents().size();
        }
        return totalStudents;
    }

    /**
     * Calculate the remaining quota for all courses of a specific Instructor.
     * @return Remaining quota for instructor's courses
     */
    public int calculateRemainingQuota() {
        int remainingQuota = 0;
        for (Course course : courses) {
            remainingQuota += course.getQuota() - course.getStudents().size();
        }
        return remainingQuota;
    }
}

 class Student {
    private String studentId;
    private String name;
    private List<Course> enrolledCourses;

    // Getters and Setters
public Student() {
    }
}
/*=== COMPILE LOG ===
2025-06-29 16:06:11
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R6_AcademicProgram_sample7\src\FJC.java:40: 错误: 找不到符号
            totalCapacity += classroom.getCapacity();
                                      ^
  符号:   方法 getCapacity()
  位置: 类型为Classroom的变量 classroom
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R6_AcademicProgram_sample7\src\FJC.java:53: 错误: 找不到符号
            if (course.getDays().contains(day)) {
                      ^
  符号:   方法 getDays()
  位置: 类型为Course的变量 course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R6_AcademicProgram_sample7\src\FJC.java:80: 错误: 找不到符号
            totalGrade += student.getGrade();
                                 ^
  符号:   方法 getGrade()
  位置: 类型为Student的变量 student
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R6_AcademicProgram_sample7\src\FJC.java:111: 错误: 找不到符号
            totalStudents += course.getStudents().size();
                                   ^
  符号:   方法 getStudents()
  位置: 类型为Course的变量 course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R6_AcademicProgram_sample7\src\FJC.java:123: 错误: 找不到符号
            remainingQuota += course.getQuota() - course.getStudents().size();
                                    ^
  符号:   方法 getQuota()
  位置: 类型为Course的变量 course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R6_AcademicProgram_sample7\src\FJC.java:123: 错误: 找不到符号
            remainingQuota += course.getQuota() - course.getStudents().size();
                                                        ^
  符号:   方法 getStudents()
  位置: 类型为Course的变量 course
6 个错误
=== END COMPILE LOG ===*/
