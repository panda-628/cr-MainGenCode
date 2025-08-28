import java.time.LocalDate;
import java.time.Period;
import java.util.ArrayList;
import java.util.List;

/**
 * Represents a university with students and courses.
 */
class University {
    private List<Student> students;
    private List<Course> courses;
    private LocalDate openingDate;

public University() {
        this.students = new ArrayList<>();
        this.courses = new ArrayList<>();
    }
    public University(LocalDate openingDate) {
        this.students = new ArrayList<>();
        this.courses = new ArrayList<>();
        this.openingDate = openingDate;
    }

    /**
     * Adds a new course to the university if it doesn't already exist.
     * @param course the course to add
     * @return true if the course was added successfully, false otherwise
     */
    public boolean addCourse(Course course) {
        if (!courses.contains(course)) {
            courses.add(course);
            return true;
        }
        return false;
    }

    /**
     * Counts the number of research-based and project-based courses.
     * @return an array where the first element is the count of research-based courses,
     * and the second element is the count of project-based courses
     */
    public int[] countCourseTypes() {
        int research = 0;
        int project = 0;
        for (Course course : courses) {
            if (course.getType().equals(CourseType.RESEARCH)) {
                research++;
            } else if (course.getType().equals(CourseType.PROJECT)) {
                project++;
            }
        }
        return new int[]{research, project};
    }

    public LocalDate getOpeningDate() {
        return openingDate;
    }

    public List<Course> getCourses() {
        return courses;
    }
}

/**
 * Represents a student who can enroll in courses.
 */
class Student {
    private String name;
    private String id;
    private StudentType type;
    private List<Course> courses;

public Student() {
        this.courses = new ArrayList<>();
    }
    public Student(String name, String id, StudentType type) {
        this.name = name;
        this.id = id;
        this.type = type;
        this.courses = new ArrayList<>();
    }

    /**
     * Enrolls the student in a course if they have fewer than 5 courses and the course is valid.
     * @param course the course to enroll in
     * @return true if enrollment was successful, false otherwise
     */
    public boolean enrollCourse(Course course) {
        if (courses.size() < 5 && !courses.contains(course)) {
            courses.add(course);
            course.addStudent(this);
            return true;
        }
        return false;
    }

    /**
     * Drops a course if within the allowed period.
     * @param course the course to drop
     * @param dropDate the date the student wants to drop
     * @return true if the course was dropped successfully, false otherwise
     */
    public boolean dropCourse(Course course, LocalDate dropDate) {
        if (courses.contains(course)) {
            int days = Period.between(University.getOpeningDate(), dropDate).getDays();
            if (days <= 14) {
                courses.remove(course);
                course.removeStudent(this);
                return true;
            }
        }
        return false;
    }

    // Getters and Setters
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public StudentType getType() { return type; }
    public void setType(StudentType type) { this.type = type; }
    public List<Course> getCourses() { return courses; }
    public void setCourses(List<Course> courses) { this.courses = courses; }
}

/**
 * Represents a course that students can enroll in.
 */
class Course {
    private String name;
    private CourseType type;
    private List<Student> students;

public Course() {
        this.students = new ArrayList<>();
    }
    public Course(String name, CourseType type) {
        this.name = name;
        this.type = type;
        this.students = new ArrayList<>();
    }

    /**
     * Adds a student to this course.
     * @param student the student to add
     */
    public void addStudent(Student student) {
        if (!students.contains(student)) {
            students.add(student);
        }
    }

    /**
     * Removes a student from this course.
     * @param student the student to remove
     */
    public void removeStudent(Student student) {
        students.remove(student);
    }

    /**
     * Counts the number of full-time and part-time students enrolled in this course.
     * @return an array where the first element is the count of full-time students,
     * and the second element is the count of part-time students
     */
    public int[] countStudentsByType() {
        int fullTime = 0;
        int partTime = 0;
        for (Student student : students) {
            if (student.getType() == StudentType.FULL_TIME) {
                fullTime++;
            } else {
                partTime++;
            }
        }
        return new int[]{fullTime, partTime};
    }

    // Getters and Setters
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public CourseType getType() { return type; }
    public void setType(CourseType type) { this.type = type; }
    public List<Student> getStudents() { return students; }
    public void setStudents(List<Student> students) { this.students = students; }
}

/**
 * Enum representing the type of a student.
 */
enum StudentType {
    FULL_TIME,
    PART_TIME
}

/**
 * Enum representing the type of a course.
 */
enum CourseType {
    RESEARCH,
    PROJECT
}
/*=== COMPILE LOG ===
2025-06-29 22:13:25
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\UES_sample9\src\FJC.java:98: 错误: 无法从静态上下文中引用非静态 方法 getOpeningDate()
            int days = Period.between(University.getOpeningDate(), dropDate).getDays();
                                                ^
1 个错误
=== END COMPILE LOG ===*/
