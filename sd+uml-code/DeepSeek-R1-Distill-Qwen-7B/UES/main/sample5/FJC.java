import java.util.ArrayList;
import java.util.List;

 class University {
    private List<Student> students;
    private List<Course> courses;
    private Date openingDate;

    public University() {
        this.openingDate = null;
    }

    public void setOpeningDate(Date openingDate) {
        this.openingDate = openingDate;
    }

    public List<Student> getStudents() {
        return students;
    }

    public void addCourse(Course course) {
        if (courses.contains(course)) {
            return false;
        }
        courses.add(course);
        return true;
    }

    public List<Course> getCourses() {
        return courses;
    }

    public Pair<Integer, Integer> countStudentsByType(Course course) {
        int fullTime = 0;
        int partTime = 0;
        for (Student student : course.getCourses()) {
            if (student.getType() == StudentType.FULL_TIME) {
                fullTime++;
            } else if (student.getType() == StudentType.PART_TIME) {
                partTime++;
            }
        }
        return new Pair<>(fullTime, partTime);
    }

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

    public void setStudents(List<Student> students) {
        this.students = students;
    }

    public void setCourses(List<Course> courses) {
        this.courses = courses;
    }

    public void setOpeningDate(Date openingDate) {
        this.openingDate = openingDate;
    }
}

 enum StudentType {
    FULL_TIME;
    PART_TIME;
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

    public void setStudents(List<Student> students) {
        this.students = students;
    }

    public void setCourses(List<Course> courses) {
        this.courses = courses;
    }

    public void setType(StudentType type) {
        this.type = type;
    }

    public boolean canEnroll(Course course, Date currentDate) {
        return course.getCourses().size() < 5 && 
               currentDate <= university.getOpeningDate().addDays(2);
    }

    public boolean enroll(Course course, Date currentDate) {
        if (course.getCourses().size() >= 5) {
            return false;
        }
        if (!university.addCourse(course)) {
            return false;
        }
        course.getCourses().add(this);
        return true;
    }

    public boolean drop(Course course, Date currentDate) {
        if (!course.getCourses().contains(this)) {
            return false;
        }
        Date openingDate = university.getOpeningDate();
        if (currentDate > openingDate.addDays(2)) {
            return false;
        }
        course.getCourses().remove(this);
        return true;
    }

    public void setType(StudentType type) {
        this.type = type;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setID(String id) {
        this.ID = id;
    }

    public String getName() {
        return name;
    }

    public String getID() {
        return ID;
    }

    public StudentType getType() {
        return type;
    }
}

 enum CourseType {
    RESEARCH_BASED;
    PROJECT_BASED;
}

 class Course {
    private String name;
    private CourseType type;

    public Course(String name, CourseType type) {
        this.name = name;
        this.type = type;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setType(CourseType type) {
        this.type = type;
    }

    public String getName() {
        return name;
    }

    public CourseType getType() {
        return type;
    }

    public boolean addCourse(Course course) {
        if (courses.contains(course)) {
            return false;
        }
        courses.add(course);
        return true;
    }

    public List<Course> getCourses() {
        return courses;
    }

    public void setStudents(List<Student> students) {
        this.students = students;
    }

    public void setCourses(List<Course> courses) {
        this.courses = courses;
    }

    public void setType(CourseType type) {
        this.type = type;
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

    public T2 getSecond() {
        return second;
    }

    public void setFirst(T1 first) {
        this.first = first;
    }

    public void setSecond(T2 second) {
        this.second = second;
    }
}
/*=== COMPILE LOG ===
2025-06-29 03:20:14
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\UES_sample5\src\FJC.java:74: 错误: 此处不需要枚举常量
    PART_TIME;
    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\UES_sample5\src\FJC.java:157: 错误: 此处不需要枚举常量
    PROJECT_BASED;
    ^
2 个错误
=== END COMPILE LOG ===*/
