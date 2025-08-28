/**
 * This class represents a Course in the Academic Program.
 */
 class Course {
    private String courseName;
    private String courseCode;
    private String startTime;
    private String endTime;
    private String daysOfCourse;
    private Classroom classroom;
    private List<Instructor> instructors;
    private List<Student> enrolledStudents;

    // Getter and setter methods for all private properties

    /**
     * Calculate the average grade of students enrolled in this course.
     * @return The average grade of students in the course.
     */
public Course() {
    }
    public double calculateAverageGrade() {
        // Method implementation
    }
}

/**
 * This class represents a Classroom in the Academic Program.
 */
 class Classroom {
    private int classroomId;
    private int capacity;
    private int floor;
    private String block;

    // Getter and setter methods for all private properties
public Classroom() {
    }
}

/**
 * This class represents an Instructor in the Academic Program.
 */
 class Instructor {
    private String name;
    private String surname;
    private String title;
    private String specialty;
    private List<Course> courses;

    // Getter and setter methods for all private properties

    /**
     * Determine the total number of students enrolled in all courses of this Instructor.
     * @return The total number of students in the Instructor's courses.
     */
public Instructor() {
    }
    public int getTotalStudentsInCourses() {
        // Method implementation
    }

    /**
     * Calculate the remaining quota for all courses of this Instructor.
     * @return The remaining quota for the Instructor's courses.
     */
    public int calculateRemainingQuota() {
        // Method implementation
    }
}

/**
 * This class represents a Student in the Academic Program.
 */
 class Student {
    private String name;
    private String surname;
    private int studentId;
    private List<Course> enrolledCourses;

    // Getter and setter methods for all private properties
public Student() {
    }
}

/**
 * This class represents the Academic Program.
 */
 class AcademicProgram {
    private List<Course> courses;
    private List<Classroom> classrooms;
    private List<Instructor> instructors;
    private List<Student> students;

    // Getter and setter methods for all private properties

    /**
     * Calculate the total capacity of all classrooms used in the Academic Program.
     * @return The total capacity of all classrooms.
     */
public AcademicProgram() {
    }
    public int calculateTotalClassroomCapacity() {
        // Method implementation
    }

    /**
     * Find the total number of courses in the Academic Program that are taught on a given day.
     * @param day The specific day to check for courses.
     * @return The number of courses on the specified day.
     */
    public int findCoursesOnSpecificDay(String day) {
        // Method implementation
    }
}
/*=== COMPILE LOG ===
2025-06-29 16:06:11
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R6_AcademicProgram_sample9\src\FJC.java:11: 错误: 找不到符号
    private List<Instructor> instructors;
            ^
  符号:   类 List
  位置: 类 Course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R6_AcademicProgram_sample9\src\FJC.java:12: 错误: 找不到符号
    private List<Student> enrolledStudents;
            ^
  符号:   类 List
  位置: 类 Course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R6_AcademicProgram_sample9\src\FJC.java:73: 错误: 找不到符号
    private List<Course> enrolledCourses;
            ^
  符号:   类 List
  位置: 类 Student
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R6_AcademicProgram_sample9\src\FJC.java:45: 错误: 找不到符号
    private List<Course> courses;
            ^
  符号:   类 List
  位置: 类 Instructor
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R6_AcademicProgram_sample9\src\FJC.java:82: 错误: 找不到符号
    private List<Course> courses;
            ^
  符号:   类 List
  位置: 类 AcademicProgram
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R6_AcademicProgram_sample9\src\FJC.java:83: 错误: 找不到符号
    private List<Classroom> classrooms;
            ^
  符号:   类 List
  位置: 类 AcademicProgram
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R6_AcademicProgram_sample9\src\FJC.java:84: 错误: 找不到符号
    private List<Instructor> instructors;
            ^
  符号:   类 List
  位置: 类 AcademicProgram
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R6_AcademicProgram_sample9\src\FJC.java:85: 错误: 找不到符号
    private List<Student> students;
            ^
  符号:   类 List
  位置: 类 AcademicProgram
8 个错误
=== END COMPILE LOG ===*/
