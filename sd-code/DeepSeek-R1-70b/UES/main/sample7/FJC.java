import java.time.LocalDate;
import java.time.Period;
import java.util.*;

/**
 * Represents a student enrolled in the university.
 */
class Student {
    private String name;
    private String id;
    private StudentType type;
    private Set<Enrollment> enrollments;

public Student() {
        this.enrollments = new HashSet<>();
    }
    public Student(String name, String id, StudentType type) {
        this.name = name;
        this.id = id;
        this.type = type;
        this.enrollments = new HashSet<>();
    }

    // Getters and Setters
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public StudentType getType() { return type; }
    public void setType(StudentType type) { this.type = type; }
    public Set<Enrollment> getEnrollments() { return enrollments; }
    public void setEnrollments(Set<Enrollment> enrollments) { this.enrollments = enrollments; }
}

/**
 * Represents a course offered by the university.
 */
class Course {
    private String id;
    private String name;
    private CourseType type;
    private Semester semester;

public Course() {
    }
    public Course(String id, String name, CourseType type, Semester semester) {
        this.id = id;
        this.name = name;
        this.type = type;
        this.semester = semester;
    }

    // Getters and Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public CourseType getType() { return type; }
    public void setType(CourseType type) { this.type = type; }
    public Semester getSemester() { return semester; }
    public void setSemester(Semester semester) { this.semester = semester; }
}

/**
 * Represents an enrollment of a student in a course.
 */
class Enrollment {
    private Student student;
    private Course course;
    private LocalDate enrollmentDate;
    private LocalDate dropDate;

public Enrollment() {
        this.dropDate = null;
    }
    public Enrollment(Student student, Course course, LocalDate enrollmentDate) {
        this.student = student;
        this.course = course;
        this.enrollmentDate = enrollmentDate;
        this.dropDate = null;
    }

    // Getters and Setters
    public Student getStudent() { return student; }
    public void setStudent(Student student) { this.student = student; }
    public Course getCourse() { return course; }
    public void setCourse(Course course) { this.course = course; }
    public LocalDate getEnrollmentDate() { return enrollmentDate; }
    public void setEnrollmentDate(LocalDate enrollmentDate) { this.enrollmentDate = enrollmentDate; }
    public LocalDate getDropDate() { return dropDate; }
    public void setDropDate(LocalDate dropDate) { this.dropDate = dropDate; }
}

/**
 * Represents a semester with an opening date.
 */
class Semester {
    private LocalDate openingDate;
    private List<Course> courses;

public Semester() {
        this.courses = new ArrayList<>();
    }
    public Semester(LocalDate openingDate) {
        this.openingDate = openingDate;
        this.courses = new ArrayList<>();
    }

    // Getters and Setters
    public LocalDate getOpeningDate() { return openingDate; }
    public void setOpeningDate(LocalDate openingDate) { this.openingDate = openingDate; }
    public List<Course> getCourses() { return courses; }
    public void setCourses(List<Course> courses) { this.courses = courses; }

    /**
     * Checks if a given date is within the first two weeks of the semester.
     *
     * @param date The date to check
     * @return true if within the first two weeks, false otherwise
     */
    public boolean isWithinFirstTwoWeeks(LocalDate date) {
        return Period.between(openingDate, date).getDays() <= 14;
    }
}

/**
 * Enum for student types.
 */
enum StudentType {
    FULL_TIME,
    PART_TIME
}

/**
 * Enum for course types.
 */
enum CourseType {
    RESEARCH_BASED,
    PROJECT_BASED
}

/**
 * Main university class managing students and courses.
 */
 class University {
    private List<Student> students;
    private Semester currentSemester;

public University() {
        this.students = new ArrayList<>();
    }
    public University(Semester currentSemester) {
        this.currentSemester = currentSemester;
        this.students = new ArrayList<>();
    }

    // Getters and Setters
    public List<Student> getStudents() { return students; }
    public void setStudents(List<Student> students) { this.students = students; }
    public Semester getCurrentSemester() { return currentSemester; }
    public void setCurrentSemester(Semester currentSemester) { this.currentSemester = currentSemester; }

    /**
     * Enrolls a student in a course if possible.
     *
     * @param student The student to enroll
     * @param course The course to enroll in
     * @param enrollmentDate The date of enrollment
     * @return true if enrollment is successful, false otherwise
     */
    public boolean enrollStudentInCourse(Student student, Course course, LocalDate enrollmentDate) {
        if (student.getEnrollments().size() >= 5) {
            return false;
        }
        if (!course.getSemester().equals(currentSemester)) {
            return false;
        }
        Enrollment enrollment = new Enrollment(student, course, enrollmentDate);
        student.getEnrollments().add(enrollment);
        return true;
    }

    /**
     * Drops a course for a student if within the allowed period.
     *
     * @param enrollment The enrollment to drop
     * @param dropDate The date of dropping
     * @return true if drop is successful, false otherwise
     */
    public boolean dropCourse(Enrollment enrollment, LocalDate dropDate) {
        if (!enrollment.getCourse().getSemester().isWithinFirstTwoWeeks(dropDate)) {
            return false;
        }
        enrollment.setDropDate(dropDate);
        return true;
    }

    /**
     * Adds a new course to the current semester.
     *
     * @param course The course to add
     * @return true if added successfully, false otherwise
     */
    public boolean addCourseToSemester(Course course) {
        if (currentSemester.getCourses().contains(course)) {
            return false;
        }
        currentSemester.getCourses().add(course);
        return true;
    }

    /**
     * Counts full-time and part-time students in a course.
     *
     * @param course The course to count students in
     * @return An array with full-time count and part-time count
     */
    public int[] countStudentsInCourse(Course course) {
        int fullTime = 0;
        int partTime = 0;
        for (Enrollment enrollment : course.getStudentEnrollments()) {
            if (enrollment.getStudent().getType() == StudentType.FULL_TIME) {
                fullTime++;
            } else {
                partTime++;
            }
        }
        return new int[]{fullTime, partTime};
    }

    /**
     * Counts the number of research-based and project-based courses in the current semester.
     *
     * @return An array with research-based count and project-based count
     */
    public int[] countCourseTypesInSemester() {
        int researchBased = 0;
        int projectBased = 0;
        for (Course course : currentSemester.getCourses()) {
            if (course.getType() == CourseType.RESEARCH_BASED) {
                researchBased++;
            } else {
                projectBased++;
            }
        }
        return new int[]{researchBased, projectBased};
    }
}
/*=== COMPILE LOG ===
2025-06-29 22:13:53
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\UES_sample7\src\FJC.java:207: 错误: 找不到符号
        for (Enrollment enrollment : course.getStudentEnrollments()) {
                                           ^
  符号:   方法 getStudentEnrollments()
  位置: 类型为Course的变量 course
1 个错误
=== END COMPILE LOG ===*/
