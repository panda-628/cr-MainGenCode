import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Represents a student who can be enrolled in courses.
 */
class Student {
    private String id;
    private String name;
    private StudentType type;
    private List<Course> enrolledCourses;

public Student() {
        this.enrolledCourses = new ArrayList<>();
    }
    public Student(String id, String name, StudentType type) {
        this.id = id;
        this.name = name;
        this.type = type;
        this.enrolledCourses = new ArrayList<>();
    }

    // Getters and Setters
    public String getId() { return id; }
    public String getName() { return name; }
    public StudentType getType() { return type; }
    public List<Course> getEnrolledCourses() { return enrolledCourses; }
    public void addCourse(Course course) { enrolledCourses.add(course); }
    public void removeCourse(Course course) { enrolledCourses.remove(course); }
}

/**
 * Represents a course which students can enroll in.
 */
class Course {
    private String id;
    private String name;
    private CourseType type;
    private List<Student> enrolledStudents;

public Course() {
        this.enrolledStudents = new ArrayList<>();
    }
    public Course(String id, String name, CourseType type) {
        this.id = id;
        this.name = name;
        this.type = type;
        this.enrolledStudents = new ArrayList<>();
    }

    // Getters and Setters
    public String getId() { return id; }
    public String getName() { return name; }
    public CourseType getType() { return type; }
    public List<Student> getEnrolledStudents() { return enrolledStudents; }
    public void addStudent(Student student) { enrolledStudents.add(student); }
    public void removeStudent(Student student) { enrolledStudents.remove(student); }
}

/**
 * Represents the university managing students, courses, and their enrollments.
 */
 class University {
    private Map<String, Student> students;
    private Map<String, Course> courses;
    private LocalDate openingDate;

public University() {
        this.students = new HashMap<>();
        this.courses = new HashMap<>();
    }
    public University(LocalDate openingDate) {
        this.openingDate = openingDate;
        this.students = new HashMap<>();
        this.courses = new HashMap<>();
    }

    // Getters and Setters
    public Map<String, Student> getStudents() { return students; }
    public Map<String, Course> getCourses() { return courses; }
    public LocalDate getOpeningDate() { return openingDate; }
    public void setOpeningDate(LocalDate openingDate) { this.openingDate = openingDate; }

    /**
     * Enrolls a student in a course if conditions are met.
     * @param studentId The ID of the student.
     * @param courseId The ID of the course.
     * @return true if enrollment is successful, false otherwise.
     */
    public boolean enrollStudentInCourse(String studentId, String courseId) {
        Student student = students.get(studentId);
        Course course = courses.get(courseId);
        
        if (student == null || course == null) {
            return false;
        }
        
        if (student.getEnrolledCourses().size() >= 5) {
            return false;
        }
        
        if (course.getEnrolledStudents().contains(student)) {
            return false;
        }
        
        student.addCourse(course);
        course.addStudent(student);
        return true;
    }

    /**
     * Drops a course enrollment for a student if within the allowed period.
     * @param studentId The ID of the student.
     * @param courseId The ID of the course.
     * @param dropDate The date when the course is dropped.
     * @return true if drop is successful, false otherwise.
     */
    public boolean dropCourseEnrollment(String studentId, String courseId, LocalDate dropDate) {
        if (dropDate.isBefore(openingDate)) {
            return false;
        }
        
        long daysBetween = java.time.temporal.ChronoUnit.DAYS.between(openingDate, dropDate);
        if (daysBetween > 14) {
            return false;
        }
        
        Student student = students.get(studentId);
        Course course = courses.get(courseId);
        
        if (student == null || course == null) {
            return false;
        }
        
        student.removeCourse(course);
        course.removeStudent(student);
        return true;
    }

    /**
     * Adds a new course to the current semester.
     * @param course The course to be added.
     * @return true if the course is added successfully, false otherwise.
     */
    public boolean addCourse(Course course) {
        if (courses.containsKey(course.getId())) {
            return false;
        }
        courses.put(course.getId(), course);
        return true;
    }

    /**
     * Counts full-time and part-time students enrolled in a specific course.
     * @param courseId The ID of the course.
     * @return An array with full-time count at index 0 and part-time at index 1.
     */
    public int[] countStudentsInCourse(String courseId) {
        Course course = courses.get(courseId);
        if (course == null) {
            return new int[]{0, 0};
        }
        
        int fullTime = 0;
        int partTime = 0;
        for (Student student : course.getEnrolledStudents()) {
            if (student.getType() == StudentType.FULL_TIME) {
                fullTime++;
            } else {
                partTime++;
            }
        }
        return new int[]{fullTime, partTime};
    }

    /**
     * Counts the number of research-based and project-based courses.
     * @return An array with research count at index 0 and project at index 1.
     */
    public int[] countCourseTypes() {
        int research = 0;
        int project = 0;
        for (Course course : courses.values()) {
            if (course.getType() == CourseType.RESEARCH) {
                research++;
            } else {
                project++;
            }
        }
        return new int[]{research, project};
    }

    // Enumerations for StudentType and CourseType
 enum StudentType { FULL_TIME, PART_TIME }
 enum CourseType { RESEARCH, PROJECT }
}
/*=== COMPILE LOG ===
2025-06-29 22:15:10
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\UES_sample2\src\FJC.java:13: 错误: 找不到符号
    private StudentType type;
            ^
  符号:   类 StudentType
  位置: 类 Student
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\UES_sample2\src\FJC.java:16: 错误: 找不到符号
    public Student(String id, String name, StudentType type) {
                                           ^
  符号:   类 StudentType
  位置: 类 Student
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\UES_sample2\src\FJC.java:26: 错误: 找不到符号
    public StudentType getType() { return type; }
           ^
  符号:   类 StudentType
  位置: 类 Student
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\UES_sample2\src\FJC.java:38: 错误: 找不到符号
    private CourseType type;
            ^
  符号:   类 CourseType
  位置: 类 Course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\UES_sample2\src\FJC.java:41: 错误: 找不到符号
    public Course(String id, String name, CourseType type) {
                                          ^
  符号:   类 CourseType
  位置: 类 Course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\UES_sample2\src\FJC.java:51: 错误: 找不到符号
    public CourseType getType() { return type; }
           ^
  符号:   类 CourseType
  位置: 类 Course
6 个错误
=== END COMPILE LOG ===*/
