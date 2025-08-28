import java.time.LocalDate;
import java.util.*;

/**
 * Represents a university that manages students, courses, and semesters.
 */
 class University {
    private List<Student> students = new ArrayList<>();
    private List<Course> courses = new ArrayList<>();
    private Semester currentSemester;

    /**
     * Enroll a student in a course.
     * @param student The student to enroll.
     * @param course The course to enroll in.
     * @return True if the enrollment is successful, false otherwise.
     * @throws IllegalArgumentException if the student or course is null.
     */
public University() {
    }
    public boolean enrollStudentInCourse(Student student, Course course) {
        if (student == null || course == null) {
            throw new IllegalArgumentException("Student and course must not be null.");
        }
        if (!courses.contains(course)) {
            return false; // Invalid course
        }
        if (student.getEnrolledCourses().size() >= 5) {
            return false; // Already enrolled in 5 courses
        }
        if (student.getEnrolledCourses().contains(course)) {
            return false; // Already enrolled in this course
        }
        student.addCourse(course);
        course.addStudent(student);
        return true;
    }

    /**
     * Drop a course by a student within the first two weeks of the semester.
     * @param student The student dropping the course.
     * @param course The course to drop.
     * @param dropDate The date on which the course is dropped.
     * @return True if the drop is successful, false otherwise.
     * @throws IllegalArgumentException if the student, course, or dropDate is null.
     */
    public boolean dropCourse(Student student, Course course, LocalDate dropDate) {
        if (student == null || course == null || dropDate == null) {
            throw new IllegalArgumentException("Student, course, and dropDate must not be null.");
        }
        if (!student.getEnrolledCourses().contains(course)) {
            return false; // Not enrolled in the course
        }
        if (dropDate.isAfter(currentSemester.getOpeningDate().plusDays(14))) {
            return false; // Outside the allowed drop period
        }
        student.removeCourse(course);
        course.removeStudent(student);
        return true;
    }

    /**
     * Add a new course to the current semester if it does not already exist.
     * @param course The course to add.
     * @return True if the course is added successfully, false otherwise.
     * @throws IllegalArgumentException if the course is null.
     */
    public boolean addCourse(Course course) {
        if (course == null) {
            throw new IllegalArgumentException("Course must not be null.");
        }
        if (courses.contains(course)) {
            return false; // Course already exists
        }
        courses.add(course);
        return true;
    }

    /**
     * Count full-time and part-time students in a course.
     * @param course The course to check.
     * @return An array where the first element is the count of full-time students
     *         and the second element is the count of part-time students.
     * @throws IllegalArgumentException if the course is null.
     */
    public int[] countStudentsByType(Course course) {
        if (course == null) {
            throw new IllegalArgumentException("Course must not be null.");
        }
        int fullTimeCount = 0, partTimeCount = 0;
        for (Student student : course.getEnrolledStudents()) {
            if (student.getType().equals("full-time")) {
                fullTimeCount++;
            } else if (student.getType().equals("part-time")) {
                partTimeCount++;
            }
        }
        return new int[]{fullTimeCount, partTimeCount};
    }

    /**
     * Count current-semester courses by type.
     * @return An array where the first element is the count of research-based courses
     *         and the second element is the count of project-based courses.
     */
    public int[] countCoursesByType() {
        int researchBasedCount = 0, projectBasedCount = 0;
        for (Course course : courses) {
            if (course.getType().equals("research-based")) {
                researchBasedCount++;
            } else if (course.getType().equals("project-based")) {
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

    public Semester getCurrentSemester() {
        return currentSemester;
    }

    public void setCurrentSemester(Semester currentSemester) {
        this.currentSemester = currentSemester;
    }
}

/**
 * Represents a student in the university.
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
 * Represents a course in the university.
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
}

/**
 * Represents a semester in the university.
 */
class Semester {
    private LocalDate openingDate;

public Semester() {
    }
    public Semester(LocalDate openingDate) {
        this.openingDate = openingDate;
    }

    // Getters and Setters
    public LocalDate getOpeningDate() {
        return openingDate;
    }

    public void setOpeningDate(LocalDate openingDate) {
        this.openingDate = openingDate;
    }
}
/*=== COMPILE LOG ===
2025-06-29 12:50:08
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
