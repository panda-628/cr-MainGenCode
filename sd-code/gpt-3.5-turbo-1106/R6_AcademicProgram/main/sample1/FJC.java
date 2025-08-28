/**
 * AcademicProgram class represents the Academic Program in the Software Engineering Department.
 */
 class AcademicProgram {
    private List<Course> courses;

    /**
     * Calculate the total capacity of all classrooms used in an Academic Program.
     * @return Total capacity of all classrooms
     */
public AcademicProgram() {
    }
    public int calculateTotalClassroomCapacity() {
        int totalCapacity = 0;
        for (Course course : courses) {
            totalCapacity += course.getClassroom().getCapacity();
        }
        return totalCapacity;
    }

    /**
     * Find the total number of courses in an Academic Program that are taught on a given day.
     * @param day The specific day for which courses need to be counted
     * @return The number of courses on the specified day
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
 * Course class represents a course in the Academic Program.
 */
 class Course {
    private String courseName;
    private String courseCode;
    private String startTime;
    private String endTime;
    private List<String> days;
    private Classroom classroom;
    private Instructor instructor;
    private List<Student> students;

    // Getters and Setters for all properties

    /**
     * Calculate the average grade of students enrolled in a specific Course within an Academic Program.
     * @return The average grade of students in the course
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

/**
 * Classroom class represents a classroom in the Academic Program.
 */
 class Classroom {
    private int classroomId;
    private int capacity;
    private int floor;
    private String block;

    // Getters and Setters for all properties
public Classroom() {
    }
}

/**
 * Instructor class represents an instructor in the Academic Program.
 */
 class Instructor {
    private String name;
    private String surname;
    private String title;
    private String specialty;
    private List<Course> courses;

    // Getters and Setters for all properties

    /**
    * Determine the total number of students enrolled in all courses of a specific Instructor.
    * @return The total number of students enrolled in the instructor's courses
    */
public Instructor() {
    }
    public int getTotalStudentsInCourses() {
        int totalStudents = 0;
        for (Course course : courses) {
            totalStudents += course.getStudents().size();
        }
        return totalStudents;
    }

    /**
     * Calculate the remaining quota for all courses of a specific Instructor.
     * @return The remaining quota for all courses of the instructor
     */
    public int calculateRemainingQuota() {
        int remainingQuota = 0;
        for (Course course : courses) {
            remainingQuota += course.getQuota() - course.getStudents().size();
        }
        return remainingQuota;
    }
}

/**
 * Student class represents a student in the Academic Program.
 */
 class Student {
    private String name;
    private String surname;
    private int studentId;
    private List<Course> enrolledCourses;

    // Getters and Setters for all properties
public Student() {
    }
}
/*=== COMPILE LOG ===
2025-06-29 16:06:11
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R6_AcademicProgram_sample1\src\FJC.java:5: 错误: 找不到符号
    private List<Course> courses;
            ^
  符号:   类 List
  位置: 类 AcademicProgram
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R6_AcademicProgram_sample1\src\FJC.java:43: 错误: 找不到符号
    private List<String> days;
            ^
  符号:   类 List
  位置: 类 Course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R6_AcademicProgram_sample1\src\FJC.java:46: 错误: 找不到符号
    private List<Student> students;
            ^
  符号:   类 List
  位置: 类 Course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R6_AcademicProgram_sample1\src\FJC.java:119: 错误: 找不到符号
    private List<Course> enrolledCourses;
            ^
  符号:   类 List
  位置: 类 Student
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R6_AcademicProgram_sample1\src\FJC.java:83: 错误: 找不到符号
    private List<Course> courses;
            ^
  符号:   类 List
  位置: 类 Instructor
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R6_AcademicProgram_sample1\src\FJC.java:14: 错误: 找不到符号
            totalCapacity += course.getClassroom().getCapacity();
                                   ^
  符号:   方法 getClassroom()
  位置: 类型为Course的变量 course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R6_AcademicProgram_sample1\src\FJC.java:27: 错误: 找不到符号
            if (course.getDays().contains(day)) {
                      ^
  符号:   方法 getDays()
  位置: 类型为Course的变量 course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R6_AcademicProgram_sample1\src\FJC.java:57: 错误: 找不到符号
            totalGrade += student.getGrade();
                                 ^
  符号:   方法 getGrade()
  位置: 类型为Student的变量 student
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R6_AcademicProgram_sample1\src\FJC.java:94: 错误: 找不到符号
            totalStudents += course.getStudents().size();
                                   ^
  符号:   方法 getStudents()
  位置: 类型为Course的变量 course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R6_AcademicProgram_sample1\src\FJC.java:106: 错误: 找不到符号
            remainingQuota += course.getQuota() - course.getStudents().size();
                                    ^
  符号:   方法 getQuota()
  位置: 类型为Course的变量 course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R6_AcademicProgram_sample1\src\FJC.java:106: 错误: 找不到符号
            remainingQuota += course.getQuota() - course.getStudents().size();
                                                        ^
  符号:   方法 getStudents()
  位置: 类型为Course的变量 course
11 个错误
=== END COMPILE LOG ===*/
