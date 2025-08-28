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
    public University(LocalDate openingDate) {
        this.openingDate = openingDate;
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
     * Enrolls a student in a course.
     * The enrollment succeeds if the student has fewer than 5 enrolled courses,
     * the course exists in the university, and the student isn't already enrolled.
     *
     * @param student Student to enroll
     * @param course Course to enroll in
     * @return true if enrollment succeeds; false otherwise
     */
    public boolean enrollStudent(Student student, Course course) {
        if (student.getEnrolledCourses().size() >= 5) {
            return false;
        }
        if (!courses.contains(course)) {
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
     * Drops a course for a student within the first 14 days after the semester starts.
     * 
     * @param student Student dropping the course
     * @param course Course to drop
     * @param dropDate Date of drop request
     * @return true if drop is within the allowed period and student is enrolled; false otherwise
     */
    public boolean dropCourse(Student student, Course course, LocalDate dropDate) {
        long daysBetween = ChronoUnit.DAYS.between(openingDate, dropDate);
        if (daysBetween < 0 || daysBetween >= 14) {
            return false;
        }
        if (!student.getEnrolledCourses().contains(course)) {
            return false;
        }
        
        student.getEnrolledCourses().remove(course);
        course.getEnrolledStudents().remove(student);
        return true;
    }

    /**
     * Adds a new course to the current semester if it doesn't exist.
     * 
     * @param course Course to add
     * @return true if added successfully; false if course already exists
     */
    public boolean addCourse(Course course) {
        if (courses.contains(course)) {
            return false;
        }
        courses.add(course);
        return true;
    }

    /**
     * Counts full-time and part-time students enrolled in a course.
     * If the course doesn't exist, returns [0, 0].
     * 
     * @param courseId ID of the course
     * @return Array with full-time count at index 0, part-time count at index 1
     */
    public int[] countStudentsInCourse(String courseId) {
        Course targetCourse = null;
        for (Course course : courses) {
            if (course.getCourseId().equals(courseId)) {
                targetCourse = course;
                break;
            }
        }
        
        if (targetCourse == null) {
            return new int[]{0, 0};
        }
        
        int fullTimeCount = 0;
        int partTimeCount = 0;
        for (Student student : targetCourse.getEnrolledStudents()) {
            if (student.getType() == StudentType.FULL_TIME) {
                fullTimeCount++;
            } else if (student.getType() == StudentType.PART_TIME) {
                partTimeCount++;
            }
        }
        return new int[]{fullTimeCount, partTimeCount};
    }

    /**
     * Counts courses by type in the current semester.
     * 
     * @return Array with research-based count at index 0, project-based count at index 1
     */
    public int[] countCoursesByType() {
        int researchCount = 0;
        int projectCount = 0;
        for (Course course : courses) {
            if (course.getType() == CourseType.RESEARCH_BASED) {
                researchCount++;
            } else if (course.getType() == CourseType.PROJECT_BASED) {
                projectCount++;
            }
        }
        return new int[]{researchCount, projectCount};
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
    private String name;
    private CourseType type;
    private List<Student> enrolledStudents;

public Course() {
        this.enrolledStudents = new ArrayList<>();
    }
    public Course(String courseId, String name, CourseType type) {
        this.courseId = courseId;
        this.name = name;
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

    public List<Student> getEnrolledStudents() {
        return enrolledStudents;
    }

    public void setEnrolledStudents(List<Student> enrolledStudents) {
        this.enrolledStudents = enrolledStudents;
    }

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
2025-07-01 20:18:01
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
