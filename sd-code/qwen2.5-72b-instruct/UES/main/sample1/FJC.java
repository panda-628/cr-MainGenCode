import java.time.LocalDate;
import java.util.*;

/**
 * Represents a university that manages students and courses.
 */
 class University {
    private List<Student> students;
    private List<Course> courses;
    private LocalDate semesterOpeningDate;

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
     * @param course The course to enroll in.
     * @return True if enrollment is successful; false otherwise.
     */
    public boolean enrollStudentInCourse(Student student, Course course) {
        if (!courses.contains(course)) {
            return false; // Course does not exist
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
     * Drops a course for a student if within the allowed period.
     * @param student The student dropping the course.
     * @param course The course to drop.
     * @param dropDate The date of dropping the course.
     * @return True if the drop is successful; false otherwise.
     */
    public boolean dropCourse(Student student, Course course, LocalDate dropDate) {
        if (!courses.contains(course)) {
            return false; // Course does not exist
        }
        if (!student.getEnrolledCourses().contains(course)) {
            return false; // Student is not enrolled in this course
        }
        if (dropDate.isAfter(semesterOpeningDate.plusDays(14))) {
            return false; // Drop date exceeds the allowed period
        }
        student.removeCourse(course);
        course.removeStudent(student);
        return true;
    }

    /**
     * Adds a new course to the current semester.
     * @param course The course to add.
     * @return True if the course is added successfully; false if it already exists.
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
     * @return An array where the first element is the count of full-time students and the second is part-time students.
     */
    public int[] countStudentsByType(Course course) {
        if (!courses.contains(course)) {
            return new int[]{0, 0}; // Course does not exist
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
     * Counts the number of research-based and project-based courses.
     * @return An array where the first element is the count of research-based courses and the second is project-based courses.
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
        if (!enrolledCourses.contains(course)) {
            enrolledCourses.add(course);
        }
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
 * Represents a course offered by the university.
 */
class Course {
    private String name;
    private String type; // "research-based" or "project-based"
    private List<Student> enrolledStudents;

public Course() {
        this.enrolledStudents = new ArrayList<>();
    }
    public Course(String name, String type) {
        this.name = name;
        this.type = type;
        this.enrolledStudents = new ArrayList<>();
    }

    public void addStudent(Student student) {
        if (!enrolledStudents.contains(student)) {
            enrolledStudents.add(student);
        }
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
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Course course = (Course) o;
        return Objects.equals(name, course.name) && Objects.equals(type, course.type);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, type);
    }
}
/*=== COMPILE LOG ===
2025-06-29 12:43:00
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
