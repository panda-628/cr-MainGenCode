import java.time.LocalDate;
import java.util.*;

/**
 * Represents a university that manages students, courses, and semester
 * operations.
 */
class University {
    private List<Student> students = new ArrayList<>();
    private List<Course> courses = new ArrayList<>();
    private LocalDate semesterOpeningDate;

    /**
     * Constructs a University instance with a specified semester opening date.
     * 
     * @param semesterOpeningDate The opening date of the semester (format
     *                            yyyy-MM-dd).
     */
public University() {
    }
    public University(LocalDate semesterOpeningDate) {
        this.semesterOpeningDate = semesterOpeningDate;
    }

    /**
     * Enrolls a student in a course.
     * 
     * @param student The student to enroll.
     * @param course  The course to enroll in.
     * @return True if enrollment is successful; false otherwise.
     */
    public boolean enrollStudentInCourse(Student student, Course course) {
        if (!students.contains(student) || !courses.contains(course)) {
            return false; // Student or course not registered in the university
        }
        if (student.getEnrolledCourses().size() >= 5) {
            return false; // Student already enrolled in maximum courses
        }
        if (student.getEnrolledCourses().contains(course)) {
            return false; // Student already enrolled in this course
        }

        student.addCourse(course);
        course.addStudent(student);
        return true;
    }

    /**
     * Drops a course for a student if within the allowed period.
     * 
     * @param student  The student dropping the course.
     * @param course   The course to drop.
     * @param dropDate The date on which the course is dropped.
     * @return True if the course is dropped successfully; false otherwise.
     */
    public boolean dropCourse(Student student, Course course, LocalDate dropDate) {
        if (!students.contains(student) || !courses.contains(course)) {
            return false; // Student or course not registered in the university
        }
        if (!student.getEnrolledCourses().contains(course)) {
            return false; // Student not enrolled in this course
        }

        long daysSinceOpening = dropDate.toEpochDay() - semesterOpeningDate.toEpochDay();
        if (daysSinceOpening > 14 || daysSinceOpening < 0) {
            return false; // Drop date outside the allowed period
        }

        student.removeCourse(course);
        course.removeStudent(student);
        return true;
    }

    /**
     * Adds a new course to the current semester.
     * 
     * @param course The course to add.
     * @return True if the course is added successfully; false otherwise.
     */
    public boolean addCourse(Course course) {
        if (courses.contains(course)) {
            return false; // Course already exists
        }
        courses.add(course);
        return true;
    }

    /**
     * Counts full-time and part-time students in a course.
     * 
     * @param course The course to count students in.
     * @return An array where the first element is the count of full-time students,
     *         and the second element is the count of part-time students.
     */
    public int[] countStudentsByType(Course course) {
        if (!courses.contains(course)) {
            return new int[] { 0, 0 }; // Course does not exist
        }

        int fullTimeCount = 0, partTimeCount = 0;
        for (Student student : course.getEnrolledStudents()) {
            if (student.getType().equals("full-time")) {
                fullTimeCount++;
            } else if (student.getType().equals("part-time")) {
                partTimeCount++;
            }
        }
        return new int[] { fullTimeCount, partTimeCount };
    }

    /**
     * Counts research-based and project-based courses in the current semester.
     * 
     * @return An array where the first element is the count of research-based
     *         courses,
     *         and the second element is the count of project-based courses.
     */
    public int[] countCoursesByType() {
        int researchCount = 0, projectCount = 0;
        for (Course course : courses) {
            if (course.getType().equals("research-based")) {
                researchCount++;
            } else if (course.getType().equals("project-based")) {
                projectCount++;
            }
        }
        return new int[] { researchCount, projectCount };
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

    public LocalDate getSemesterOpeningDate() {
        return semesterOpeningDate;
    }

    public void setSemesterOpeningDate(LocalDate semesterOpeningDate) {
        this.semesterOpeningDate = semesterOpeningDate;
    }
}

/**
 * Represents a student with a name, ID, type, and enrolled courses.
 */
class Student {
    private String name;
    private String id;
    private String type; // "full-time" or "part-time"
    private List<Course> enrolledCourses = new ArrayList<>();

public Student() {
    }
    public Student(String name, String id, String type) {
        this.name = name;
        this.id = id;
        this.type = type;
    }

    public void addCourse(Course course) {
        enrolledCourses.add(course);
    }

    public void removeCourse(Course course) {
        enrolledCourses.remove(course);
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

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public List<Course> getEnrolledCourses() {
        return enrolledCourses;
    }

    public void setEnrolledCourses(List<Course> enrolledCourses) {
        this.enrolledCourses = enrolledCourses;
    }
}

/**
 * Represents a course with a name, type, and enrolled students.
 */
class Course {
    private String name;
    private String type; // "research-based" or "project-based"
    private List<Student> enrolledStudents = new ArrayList<>();

public Course() {
    }
    public Course(String name, String type) {
        this.name = name;
        this.type = type;
    }

    public void addStudent(Student student) {
        enrolledStudents.add(student);
    }

    public void removeStudent(Student student) {
        enrolledStudents.remove(student);
    }

    // Getters and Setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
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
        if (this == o)
            return true;
        if (o == null || getClass() != o.getClass())
            return false;
        Course course = (Course) o;
        return Objects.equals(name, course.name) && Objects.equals(type, course.type);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, type);
    }
}
/*
 * === COMPILE LOG ===
 * 2025-06-29 12:46:12
 * Compilation SUCCEEDED
 * === END COMPILE LOG ===
 */
