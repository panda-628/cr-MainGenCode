import java.util.*;

/**
 * Represents a University with students, courses, and an opening date.
 */
 class University {
    private List<Student> students;
    private List<Course> courses;
    private Date openningDate;

    public University() {
        this.students = new ArrayList<>();
        this.courses = new ArrayList<>();
    }

    /**
     * Adds a course to the university's list of courses if it doesn't already exist.
     * @param course The course to add.
     * @return true if the course is added successfully, false otherwise.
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
     * @param course The course to count students for.
     * @return A Pair containing the count of full-time and part-time students.
     */
    public Pair<Integer, Integer> countStudentsByType(Course course) {
        int fullTime = 0, partTime = 0;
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
     * Counts the total number of research-based and project-based courses.
     * @return A Pair containing the count of research-based and project-based courses.
     */
    public Pair<Integer, Integer> countCoursesByType() {
        int research = 0, project = 0;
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

    public Date getOpenningDate() {
        return openningDate;
    }

    public void setOpenningDate(Date openningDate) {
        this.openningDate = openningDate;
    }
}

/**
 * Enum representing the type of student.
 */
enum StudentType {
    PART_TIME, FULL_TIME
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
     * Enrolls a student in a course if they are currently registered in fewer than five courses and the course is valid.
     * @param course The course to enroll in.
     * @param currentDate The current date.
     * @return true if the student is enrolled successfully, false otherwise.
     */
    public boolean enroll(Course course, Date currentDate) {
        if (courses.size() >= 5 || !courseIsValid(course, currentDate)) {
            return false;
        }
        courses.add(course);
        return true;
    }

    /**
     * Drops a course by a student only within the first two weeks after the semester opening date.
     * @param course The course to drop.
     * @param currentDate The current date.
     * @return true if the course is dropped successfully, false otherwise.
     */
    public boolean drop(Course course, Date currentDate) {
        if (!courses.contains(course)) {
            return false;
        }
        long diffInMillies = currentDate.getTime() - getOpenningDate().getTime();
        long diffInDays = diffInMillies / (1000 * 60 * 60 * 24);
        if (diffInDays > 14) {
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

    private boolean courseIsValid(Course course, Date currentDate) {
        // Additional logic to validate course can be added here
        return true;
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
 * Simple Pair class implementation.
 */
class Pair<F, S> {
    private F first;
    private S second;

    public Pair(F first, S second) {
        this.first = first;
        this.second = second;
    }

    public F getFirst() {
        return first;
    }

    public void setFirst(F first) {
        this.first = first;
    }

    public S getSecond() {
        return second;
    }

    public void setSecond(S second) {
        this.second = second;
    }
}
/*=== COMPILE LOG ===
2025-06-28 22:17:40
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\UES_sample1\src\FJC.java:190: 错误: 找不到符号
    private CourseType type;
            ^
  符号:   类 CourseType
  位置: 类 Course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\UES_sample1\src\FJC.java:192: 错误: 找不到符号
    public Course(String name, CourseType type) {
                               ^
  符号:   类 CourseType
  位置: 类 Course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\UES_sample1\src\FJC.java:206: 错误: 找不到符号
    public CourseType getType() {
           ^
  符号:   类 CourseType
  位置: 类 Course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\UES_sample1\src\FJC.java:210: 错误: 找不到符号
    public void setType(CourseType type) {
                        ^
  符号:   类 CourseType
  位置: 类 Course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\UES_sample1\src\FJC.java:55: 错误: 找不到符号
            if (course.getType() == CourseType.RESEARCH_BASED) {
                                    ^
  符号:   变量 CourseType
  位置: 类 University
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\UES_sample1\src\FJC.java:137: 错误: 找不到符号
        long diffInMillies = currentDate.getTime() - getOpenningDate().getTime();
                                                     ^
  符号:   方法 getOpenningDate()
  位置: 类 Student
6 个错误
=== END COMPILE LOG ===*/
