import java.util.*;
import java.time.*;
import javafx.util.Pair;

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
     * Adds a course if it does not already exist.
     * @param course The course to add.
     * @return true if the course was added successfully, false otherwise.
     */
    public boolean addCourse(Course course) {
        return !courses.contains(course) && courses.add(course);
    }

    /**
     * Counts full-time and part-time students in a course.
     * @param course The course to count students for.
     * @return A Pair with the count of full-time and part-time students.
     */
    public Pair<Integer, Integer> countStudentsByType(Course course) {
        int fullTime = 0, partTime = 0;
        for (Student student : course.getCourses()) {
            if (student.getType() == StudentType.FULL_TIME) {
                fullTime++;
            } else if (student.getType() == StudentType.PART_TIME) {
                partTime++;
            }
        }
        return new Pair<>(fullTime, partTime);
    }

    /**
     * Counts the number of research-based and project-based courses.
     * @return A Pair with the count of research-based and project-based courses.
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

enum StudentType {
    PART_TIME,
    FULL_TIME
}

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
     * @return true if the student was enrolled successfully, false otherwise.
     */
    public boolean enroll(Course course, LocalDate currentDate) {
        if (courses.size() < 5 && !courses.contains(course)) {
            courses.add(course);
            course.getCourses().add(this);
            return true;
        }
        return false;
    }

    /**
     * Drops a course if the drop date is within the first two weeks after the semester opening date.
     * @param course The course to drop.
     * @param currentDate The current date.
     * @return true if the course was dropped successfully, false otherwise.
     */
    public boolean drop(Course course, LocalDate currentDate) {
        if (currentDate.isBefore(openningDate.plusDays(14)) && courses.contains(course)) {
            courses.remove(course);
            course.getCourses().remove(this);
            return true;
        }
        return false;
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

enum CourseType {
    RESEARCH_BASED,
    PROJECT_BASED
}

class Course {
    private String name;
    private CourseType type;
    private List<Student> courses;

    public Course(String name, CourseType type) {
        this.name = name;
        this.type = type;
        this.courses = new ArrayList<>();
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

    public List<Student> getCourses() {
        return courses;
    }

    public void setCourses(List<Student> courses) {
        this.courses = courses;
    }
}
/*=== COMPILE LOG ===
2025-06-28 22:17:37
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\UES_sample7\src\FJC.java:3: 错误: 程序包javafx.util不存在
import javafx.util.Pair;
                  ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\UES_sample7\src\FJC.java:30: 错误: 找不到符号
    public Pair<Integer, Integer> countStudentsByType(Course course) {
           ^
  符号:   类 Pair
  位置: 类 University
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\UES_sample7\src\FJC.java:46: 错误: 找不到符号
    public Pair<Integer, Integer> countCoursesByType() {
           ^
  符号:   类 Pair
  位置: 类 University
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\UES_sample7\src\FJC.java:39: 错误: 找不到符号
        return new Pair<>(fullTime, partTime);
                   ^
  符号:   类 Pair
  位置: 类 University
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\UES_sample7\src\FJC.java:55: 错误: 找不到符号
        return new Pair<>(research, project);
                   ^
  符号:   类 Pair
  位置: 类 University
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\UES_sample7\src\FJC.java:124: 错误: 找不到符号
        if (currentDate.isBefore(openningDate.plusDays(14)) && courses.contains(course)) {
                                 ^
  符号:   变量 openningDate
  位置: 类 Student
6 个错误
=== END COMPILE LOG ===*/
