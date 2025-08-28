import java.util.*;
import java.time.*;

/**
 * Represents a University entity.
 */
 class University {
    private List<Student> students;
    private List<Course> courses;
    private LocalDate openningDate;

    public University(LocalDate openningDate) {
        this.students = new ArrayList<>();
        this.courses = new ArrayList<>();
        this.openningDate = openningDate;
    }

    /**
     * Adds a new course if it doesn't already exist.
     * @param course The course to be added.
     * @return true if the course is successfully added, false otherwise.
     */
    public boolean addCourse(Course course) {
        return !courses.contains(course) && courses.add(course);
    }

    /**
     * Counts the number of full-time and part-time students enrolled in a course.
     * @param course The course to count students for.
     * @return A pair of integers representing the count of full-time and part-time students.
     */
    public Pair<Integer, Integer> countStudentsByType(Course course) {
        int fullTime = 0, partTime = 0;
        for (Student student : students) {
            if (student.getCourses().contains(course)) {
                if (student.getType() == StudentType.FULL_TIME) {
                    fullTime++;
                } else if (student.getType() == StudentType.PART_TIME) {
                    partTime++;
                }
            }
        }
        return new Pair<>(fullTime, partTime);
    }

    /**
     * Counts the number of research-based and project-based courses.
     * @return A pair of integers representing the count of research-based and project-based courses.
     */
    public Pair<Integer, Integer> countCoursesByType() {
        int research = 0, project = 0;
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

    public LocalDate getOpenningDate() {
        return openningDate;
    }

    public void setOpenningDate(LocalDate openningDate) {
        this.openningDate = openningDate;
    }
}

/**
 * Represents a student entity with a type (full-time or part-time) and a list of courses.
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
     * Enrolls a student in a course if they are not already enrolled in five courses and the course is valid.
     * @param course The course to enroll in.
     * @param currentDate The current date.
     * @return true if the student is successfully enrolled, false otherwise.
     */
    public boolean enroll(Course course, LocalDate currentDate) {
        if (courses.size() >= 5 || students.contains(course)) {
            return false;
        }
        courses.add(course);
        return true;
    }

    /**
     * Drops a course if the drop date is within the first two weeks after the semester opening date.
     * @param course The course to drop.
     * @param currentDate The current date.
     * @return true if the course is successfully dropped, false otherwise.
     */
    public boolean drop(Course course, LocalDate currentDate) {
        LocalDate dropDeadline = openningDate.plusDays(14);
        if (currentDate.isAfter(dropDeadline) || !courses.contains(course)) {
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
 * Represents a course entity with a name and a type (research-based or project-based).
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
 * Represents a pair of values.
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
 * Represents the type of a student (full-time or part-time).
 */
 enum StudentType {
    PART_TIME,
    FULL_TIME
}

/**
 * Represents the type of a course (research-based or project-based).
 */
 enum CourseType {
    RESEARCH_BASED,
    PROJECT_BASED
}
/*=== COMPILE LOG ===
2025-06-28 22:17:38
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\UES_sample4\src\FJC.java:111: 错误: 找不到符号
        if (courses.size() >= 5 || students.contains(course)) {
                                   ^
  符号:   变量 students
  位置: 类 Student
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\UES_sample4\src\FJC.java:125: 错误: 找不到符号
        LocalDate dropDeadline = openningDate.plusDays(14);
                                 ^
  符号:   变量 openningDate
  位置: 类 Student
2 个错误
=== END COMPILE LOG ===*/
