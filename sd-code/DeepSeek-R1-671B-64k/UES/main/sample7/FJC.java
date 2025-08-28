import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;

/**
 * Represents a student in the university system.
 */
class Student {
    private String name;
    private String id;
    private StudentType type;
    private List<Course> courses = new ArrayList<>();

public Student() {
    }
    public Student(String name, String id, StudentType type) {
        this.name = name;
        this.id = id;
        this.type = type;
    }

    // Getters and Setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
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
 * Represents a course in the university system.
 */
class Course {
    private String courseId;
    private CourseType type;
    private List<Student> students = new ArrayList<>();

public Course() {
    }
    public Course(String courseId, CourseType type) {
        this.courseId = courseId;
        this.type = type;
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

    public List<Student> getStudents() {
        return students;
    }

    public void setStudents(List<Student> students) {
        this.students = students;
    }
}

/**
 * Manages university operations including student enrollment and course
 * management.
 */
class University {
    private String currentSemesterOpeningDate;
    private List<Student> students = new ArrayList<>();
    private List<Course> currentSemesterCourses = new ArrayList<>();

public University() {
    }
    public University(String currentSemesterOpeningDate) {
        this.currentSemesterOpeningDate = currentSemesterOpeningDate;
    }

    // Getters and Setters
    public String getCurrentSemesterOpeningDate() {
        return currentSemesterOpeningDate;
    }

    public void setCurrentSemesterOpeningDate(String currentSemesterOpeningDate) {
        this.currentSemesterOpeningDate = currentSemesterOpeningDate;
    }

    public List<Student> getStudents() {
        return students;
    }

    public void setStudents(List<Student> students) {
        this.students = students;
    }

    public List<Course> getCurrentSemesterCourses() {
        return currentSemesterCourses;
    }

    public void setCurrentSemesterCourses(List<Course> currentSemesterCourses) {
        this.currentSemesterCourses = currentSemesterCourses;
    }

    /**
     * Enrolls a student in a course if the student has less than 5 courses and the
     * course is valid.
     *
     * @param student The student to enroll
     * @param course  The course to enroll in
     * @return true if enrollment is successful, false otherwise
     */
    public boolean enrollStudent(Student student, Course course) {
        if (!currentSemesterCourses.contains(course) || student.getCourses().size() >= 5) {
            return false;
        }
        if (!student.getCourses().contains(course)) {
            student.getCourses().add(course);
            course.getStudents().add(student);
            return true;
        }
        return false;
    }

    /**
     * Drops a course for a student within the first two weeks after the semester
     * opening date.
     *
     * @param student  The student dropping the course
     * @param course   The course to be dropped
     * @param dropDate The date when the drop is requested (format yyyy-MM-dd)
     * @return true if drop is successful, false otherwise
     */
    public boolean dropCourse(Student student, Course course, String dropDate) {
        if (!isWithinTwoWeeks(dropDate) ||
                !student.getCourses().contains(course) ||
                !currentSemesterCourses.contains(course)) {
            return false;
        }
        student.getCourses().remove(course);
        course.getStudents().remove(student);
        return true;
    }

    /**
     * Adds a new course to the current semester if it doesn't already exist.
     *
     * @param course The course to add
     * @return true if addition is successful, false otherwise
     */
    public boolean addCourse(Course course) {
        for (Course c : currentSemesterCourses) {
            if (c.getCourseId().equals(course.getCourseId())) {
                return false;
            }
        }
        currentSemesterCourses.add(course);
        return true;
    }

    /**
     * Counts full-time and part-time students enrolled in a specific course.
     *
     * @param course The course to count students in
     * @return An array where [0] = full-time count, [1] = part-time count
     */
    public int[] countStudentsInCourse(Course course) {
        int fullTime = 0;
        int partTime = 0;
        if (currentSemesterCourses.contains(course)) {
            for (Student s : course.getStudents()) {
                if (s.getType() == StudentType.FULL_TIME) {
                    fullTime++;
                } else {
                    partTime++;
                }
            }
        }
        return new int[] { fullTime, partTime };
    }

    /**
     * Counts current semester courses by type.
     *
     * @return An array where [0] = research-based count, [1] = project-based count
     */
    public int[] countCoursesByType() {
        int research = 0;
        int project = 0;
        for (Course c : currentSemesterCourses) {
            if (c.getType() == CourseType.RESEARCH_BASED) {
                research++;
            } else {
                project++;
            }
        }
        return new int[] { research, project };
    }

    // Helper method to check if a date is within first two weeks
    private boolean isWithinTwoWeeks(String dropDate) {
        LocalDate opening = LocalDate.parse(currentSemesterOpeningDate);
        LocalDate drop = LocalDate.parse(dropDate);
        long daysBetween = ChronoUnit.DAYS.between(opening, drop);
        return daysBetween >= 0 && daysBetween <= 14;
    }
}

/**
 * Represents student type (full-time or part-time).
 */
enum StudentType {
    FULL_TIME, PART_TIME
}

/**
 * Represents course type (research-based or project-based).
 */
enum CourseType {
    RESEARCH_BASED, PROJECT_BASED
}
/*
 * === COMPILE LOG ===
 * 2025-07-01 20:13:38
 * Compilation SUCCEEDED
 * === END COMPILE LOG ===
 */
