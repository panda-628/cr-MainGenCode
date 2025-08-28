import java.util.Date;
import java.util.List;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;
import java.util.Map;
import java.util.HashMap;

/**
 * Represents a university with students and courses.
 */
 class University {
    private List<Student> students;
    private List<Course> courses;
    private Date openningDate;

    /**
     * Initializes a new University with the given opening date.
     * @param openningDate The opening date of the semester.
     */
    public University(Date openningDate) {
        this.students = new ArrayList<>();
        this.courses = new ArrayList<>();
        this.openningDate = openningDate;
    }

    /**
     * Adds a course to the university.
     * @param course The course to add.
     * @return True if the course is added successfully, false otherwise.
     */
    public boolean addCourse(Course course) {
        if (!courses.contains(course)) {
            courses.add(course);
            return true;
        }
        return false;
    }

    /**
     * Counts the number of full-time and part-time students in a specific course.
     * @param course The course to count students for.
     * @return A pair of integers representing the count of full-time and part-time students.
     */
    public Pair<Integer, Integer> countStudentsByType(Course course) {
        int fullTimeCount = 0;
        int partTimeCount = 0;
        for (Student student : students) {
            if (student.getCourses().contains(course)) {
                if (student.getType() == StudentType.FULL_TIME) {
                    fullTimeCount++;
                } else if (student.getType() == StudentType.PART_TIME) {
                    partTimeCount++;
                }
            }
        }
        return new Pair<>(fullTimeCount, partTimeCount);
    }

    /**
     * Counts the number of research-based and project-based courses.
     * @return A pair of integers representing the count of research-based and project-based courses.
     */
    public Pair<Integer, Integer> countCoursesByType() {
        int researchCount = 0;
        int projectCount = 0;
        for (Course course : courses) {
            if (course.getType() == CourseType.RESEARCH_BASED) {
                researchCount++;
            } else if (course.getType() == CourseType.PROJECT_BASED) {
                projectCount++;
            }
        }
        return new Pair<>(researchCount, projectCount);
    }
}

/**
 * Represents a student at the university.
 */
 class Student {
    private String name;
    private String ID;
    private StudentType type;
    private List<Course> courses;

    /**
     * Initializes a new Student with the given name, ID, and type.
     * @param name The name of the student.
     * @param ID The ID of the student.
     * @param type The type of the student (full-time or part-time).
     */
    public Student(String name, String ID, StudentType type) {
        this.name = name;
        this.ID = ID;
        this.type = type;
        this.courses = new ArrayList<>();
    }

    /**
     * Enrolls a student in a course if they are not already enrolled and the course is valid.
     * @param course The course to enroll in.
     * @param currentDate The current date to check enrollment validity.
     * @return True if the student is successfully enrolled, false otherwise.
     */
    public boolean enroll(Course course, Date currentDate) {
        if (courses.size() < 5 && !courses.contains(course)) {
            courses.add(course);
            return true;
        }
        return false;
    }

    /**
     * Drops a course by a student if the drop date is within the first two weeks after the opening date.
     * @param course The course to drop.
     * @param currentDate The current date to check drop validity.
     * @return True if the course is successfully dropped, false otherwise.
     */
    public boolean drop(Course course, Date currentDate) {
        long timeDifference = currentDate.getTime() - openningDate.getTime();
        long twoWeeksInMilliseconds = 14 * 24 * 60 * 60 * 1000;
        if (timeDifference <= twoWeeksInMilliseconds && courses.contains(course)) {
            courses.remove(course);
            return true;
        }
        return false;
    }

    /**
     * Represents a type of student.
     */
 enum StudentType {
        PART_TIME,
        FULL_TIME
    }
}

/**
 * Represents a course at the university.
 */
 class Course {
    private String name;
    private CourseType type;

    /**
     * Initializes a new Course with the given name and type.
     * @param name The name of the course.
     * @param type The type of the course (research-based or project-based).
     */
    public Course(String name, CourseType type) {
        this.name = name;
        this.type = type;
    }

    /**
     * Represents a type of course.
     */
 enum CourseType {
        RESEARCH_BASED,
        PROJECT_BASED
    }
}

/**
 * Represents a simple pair of two values.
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

    public T2 getSecond() {
        return second;
    }
}
/*=== COMPILE LOG ===
2025-06-28 22:17:34
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\UES_sample2\src\FJC.java:49: 错误: 找不到符号
            if (student.getCourses().contains(course)) {
                       ^
  符号:   方法 getCourses()
  位置: 类型为Student的变量 student
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\UES_sample2\src\FJC.java:50: 错误: 找不到符号
                if (student.getType() == StudentType.FULL_TIME) {
                           ^
  符号:   方法 getType()
  位置: 类型为Student的变量 student
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\UES_sample2\src\FJC.java:50: 错误: 找不到符号
                if (student.getType() == StudentType.FULL_TIME) {
                                         ^
  符号:   变量 StudentType
  位置: 类 University
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\UES_sample2\src\FJC.java:52: 错误: 找不到符号
                } else if (student.getType() == StudentType.PART_TIME) {
                                  ^
  符号:   方法 getType()
  位置: 类型为Student的变量 student
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\UES_sample2\src\FJC.java:52: 错误: 找不到符号
                } else if (student.getType() == StudentType.PART_TIME) {
                                                ^
  符号:   变量 StudentType
  位置: 类 University
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\UES_sample2\src\FJC.java:68: 错误: 找不到符号
            if (course.getType() == CourseType.RESEARCH_BASED) {
                      ^
  符号:   方法 getType()
  位置: 类型为Course的变量 course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\UES_sample2\src\FJC.java:68: 错误: 找不到符号
            if (course.getType() == CourseType.RESEARCH_BASED) {
                                    ^
  符号:   变量 CourseType
  位置: 类 University
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\UES_sample2\src\FJC.java:70: 错误: 找不到符号
            } else if (course.getType() == CourseType.PROJECT_BASED) {
                             ^
  符号:   方法 getType()
  位置: 类型为Course的变量 course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\UES_sample2\src\FJC.java:70: 错误: 找不到符号
            } else if (course.getType() == CourseType.PROJECT_BASED) {
                                           ^
  符号:   变量 CourseType
  位置: 类 University
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\UES_sample2\src\FJC.java:121: 错误: 找不到符号
        long timeDifference = currentDate.getTime() - openningDate.getTime();
                                                      ^
  符号:   变量 openningDate
  位置: 类 Student
10 个错误
=== END COMPILE LOG ===*/
