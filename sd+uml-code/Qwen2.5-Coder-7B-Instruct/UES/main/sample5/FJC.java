import java.util.*;
import java.time.*;

/**
 * Represents a University with students and courses.
 */
 class University {
    private List<Student> students;
    private List<Course> courses;
    private LocalDate openningDate;

    /**
     * Constructor to initialize the University.
     * @param openningDate The opening date of the semester.
     */
    public University(LocalDate openningDate) {
        this.students = new ArrayList<>();
        this.courses = new ArrayList<>();
        this.openningDate = openningDate;
    }

    /**
     * Adds a new course to the university if it does not already exist.
     * @param course The course to add.
     * @return True if the course is added successfully, false otherwise.
     */
    public boolean addCourse(Course course) {
        if (courses.contains(course)) {
            return false;
        }
        courses.add(course);
        return true;
    }

    /**
     * Counts full-time and part-time students in a given course.
     * @param course The course to check.
     * @return A pair of integers representing the counts of full-time and part-time students.
     */
    public Pair<Integer, Integer> countStudentsByType(Course course) {
        int fullTime = 0;
        int partTime = 0;
        for (Student student : students) {
            if (student.getCourses().contains(course)) {
                if (student.getType() == StudentType.FULL_TIME) {
                    fullTime++;
                } else {
                    partTime++;
                }
            }
        }
        return new Pair<>(fullTime, partTime);
    }

    /**
     * Counts research-based and project-based courses.
     * @return A pair of integers representing the counts of research-based and project-based courses.
     */
    public Pair<Integer, Integer> countCoursesByType() {
        int research = 0;
        int project = 0;
        for (Course course : courses) {
            if (course.getType() == CourseType.RESEARCH_BASED) {
                research++;
            } else {
                project++;
            }
        }
        return new Pair<>(research, project);
    }

    // Getters and Setters
    public List<Student> getStudents() {
        return students;
    }

    public void setStudents(List<Student> students) {
        this.students = students;
    }

    public List<Course> getCourses() {
        return courses;
    }

    public void setCourses(List<Course> courses) {
        this.courses = courses;
    }

    public LocalDate getOpenningDate() {
        return openningDate;
    }

    public void setOpenningDate(LocalDate openningDate) {
        this.openningDate = openningDate;
    }
}

/**
 * Represents a Student with a name, ID, type, and courses.
 */
 class Student {
    private String name;
    private String ID;
    private StudentType type;
    private List<Course> courses;

    /**
     * Constructor to initialize the Student.
     * @param name The name of the student.
     * @param ID The ID of the student.
     * @param type The type of the student (PART_TIME or FULL_TIME).
     */
    public Student(String name, String ID, StudentType type) {
        this.name = name;
        this.ID = ID;
        this.type = type;
        this.courses = new ArrayList<>();
    }

    /**
     * Enrolls a student in a course if they are not already enrolled in five courses and the course is valid.
     * @param course The course to enroll in.
     * @param currentDate The current date.
     * @return True if the student is enrolled successfully, false otherwise.
     */
    public boolean enroll(Course course, LocalDate currentDate) {
        if (courses.size() >= 5 || !isCourseValid(course)) {
            return false;
        }
        courses.add(course);
        return true;
    }

    /**
     * Drops a course if the student is enrolled and the drop date is within the first two weeks after the semester opening date.
     * @param course The course to drop.
     * @param currentDate The current date.
     * @return True if the course is dropped successfully, false otherwise.
     */
    public boolean drop(Course course, LocalDate currentDate) {
        if (!courses.contains(course) || !isDropDateValid(currentDate)) {
            return false;
        }
        courses.remove(course);
        return true;
    }

    // Getters and Setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getID() {
        return ID;
    }

    public void setID(String ID) {
        this.ID = ID;
    }

    public StudentType getType() {
        return type;
    }

    public void setType(StudentType type) {
        this.type = type;
    }

    public List<Course> getCourses() {
        return courses;
    }

    public void setCourses(List<Course> courses) {
        this.courses = courses;
    }

    // Helper Methods
    private boolean isDropDateValid(LocalDate currentDate) {
        return currentDate.isBefore(openningDate.plusDays(14));
    }

    private boolean isCourseValid(Course course) {
        return !courses.contains(course);
    }
}

/**
 * Represents a Course with a name and type.
 */
 class Course {
    private String name;
    private CourseType type;

    /**
     * Constructor to initialize the Course.
     * @param name The name of the course.
     * @param type The type of the course (RESEARCH_BASED or PROJECT_BASED).
     */
    public Course(String name, CourseType type) {
        this.name = name;
        this.type = type;
    }

    // Getters and Setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public CourseType getType() {
        return type;
    }

    public void setType(CourseType type) {
        this.type = type;
    }
}

/**
 * Represents a simple pair of integers.
 */
 class Pair<T1, T2> {
    private T1 first;
    private T2 second;

    public Pair(T1 first, T2 second) {
        this.first = first;
        this.second = second;
    }

    public T1 getFirst() {
        return first;
    }

    public void setFirst(T1 first) {
        this.first = first;
    }

    public T2 getSecond() {
        return second;
    }

    public void setSecond(T2 second) {
        this.second = second;
    }
}
/*=== COMPILE LOG ===
2025-06-28 22:17:39
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\UES_sample5\src\FJC.java:196: 错误: 找不到符号
    private CourseType type;
            ^
  符号:   类 CourseType
  位置: 类 Course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\UES_sample5\src\FJC.java:203: 错误: 找不到符号
    public Course(String name, CourseType type) {
                               ^
  符号:   类 CourseType
  位置: 类 Course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\UES_sample5\src\FJC.java:217: 错误: 找不到符号
    public CourseType getType() {
           ^
  符号:   类 CourseType
  位置: 类 Course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\UES_sample5\src\FJC.java:221: 错误: 找不到符号
    public void setType(CourseType type) {
                        ^
  符号:   类 CourseType
  位置: 类 Course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\UES_sample5\src\FJC.java:104: 错误: 找不到符号
    private StudentType type;
            ^
  符号:   类 StudentType
  位置: 类 Student
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\UES_sample5\src\FJC.java:113: 错误: 找不到符号
    public Student(String name, String ID, StudentType type) {
                                           ^
  符号:   类 StudentType
  位置: 类 Student
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\UES_sample5\src\FJC.java:165: 错误: 找不到符号
    public StudentType getType() {
           ^
  符号:   类 StudentType
  位置: 类 Student
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\UES_sample5\src\FJC.java:169: 错误: 找不到符号
    public void setType(StudentType type) {
                        ^
  符号:   类 StudentType
  位置: 类 Student
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\UES_sample5\src\FJC.java:45: 错误: 找不到符号
                if (student.getType() == StudentType.FULL_TIME) {
                                         ^
  符号:   变量 StudentType
  位置: 类 University
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\UES_sample5\src\FJC.java:63: 错误: 找不到符号
            if (course.getType() == CourseType.RESEARCH_BASED) {
                                    ^
  符号:   变量 CourseType
  位置: 类 University
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\UES_sample5\src\FJC.java:183: 错误: 找不到符号
        return currentDate.isBefore(openningDate.plusDays(14));
                                    ^
  符号:   变量 openningDate
  位置: 类 Student
11 个错误
=== END COMPILE LOG ===*/
