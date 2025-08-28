import java.util.*;

/**
 * Represents a Course in the Academic Program.
 */
 class Course {
    private String name;
    private String code;
    private LocalTime startTime;
    private LocalTime endTime;
    private Set<String> days;
    private Classroom classroom;
    private Instructor instructor;
    private List<Student> students;
    private int quota;
    private int remainingQuota;

public Course() {
        this.students = new ArrayList<>();
        this.remainingQuota = quota;
    }
    public Course(String name, String code, LocalTime startTime, LocalTime endTime, Set<String> days, Classroom classroom, Instructor instructor) {
        this.name = name;
        this.code = code;
        this.startTime = startTime;
        this.endTime = endTime;
        this.days = days;
        this.classroom = classroom;
        this.instructor = instructor;
        this.students = new ArrayList<>();
        this.quota = 30; // Default quota
        this.remainingQuota = quota;
    }

    // Getters and Setters
    // ...

    public void enrollStudent(Student student) {
        if (remainingQuota > 0) {
            students.add(student);
            remainingQuota--;
            student.enrollInCourse(this);
        }
    }

    public void dropStudent(Student student) {
        students.remove(student);
        remainingQuota++;
        student.dropCourse(this);
    }

    public void increaseQuota(int increment) {
        quota += increment;
        remainingQuota += increment;
    }

    public void decreaseQuota(int decrement) {
        if (remainingQuota + decrement >= 0) {
            quota -= decrement;
            remainingQuota -= decrement;
        }
    }

    public void setDaysOfWeek(Set<String> days) {
        this.days = days;
    }

    public Set<String> getDaysOfWeek() {
        return days;
    }

    public int getQuota() {
        return quota;
    }

    public int getRemainingQuota() {
        return remainingQuota;
    }
}

/**
 * Represents an Instructor.
 */
 class Instructor {
    private String name;
    private String surname;
    private String title;
    private String specialty;
    private Set<Course> courses;

public Instructor() {
        this.courses = new HashSet<>();
    }
    public Instructor(String name, String surname, String title, String specialty) {
        this.name = name;
        this.surname = surname;
        this.title = title;
        this.specialty = specialty;
        this.courses = new HashSet<>();
    }

    // Getters and Setters
    // ...

    public void addCourse(Course course) {
        courses.add(course);
        course.setInstructor(this);
    }

    public void removeCourse(Course course) {
        courses.remove(course);
        course.setInstructor(null);
    }

    public void setSpecialty(String specialty) {
        this.specialty = specialty;
    }

    public String getSpecialty() {
        return specialty;
    }
}

/**
 * Represents a Student.
 */
 class Student {
    private String name;
    private String surname;
    private Set<Course> courses;

public Student() {
        this.courses = new HashSet<>();
    }
    public Student(String name, String surname) {
        this.name = name;
        this.surname = surname;
        this.courses = new HashSet<>();
    }

    // Getters and Setters
    // ...

    public void enrollInCourse(Course course) {
        courses.add(course);
    }

    public void dropCourse(Course course) {
        courses.remove(course);
    }
}

/**
 * Represents a Classroom.
 */
 class Classroom {
    private int id;
    private int capacity;
    private int floor;
    private String block;

public Classroom() {
    }
    public Classroom(int id, int capacity, int floor, String block) {
        this.id = id;
        this.capacity = capacity;
        this.floor = floor;
        this.block = block;
    }

    // Getters and Setters
    // ...

    public int getCapacity() {
        return capacity;
    }
}

