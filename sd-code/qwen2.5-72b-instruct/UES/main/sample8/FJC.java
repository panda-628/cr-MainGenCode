import java.util.*;
import java.time.LocalDate;

/**
 * Represents a University that manages students and courses.
 */
 class University {
    private LocalDate semesterOpeningDate;
    private List<Student> students;
    private List<Course> courses;

    /**
     * Constructor to initialize the university with a semester opening date.
     * @param semesterOpeningDate The opening date of the semester.
     */
public University() {
        this.students = new ArrayList<>();
        this.courses = new ArrayList<>();
    }
    public University(LocalDate semesterOpeningDate) {
        this.semesterOpeningDate = semesterOpeningDate;
        this.students = new ArrayList<>();
        this.courses = new ArrayList<>();
    }

    /**
     * Enrolls a student in a course.
     * @param student The student to enroll.
     * @param course The course to enroll in.
     * @return True if enrollment is successful, false otherwise.
     */
    public boolean enrollStudentInCourse(Student student, Course course) {
        if (student.getEnrolledCourses().size() >= 5 || !courses.contains(course)) {
            return false;
        }
        student.addCourse(course);
        course.addStudent(student);
        return true;
    }

    /**
     * Drops a course by a student.
     * @param student The student dropping the course.
     * @param course The course to drop.
     * @param dropDate The date on which the course is dropped.
     * @return True if the drop is within the allowed period, false otherwise.
     */
    public boolean dropCourse(Student student, Course course, LocalDate dropDate) {
        if (dropDate.isAfter(semesterOpeningDate.plusDays(14))) {
            return false;
        }
        student.removeCourse(course);
        course.removeStudent(student);
        return true;
    }

    /**
     * Adds a new course to the current semester.
     * @param course The course to add.
     * @return True if the course is successfully added, false otherwise.
     */
    public boolean addCourse(Course course) {
        if (courses.contains(course)) {
            return false;
        }
        courses.add(course);
        return true;
    }

    /**
     * Counts full-time and part-time students in a course.
     * @param course The course to check.
     * @return An array where the first element is the count of full-time students and the second is part-time students.
     */
    public int[] countStudentsByTypeInCourse(Course course) {
        if (!courses.contains(course)) {
            return new int[]{0, 0};
        }
        int fullTimeCount = 0, partTimeCount = 0;
        for (Student student : course.getEnrolledStudents()) {
            if (student.getType().equals("full-time")) {
                fullTimeCount++;
            } else {
                partTimeCount++;
            }
        }
        return new int[]{fullTimeCount, partTimeCount};
    }

    /**
     * Counts the number of research-based and project-based courses in the current semester.
     * @return An array where the first element is the count of research-based courses and the second is project-based courses.
     */
    public int[] countCoursesByType() {
        int researchBasedCount = 0, projectBasedCount = 0;
        for (Course course : courses) {
            if (course.getType().equals("research-based")) {
                researchBasedCount++;
            } else {
                projectBasedCount++;
            }
        }
        return new int[]{researchBasedCount, projectBasedCount};
    }

    // Getters and Setters
    public LocalDate getSemesterOpeningDate() {
        return semesterOpeningDate;
    }

    public void setSemesterOpeningDate(LocalDate semesterOpeningDate) {
        this.semesterOpeningDate = semesterOpeningDate;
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
}

/**
 * Represents a Student in the university.
 */
class Student {
    private String name;
    private String id;
    private String type; // "full-time" or "part-time"
    private List<Course> enrolledCourses;

public Student() {
        this.enrolledCourses = new ArrayList<>();
    }
    public Student(String name, String id, String type) {
        this.name = name;
        this.id = id;
        this.type = type;
        this.enrolledCourses = new ArrayList<>();
    }

    public void addCourse(Course course) {
        enrolledCourses.add(course);
    }

    public void removeCourse(Course course) {
        enrolledCourses.remove(course);
    }

    public List<Course> getEnrolledCourses() {
        return enrolledCourses;
    }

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
}

/**
 * Represents a Course in the university.
 */
class Course {
    private String courseId;
    private String name;
    private String type; // "research-based" or "project-based"
    private List<Student> enrolledStudents;

public Course() {
        this.enrolledStudents = new ArrayList<>();
    }
    public Course(String courseId, String name, String type) {
        this.courseId = courseId;
        this.name = name;
        this.type = type;
        this.enrolledStudents = new ArrayList<>();
    }

    public void addStudent(Student student) {
        enrolledStudents.add(student);
    }

    public void removeStudent(Student student) {
        enrolledStudents.remove(student);
    }

    public List<Student> getEnrolledStudents() {
        return enrolledStudents;
    }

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

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Course course = (Course) obj;
        return Objects.equals(courseId, course.courseId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(courseId);
    }
}
/*=== COMPILE LOG ===
2025-06-29 12:45:53
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
