import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

 class University {
    private List<Student> students;
    private List<Course> courses;
    private LocalDate openningDate;

    public University(LocalDate openningDate) {
        this.students = new ArrayList<>();
        this.courses = new ArrayList<>();
        this.openningDate = openningDate;
    }

    public boolean addCourse(Course course) {
        if (course == null || courses.contains(course)) {
            return false;
        }
        courses.add(course);
        return true;
    }

    public Pair<Integer, Integer> countStudentsByType(Course course) {
        if (!courses.contains(course)) {
            return new Pair<>(0, 0);
        }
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

    public boolean enroll(Course course, LocalDate currentDate) {
        if (course == null || courses.size() >= 5 || !course.getCourses().contains(this)) {
            return false;
        }
        courses.add(course);
        course.getCourses().add(this);
        return true;
    }

    public boolean drop(Course course, LocalDate currentDate) {
        if (!courses.contains(course) || currentDate.isAfter(openningDate.plusDays(14))) {
            return false;
        }
        courses.remove(course);
        course.getCourses().remove(this);
        return true;
    }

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
    private List<Student> students;

    public Course(String name, CourseType type) {
        this.name = name;
        this.type = type;
        this.students = new ArrayList<>();
    }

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

    public List<Student> getStudents() {
        return students;
    }

    public void setStudents(List<Student> students) {
        this.students = students;
    }
}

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
2025-06-28 22:17:36
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\UES_sample8\src\FJC.java:100: 错误: 找不到符号
        if (course == null || courses.size() >= 5 || !course.getCourses().contains(this)) {
                                                            ^
  符号:   方法 getCourses()
  位置: 类型为Course的变量 course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\UES_sample8\src\FJC.java:104: 错误: 找不到符号
        course.getCourses().add(this);
              ^
  符号:   方法 getCourses()
  位置: 类型为Course的变量 course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\UES_sample8\src\FJC.java:109: 错误: 找不到符号
        if (!courses.contains(course) || currentDate.isAfter(openningDate.plusDays(14))) {
                                                             ^
  符号:   变量 openningDate
  位置: 类 Student
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\UES_sample8\src\FJC.java:113: 错误: 找不到符号
        course.getCourses().remove(this);
              ^
  符号:   方法 getCourses()
  位置: 类型为Course的变量 course
4 个错误
=== END COMPILE LOG ===*/
