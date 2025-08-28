import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

 class University {
    private LocalDate openingDate;
    private List<Student> students;
    private List<Course> courses;

public University() {
        this.students = new ArrayList<>();
        this.courses = new ArrayList<>();
    }
    public University(String openingDate) {
        setOpeningDate(openingDate);
        this.students = new ArrayList<>();
        this.courses = new ArrayList<>();
    }

    // Getters and Setters
    public LocalDate getOpeningDate() {
        return openingDate;
    }

    public void setOpeningDate(LocalDate openingDate) {
        this.openingDate = openingDate;
    }

    public void setOpeningDate(String openingDate) {
        this.openingDate = LocalDate.parse(openingDate);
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

    /**
     * Enrolls a student in a course if:
     * - Student is registered in < 5 courses
     * - Course exists in the university
     * - Student is admitted to the university
     * - Student is not already enrolled in the course
     *
     * @param student Student to enroll
     * @param course Course to enroll in
     * @return true if enrollment succeeds, false otherwise
     */
    public boolean enrollStudent(Student student, Course course) {
        if (student == null || course == null) {
            return false;
        }
        if (!students.contains(student) || !courses.contains(course)) {
            return false;
        }
        if (student.getEnrolledCourses().size() >= 5) {
            return false;
        }
        if (student.getEnrolledCourses().contains(course)) {
            return false;
        }

        student.getEnrolledCourses().add(course);
        course.getEnrolledStudents().add(student);
        return true;
    }

    /**
     * Drops a course for a student if:
     * - Drop date is within 14 days after the opening date
     * - Student is enrolled in the course
     *
     * @param student Student dropping the course
     * @param course Course to drop
     * @param dropDate Date of drop (yyyy-MM-dd)
     * @return true if drop succeeds, false otherwise
     * @throws java.time.format.DateTimeParseException if dropDate is invalid
     */
    public boolean dropCourse(Student student, Course course, String dropDate) {
        if (student == null || course == null || dropDate == null) {
            return false;
        }
        LocalDate dropLocalDate = LocalDate.parse(dropDate);
        long daysAfterOpening = ChronoUnit.DAYS.between(openingDate, dropLocalDate);
        if (daysAfterOpening < 0 || daysAfterOpening > 14) {
            return false;
        }
        if (!student.getEnrolledCourses().contains(course) || 
            !course.getEnrolledStudents().contains(student)) {
            return false;
        }

        student.getEnrolledCourses().remove(course);
        course.getEnrolledStudents().remove(student);
        return true;
    }

    /**
     * Adds a new course to the university if it doesn't already exist.
     *
     * @param course Course to add
     * @return true if added, false if already exists
     */
    public boolean addCourse(Course course) {
        if (course == null || courses.contains(course)) {
            return false;
        }
        courses.add(course);
        return true;
    }

    /**
     * Counts full-time and part-time students enrolled in a course.
     * 
     * @param courseId ID of the course
     * @return Array [fullTimeCount, partTimeCount]
     * @throws IllegalArgumentException if course doesn't exist
     */
    public int[] countStudentsInCourse(String courseId) {
        Course target = courses.stream()
            .filter(c -> c.getCourseId().equals(courseId))
            .findFirst()
            .orElse(null);
        
        if (target == null) {
            throw new IllegalArgumentException("Course does not exist: " + courseId);
        }

        int fullTime = 0, partTime = 0;
        for (Student s : target.getEnrolledStudents()) {
            if (s.getType() == StudentType.FULL_TIME) {
                fullTime++;
            } else if (s.getType() == StudentType.PART_TIME) {
                partTime++;
            }
        }
        return new int[]{fullTime, partTime};
    }

    /**
     * Counts research-based and project-based courses in the current semester.
     * 
     * @return Array [researchBasedCount, projectBasedCount]
     */
    public int[] countCoursesByType() {
        int research = 0, project = 0;
        for (Course c : courses) {
            if (c.getType() == CourseType.RESEARCH_BASED) {
                research++;
            } else if (c.getType() == CourseType.PROJECT_BASED) {
                project++;
            }
        }
        return new int[]{research, project};
    }
}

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
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public StudentType getType() {
        return type;
    }

    public void setType(StudentType type) {
        this.type = type;
    }

    public List<Course> getEnrolledCourses() {
        return enrolledCourses;
    }

    public void setEnrolledCourses(List<Course> enrolledCourses) {
        this.enrolledCourses = enrolledCourses;
    }

    // Equals & HashCode based on ID
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Student student = (Student) o;
        return Objects.equals(id, student.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}

class Course {
    private String courseId;
    private CourseType type;
    private List<Student> enrolledStudents;

public Course() {
        this.enrolledStudents = new ArrayList<>();
    }
    public Course(String courseId, CourseType type) {
        this.courseId = courseId;
        this.type = type;
        this.enrolledStudents = new ArrayList<>();
    }

    // Getters and Setters
    public String getCourseId() {
        return courseId;
    }

    public void setCourseId(String courseId) {
        this.courseId = courseId;
    }

    public CourseType getType() {
        return type;
    }

    public void setType(CourseType type) {
        this.type = type;
    }

    public List<Student> getEnrolledStudents() {
        return enrolledStudents;
    }

    public void setEnrolledStudents(List<Student> enrolledStudents) {
        this.enrolledStudents = enrolledStudents;
    }

    // Equals & HashCode based on ID
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Course course = (Course) o;
        return Objects.equals(courseId, course.courseId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(courseId);
    }
}

enum StudentType {
    FULL_TIME, PART_TIME
}

enum CourseType {
    RESEARCH_BASED, PROJECT_BASED
}
/*=== COMPILE LOG ===
2025-07-01 20:26:02
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
