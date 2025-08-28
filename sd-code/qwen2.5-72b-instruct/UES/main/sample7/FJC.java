import java.time.LocalDate;
import java.util.*;

/**
 * Represents a university that manages students and courses.
 */
 class University {
    private List<Student> students;
    private List<Course> courses;
    private LocalDate semesterOpeningDate;

    /**
     * Constructs a University object with a specified opening date.
     * @param semesterOpeningDate The opening date of the semester.
     */
public University() {
        this.students = new ArrayList<>();
        this.courses = new ArrayList<>();
    }
    public University(LocalDate semesterOpeningDate) {
        this.students = new ArrayList<>();
        this.courses = new ArrayList<>();
        this.semesterOpeningDate = semesterOpeningDate;
    }

    /**
     * Enrolls a student in a course.
     * @param student The student to enroll.
     * @param course  The course to enroll in.
     * @return true if the enrollment is successful, false otherwise.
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
     * Drops a course for a student if within the allowed period.
     * @param student  The student dropping the course.
     * @param course   The course to drop.
     * @param dropDate The date on which the course is dropped.
     * @return true if the drop is successful, false otherwise.
     */
    public boolean dropCourse(Student student, Course course, LocalDate dropDate) {
        long daysDifference = dropDate.toEpochDay() - semesterOpeningDate.toEpochDay();
        if (daysDifference < 0 || daysDifference >= 14 || !student.getEnrolledCourses().contains(course)) {
            return false;
        }
        student.removeCourse(course);
        course.removeStudent(student);
        return true;
    }

    /**
     * Adds a new course to the current semester.
     * @param course The course to add.
     * @return true if the course is added successfully, false otherwise.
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
     * @param course The course to count students for.
     * @return An array where the first element is the count of full-time students
     *         and the second element is the count of part-time students.
     */
    public int[] countStudentsByType(Course course) {
        if (!courses.contains(course)) {
            return new int[]{0, 0};
        }
        int fullTimeCount = 0, partTimeCount = 0;
        for (Student student : course.getEnrolledStudents()) {
            if (student.isFullTime()) {
                fullTimeCount++;
            } else {
                partTimeCount++;
            }
        }
        return new int[]{fullTimeCount, partTimeCount};
    }

    /**
     * Counts research-based and project-based courses in the current semester.
     * @return An array where the first element is the count of research-based courses
     *         and the second element is the count of project-based courses.
     */
    public int[] countCoursesByType() {
        int researchBasedCount = 0, projectBasedCount = 0;
        for (Course course : courses) {
            if (course.isResearchBased()) {
                researchBasedCount++;
            } else {
                projectBasedCount++;
            }
        }
        return new int[]{researchBasedCount, projectBasedCount};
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
 * Represents a student in the university.
 */
class Student {
    private String name;
    private String id;
    private boolean isFullTime;
    private List<Course> enrolledCourses;

public Student() {
        this.enrolledCourses = new ArrayList<>();
    }
    public Student(String name, String id, boolean isFullTime) {
        this.name = name;
        this.id = id;
        this.isFullTime = isFullTime;
        this.enrolledCourses = new ArrayList<>();
    }

    public boolean addCourse(Course course) {
        if (enrolledCourses.size() < 5 && !enrolledCourses.contains(course)) {
            enrolledCourses.add(course);
            return true;
        }
        return false;
    }

    public boolean removeCourse(Course course) {
        return enrolledCourses.remove(course);
    }

    public boolean isFullTime() {
        return isFullTime;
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

    public void setFullTime(boolean fullTime) {
        isFullTime = fullTime;
    }
}

/**
 * Represents a course offered by the university.
 */
class Course {
    private String courseId;
    private boolean isResearchBased;
    private List<Student> enrolledStudents;

public Course() {
        this.enrolledStudents = new ArrayList<>();
    }
    public Course(String courseId, boolean isResearchBased) {
        this.courseId = courseId;
        this.isResearchBased = isResearchBased;
        this.enrolledStudents = new ArrayList<>();
    }

    public boolean addStudent(Student student) {
        if (!enrolledStudents.contains(student)) {
            enrolledStudents.add(student);
            return true;
        }
        return false;
    }

    public boolean removeStudent(Student student) {
        return enrolledStudents.remove(student);
    }

    public boolean isResearchBased() {
        return isResearchBased;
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

    public void setResearchBased(boolean researchBased) {
        isResearchBased = researchBased;
    }
}
/*=== COMPILE LOG ===
2025-06-29 12:47:05
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
