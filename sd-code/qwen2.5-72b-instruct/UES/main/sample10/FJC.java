import java.time.LocalDate;
import java.util.*;

/**
 * Represents a University that manages students, courses, and admissions.
 */
 class University {
    private LocalDate semesterOpeningDate;
    private List<Student> students;
    private List<Course> courses;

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
        if (!courses.contains(course)) {
            return false; // Course is invalid
        }
        if (student.getEnrolledCourses().size() >= 5) {
            return false; // Student already enrolled in 5 courses
        }
        if (student.getEnrolledCourses().contains(course)) {
            return false; // Student already enrolled in this course
        }
        student.addCourse(course);
        course.addStudent(student);
        return true;
    }

    /**
     * Drops a course for a student within the allowed period.
     * @param student The student dropping the course.
     * @param course The course to drop.
     * @param dropDate The date of the drop request.
     * @return True if the drop is successful, false otherwise.
     */
    public boolean dropCourse(Student student, Course course, LocalDate dropDate) {
        if (!courses.contains(course)) {
            return false; // Course is invalid
        }
        if (!student.getEnrolledCourses().contains(course)) {
            return false; // Student is not enrolled in this course
        }
        long daysSinceOpening = dropDate.toEpochDay() - semesterOpeningDate.toEpochDay();
        if (daysSinceOpening < 0 || daysSinceOpening >= 14) {
            return false; // Drop request is outside the allowed period
        }
        student.removeCourse(course);
        course.removeStudent(student);
        return true;
    }

    /**
     * Adds a new course to the current semester.
     * @param course The course to add.
     * @return True if the course is added successfully, false otherwise.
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
     * @param course The course to check.
     * @return An array where the first element is the count of full-time students
     *         and the second element is the count of part-time students.
     */
    public int[] countStudentsByTypeInCourse(Course course) {
        if (!courses.contains(course)) {
            return new int[]{0, 0}; // Course does not exist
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
     * Counts the number of research-based and project-based courses.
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
 * Represents a Student in the university.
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

    public void addCourse(Course course) {
        enrolledCourses.add(course);
    }

    public void removeCourse(Course course) {
        enrolledCourses.remove(course);
    }

    public List<Course> getEnrolledCourses() {
        return enrolledCourses;
    }

    public boolean isFullTime() {
        return isFullTime;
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

    public void setFullTime(boolean fullTime) {
        isFullTime = fullTime;
    }
}

/**
 * Represents a Course offered in the university.
 */
class Course {
    private String name;
    private boolean isResearchBased;
    private List<Student> enrolledStudents;

public Course() {
        this.enrolledStudents = new ArrayList<>();
    }
    public Course(String name, boolean isResearchBased) {
        this.name = name;
        this.isResearchBased = isResearchBased;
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

    public boolean isResearchBased() {
        return isResearchBased;
    }

    // Getters and Setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setResearchBased(boolean researchBased) {
        isResearchBased = researchBased;
    }
}
/*=== COMPILE LOG ===
2025-06-29 12:41:21
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