/**
 * Represents an Academic Program.
 */
 class AcademicProgram {
    private List<Course> courses;

    public AcademicProgram() {
        this.courses = new ArrayList<>();
    }

    // Getters and Setters
    // ...

    public void addCourse(Course course) {
        courses.add(course);
    }

    public void removeCourse(Course course) {
        courses.remove(course);
    }

    public int calculateTotalClassroomCapacity() {
        int totalCapacity = 0;
        for (Course course : courses) {
            totalCapacity += course.getClassroom().getCapacity();
        }
        return totalCapacity;
    }

    public int calculateTotalStudentsInInstructorCourses(Instructor instructor) {
        int totalStudents = 0;
        for (Course course : courses) {
            if (course.getInstructor() == instructor) {
                totalStudents += course.getStudents().size();
            }
        }
        return totalStudents;
    }

    public double calculateAverageStudentGradeInCourse(Course course) {
        if (course.getStudents().isEmpty()) {
            return 0;
        }
        double totalGrade = 0;
        for (Student student : course.getStudents()) {
            totalGrade += student.getGrade(); // Assuming Student has a getGrade() method
        }
        return totalGrade / course.getStudents().size();
    }

    public int findCoursesOnSpecificDay(String day) {
        int courseCount = 0;
        for (Course course : courses) {
            if (course.getDaysOfWeek().contains(day)) {
                courseCount++;
            }
        }
        return courseCount;
    }

    public int calculateRemainingQuotaForInstructorCourses(Instructor instructor) {
        int remainingQuota = 0;
        for (Course course : courses) {
            if (course.getInstructor() == instructor) {
                remainingQuota += course.getRemainingQuota();
            }
        }
        return remainingQuota;
    }
}
/*=== COMPILE LOG ===
2025-06-30 01:24:21
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R6_AcademicProgram_sample5\src\FJC.java:9: 错误: 找不到符号
    private LocalTime startTime;
            ^
  符号:   类 LocalTime
  位置: 类 Course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R6_AcademicProgram_sample5\src\FJC.java:10: 错误: 找不到符号
    private LocalTime endTime;
            ^
  符号:   类 LocalTime
  位置: 类 Course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R6_AcademicProgram_sample5\src\FJC.java:18: 错误: 找不到符号
    public Course(String name, String code, LocalTime startTime, LocalTime endTime, Set<String> days, Classroom classroom, Instructor instructor) {
                                            ^
  符号:   类 LocalTime
  位置: 类 Course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R6_AcademicProgram_sample5\src\FJC.java:18: 错误: 找不到符号
    public Course(String name, String code, LocalTime startTime, LocalTime endTime, Set<String> days, Classroom classroom, Instructor instructor) {
                                                                 ^
  符号:   类 LocalTime
  位置: 类 Course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R6_AcademicProgram_sample5\src\FJC.java:100: 错误: 找不到符号
        course.setInstructor(this);
              ^
  符号:   方法 setInstructor(Instructor)
  位置: 类型为Course的变量 course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R6_AcademicProgram_sample5\src\FJC.java:105: 错误: 找不到符号
        course.setInstructor(null);
              ^
  符号:   方法 setInstructor(<空值>)
  位置: 类型为Course的变量 course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R6_AcademicProgram_sample5\src\FJC.java:191: 错误: 找不到符号
            totalCapacity += course.getClassroom().getCapacity();
                                   ^
  符号:   方法 getClassroom()
  位置: 类型为Course的变量 course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R6_AcademicProgram_sample5\src\FJC.java:199: 错误: 找不到符号
            if (course.getInstructor() == instructor) {
                      ^
  符号:   方法 getInstructor()
  位置: 类型为Course的变量 course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R6_AcademicProgram_sample5\src\FJC.java:200: 错误: 找不到符号
                totalStudents += course.getStudents().size();
                                       ^
  符号:   方法 getStudents()
  位置: 类型为Course的变量 course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R6_AcademicProgram_sample5\src\FJC.java:207: 错误: 找不到符号
        if (course.getStudents().isEmpty()) {
                  ^
  符号:   方法 getStudents()
  位置: 类型为Course的变量 course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R6_AcademicProgram_sample5\src\FJC.java:211: 错误: 找不到符号
        for (Student student : course.getStudents()) {
                                     ^
  符号:   方法 getStudents()
  位置: 类型为Course的变量 course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R6_AcademicProgram_sample5\src\FJC.java:212: 错误: 找不到符号
            totalGrade += student.getGrade(); // Assuming Student has a getGrade() method
                                 ^
  符号:   方法 getGrade()
  位置: 类型为Student的变量 student
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R6_AcademicProgram_sample5\src\FJC.java:214: 错误: 找不到符号
        return totalGrade / course.getStudents().size();
                                  ^
  符号:   方法 getStudents()
  位置: 类型为Course的变量 course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R6_AcademicProgram_sample5\src\FJC.java:230: 错误: 找不到符号
            if (course.getInstructor() == instructor) {
                      ^
  符号:   方法 getInstructor()
  位置: 类型为Course的变量 course
14 个错误
=== END COMPILE LOG ===*/
