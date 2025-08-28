import java.util.*;

/**
 * Represents a University with students and courses.
 */
 class University {
    private List<Student> students;
    private List<Course> courses;
    private Date openningDate;

    public University(Date openningDate) {
        this.students = new ArrayList<>();
        this.courses = new ArrayList<>();
        this.openningDate = openningDate;
    }

    /**
     * Adds a course to the university's course list if it does not already exist.
     * @param course The course to be added.
     * @return true if the course is added successfully; false otherwise.
     */
    public boolean addCourse(Course course) {
        if (courses.contains(course)) {
            return false;
        }
        courses.add(course);
        return true;
    }

    /**
     * Counts the number of full-time and part-time students enrolled in a specific course.
     * @param course The course to count students in.
     * @return A pair containing the count of full-time and part-time students.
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
     * Counts the number of research-based and project-based courses.
     * @return A pair containing the count of research-based and project-based courses.
     */
    public Pair<Integer, Integer> countCoursesByType() {
        int research = 0;
        int project = 0;
        for (Course course : courses) {
            if (course.getType() == CourseType.RESEARCH_BASED) {
                research++;
            } else if (course.getType() == CourseType.PROJECT_BASED) {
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

    public Date getOpenningDate() {
        return openningDate;
    }

    public void setOpenningDate(Date openningDate) {
        this.openningDate = openningDate;
    }
}

/**
 * Represents a Student with a name, ID, type, and enrolled courses.
 */
 class Student {
    private String name;
    private String ID;
    private StudentType type;
    private List<Course> courses;

    public Student(String name, String ID, StudentType type) {
        this.name = name;
        this.ID = ID;
        this.type = type;
        this.courses = new ArrayList<>();
    }

    /**
     * Enrolls a student in a course if they are not already enrolled in five courses and if the course is valid.
     * @param course The course to enroll in.
     * @param currentDate The current date.
     * @return true if the student is enrolled successfully; false otherwise.
     */
    public boolean enroll(Course course, Date currentDate) {
        if (courses.size() >= 5 || !University.isCourseValid(course, currentDate)) {
            return false;
        }
        courses.add(course);
        return true;
    }

    /**
     * Drops a course by a student if the student is enrolled in it and the drop date is within the first two weeks after the semester opening date.
     * @param course The course to drop.
     * @param currentDate The current date.
     * @return true if the course is dropped successfully; false otherwise.
     */
    public boolean drop(Course course, Date currentDate) {
        if (!courses.contains(course) || !University.isDropWithinTwoWeeks(currentDate, openningDate)) {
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
}

/**
 * Represents a Course with a name and type.
 */
 class Course {
    private String name;
    private CourseType type;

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
 * Represents a Pair of two values.
 */
 class Pair<T, U> {
    private T first;
    private U second;

    public Pair(T first, U second) {
        this.first = first;
        this.second = second;
    }

    public T getFirst() {
        return first;
    }

    public void setFirst(T first) {
        this.first = first;
    }

    public U getSecond() {
        return second;
    }

    public void setSecond(U second) {
        this.second = second;
    }
}

/**
 * Utility class containing helper methods.
 */
 class University {
    private static final int TWO_WEEKS_IN_DAYS = 14;

    /**
     * Checks if a course is valid.
     * @param course The course to check.
     * @param currentDate The current date.
     * @return true if the course is valid; false otherwise.
     */
    public static boolean isCourseValid(Course course, Date currentDate) {
        // Implement validation logic here
        return true; // Placeholder
    }

    /**
     * Checks if the drop date is within the first two weeks after the semester opening date.
     * @param currentDate The current date.
     * @param openningDate The semester opening date.
     * @return true if the drop date is within two weeks; false otherwise.
     */
    public static boolean isDropWithinTwoWeeks(Date currentDate, Date openningDate) {
        long diffInMillies = currentDate.getTime() - openningDate.getTime();
        long diffInDays = diffInMillies / (1000 * 60 * 60 * 24);
        return diffInDays <= TWO_WEEKS_IN_DAYS;
    }
}
/*=== COMPILE LOG ===
2025-06-28 22:17:41
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\UES_sample6\src\FJC.java:233: 错误: 类重复: University
 class University {
 ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\UES_sample6\src\FJC.java:176: 错误: 找不到符号
    private CourseType type;
            ^
  符号:   类 CourseType
  位置: 类 Course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\UES_sample6\src\FJC.java:178: 错误: 找不到符号
    public Course(String name, CourseType type) {
                               ^
  符号:   类 CourseType
  位置: 类 Course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\UES_sample6\src\FJC.java:192: 错误: 找不到符号
    public CourseType getType() {
           ^
  符号:   类 CourseType
  位置: 类 Course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\UES_sample6\src\FJC.java:196: 错误: 找不到符号
    public void setType(CourseType type) {
                        ^
  符号:   类 CourseType
  位置: 类 Course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\UES_sample6\src\FJC.java:99: 错误: 找不到符号
    private StudentType type;
            ^
  符号:   类 StudentType
  位置: 类 Student
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\UES_sample6\src\FJC.java:102: 错误: 找不到符号
    public Student(String name, String ID, StudentType type) {
                                           ^
  符号:   类 StudentType
  位置: 类 Student
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\UES_sample6\src\FJC.java:154: 错误: 找不到符号
    public StudentType getType() {
           ^
  符号:   类 StudentType
  位置: 类 Student
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\UES_sample6\src\FJC.java:158: 错误: 找不到符号
    public void setType(StudentType type) {
                        ^
  符号:   类 StudentType
  位置: 类 Student
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\UES_sample6\src\FJC.java:40: 错误: 找不到符号
                if (student.getType() == StudentType.FULL_TIME) {
                                         ^
  符号:   变量 StudentType
  位置: 类 University
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\UES_sample6\src\FJC.java:58: 错误: 找不到符号
            if (course.getType() == CourseType.RESEARCH_BASED) {
                                    ^
  符号:   变量 CourseType
  位置: 类 University
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\UES_sample6\src\FJC.java:60: 错误: 找不到符号
            } else if (course.getType() == CourseType.PROJECT_BASED) {
                                           ^
  符号:   变量 CourseType
  位置: 类 University
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\UES_sample6\src\FJC.java:116: 错误: 找不到符号
        if (courses.size() >= 5 || !University.isCourseValid(course, currentDate)) {
                                              ^
  符号:   方法 isCourseValid(Course,Date)
  位置: 类 University
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\UES_sample6\src\FJC.java:130: 错误: 找不到符号
        if (!courses.contains(course) || !University.isDropWithinTwoWeeks(currentDate, openningDate)) {
                                                                                       ^
  符号:   变量 openningDate
  位置: 类 Student
14 个错误
=== END COMPILE LOG ===*/
