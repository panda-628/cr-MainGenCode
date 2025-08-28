/**
 * Class to represent a Course in the Academic Program
 */
 class Course {
    private String courseName;
    private String courseCode;
    private String startTime;
    private String endTime;
    private String days;
    private Classroom classroom;
    private Instructor instructor;

    // Getter and Setter methods for all private properties

    /**
     * Get the course name
     * @return The course name
     */
public Course() {
    }
    public String getCourseName() {
        return courseName;
    }

    /**
     * Set the course name
     * @param courseName The course name to set
     */
    public void setCourseName(String courseName) {
        this.courseName = courseName;
    }

    // Other methods as per computational requirements can be added here
}

/**
 * Class to represent a Classroom
 */
 class Classroom {
    private int classroomId;
    private int capacity;
    private int floor;
    private String block;

    // Getter and Setter methods for all private properties

    // Other methods as per computational requirements can be added here
public Classroom() {
    }
}

/**
 * Class to represent an Instructor
 */
 class Instructor {
    private String name;
    private String surname;
    private String title;
    private String specialty;
    private List<Course> courses;

    // Getter and Setter methods for all private properties

    // Other methods as per computational requirements can be added here
public Instructor() {
    }
}

/**
 * Class to represent a Student
 */
 class Student {
    // Properties and methods for Student can be added here
public Student() {
    }
}

/**
 * Class to represent an Academic Program
 */
 class AcademicProgram {
    private List<Course> courses;
    private List<Classroom> classrooms;
    private List<Instructor> instructors;
    private List<Student> students;

    // Getter and Setter methods for all private properties

    /**
     * Calculate the total classroom capacity in the academic program
     * @return The total capacity of all classrooms in the academic program
     */
public AcademicProgram() {
    }
    public int calculateTotalClassroomCapacity() {
        int totalCapacity = 0;
        for (Classroom classroom : classrooms) {
            totalCapacity += classroom.getCapacity();
        }
        return totalCapacity;
    }

    /**
     * Determine the total number of students enrolled in all courses of a specific Instructor
     * @param instructor The instructor for whom to calculate the total number of students
     * @return The total number of students enrolled in the instructor's courses
     */
    public int getTotalStudentsForInstructor(Instructor instructor) {
        int totalStudents = 0;
        for (Course course : instructor.getCourses()) {
            totalStudents += course.getEnrolledStudents().size();
        }
        return totalStudents;
    }

    /**
     * Calculate the average grade of students enrolled in a specific Course within the Academic Program
     * @param course The course for which to calculate the average grade
     * @return The average grade of students enrolled in the course
     */
    public double calculateAverageGradeForCourse(Course course) {
        double totalGrade = 0;
        List<Student> students = course.getEnrolledStudents();
        for (Student student : students) {
            totalGrade += student.getGrade();
        }
        return totalGrade / students.size();
    }

    /**
     * Find the total number of courses in the Academic Program that are taught on a given day
     * @param day The day for which to find the number of courses
     * @return The number of courses taught on the specified day
     */
    public int getNumberOfCoursesOnDay(String day) {
        int numCourses = 0;
        for (Course course : courses) {
            if (course.getDays().contains(day)) {
                numCourses++;
            }
        }
        return numCourses;
    }

    /**
     * Calculate the remaining quota for all courses of a specific Instructor
     * @param instructor The instructor for whom to calculate the remaining quota
     * @return The remaining quota for all courses of the instructor
     */
    public int calculateRemainingQuotaForInstructor(Instructor instructor) {
        int remainingQuota = 0;
        for (Course course : instructor.getCourses()) {
            remainingQuota += course.getQuota() - course.getEnrolledStudents().size();
        }
        return remainingQuota;
    }

    // Other methods as per computational requirements can be added here
}
/*=== COMPILE LOG ===
2025-06-29 16:06:12
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R6_AcademicProgram_sample5\src\FJC.java:56: 错误: 找不到符号
    private List<Course> courses;
            ^
  符号:   类 List
  位置: 类 Instructor
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R6_AcademicProgram_sample5\src\FJC.java:74: 错误: 找不到符号
    private List<Course> courses;
            ^
  符号:   类 List
  位置: 类 AcademicProgram
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R6_AcademicProgram_sample5\src\FJC.java:75: 错误: 找不到符号
    private List<Classroom> classrooms;
            ^
  符号:   类 List
  位置: 类 AcademicProgram
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R6_AcademicProgram_sample5\src\FJC.java:76: 错误: 找不到符号
    private List<Instructor> instructors;
            ^
  符号:   类 List
  位置: 类 AcademicProgram
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R6_AcademicProgram_sample5\src\FJC.java:77: 错误: 找不到符号
    private List<Student> students;
            ^
  符号:   类 List
  位置: 类 AcademicProgram
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R6_AcademicProgram_sample5\src\FJC.java:88: 错误: 找不到符号
            totalCapacity += classroom.getCapacity();
                                      ^
  符号:   方法 getCapacity()
  位置: 类型为Classroom的变量 classroom
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R6_AcademicProgram_sample5\src\FJC.java:100: 错误: 找不到符号
        for (Course course : instructor.getCourses()) {
                                       ^
  符号:   方法 getCourses()
  位置: 类型为Instructor的变量 instructor
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R6_AcademicProgram_sample5\src\FJC.java:101: 错误: 找不到符号
            totalStudents += course.getEnrolledStudents().size();
                                   ^
  符号:   方法 getEnrolledStudents()
  位置: 类型为Course的变量 course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R6_AcademicProgram_sample5\src\FJC.java:113: 错误: 找不到符号
        List<Student> students = course.getEnrolledStudents();
        ^
  符号:   类 List
  位置: 类 AcademicProgram
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R6_AcademicProgram_sample5\src\FJC.java:113: 错误: 找不到符号
        List<Student> students = course.getEnrolledStudents();
                                       ^
  符号:   方法 getEnrolledStudents()
  位置: 类型为Course的变量 course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R6_AcademicProgram_sample5\src\FJC.java:115: 错误: 找不到符号
            totalGrade += student.getGrade();
                                 ^
  符号:   方法 getGrade()
  位置: 类型为Student的变量 student
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R6_AcademicProgram_sample5\src\FJC.java:128: 错误: 找不到符号
            if (course.getDays().contains(day)) {
                      ^
  符号:   方法 getDays()
  位置: 类型为Course的变量 course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R6_AcademicProgram_sample5\src\FJC.java:142: 错误: 找不到符号
        for (Course course : instructor.getCourses()) {
                                       ^
  符号:   方法 getCourses()
  位置: 类型为Instructor的变量 instructor
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R6_AcademicProgram_sample5\src\FJC.java:143: 错误: 找不到符号
            remainingQuota += course.getQuota() - course.getEnrolledStudents().size();
                                    ^
  符号:   方法 getQuota()
  位置: 类型为Course的变量 course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R6_AcademicProgram_sample5\src\FJC.java:143: 错误: 找不到符号
            remainingQuota += course.getQuota() - course.getEnrolledStudents().size();
                                                        ^
  符号:   方法 getEnrolledStudents()
  位置: 类型为Course的变量 course
15 个错误
=== END COMPILE LOG ===*/
