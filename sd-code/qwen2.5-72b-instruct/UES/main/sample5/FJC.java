import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * Represents a University that manages students and courses.
 */
 class University {
    private String name;
    private LocalDate semesterOpeningDate;
    private List<Student> students;
    private List<Course> courses;

public University() {
        this.students = new ArrayList<>();
        this.courses = new ArrayList<>();
    }
    public University(String name, LocalDate semesterOpeningDate) {
        this.name = name;
        this.semesterOpeningDate = semesterOpeningDate;
        this.students = new ArrayList<>();
        this.courses = new ArrayList<>();
    }

    /**
     * Enroll a student in a course.
     * @param student The student to enroll.
     * @param course The course to enroll the student in.
     * @return true if enrollment is successful, false otherwise.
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
     * Drop a course by a student.
     * @param student The student dropping the course.
     * @param course The course to be dropped.
     * @param dropDate The date on which the course is being dropped.
     * @return true if the course is dropped successfully, false otherwise.
     */
    public boolean dropCourse(Student student, Course course, LocalDate dropDate) {
        if (dropDate.isAfter(semesterOpeningDate.plusDays(14)) || !student.getEnrolledCourses().contains(course)) {
            return false;
        }
        student.removeCourse(course);
        course.removeStudent(student);
        return true;
    }

    /**
     * Add a new course to the current semester.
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
     * Count full-time and part-time students in a course.
     * @param course The course to check.
     * @return An array where the first element is the count of full-time students
     *         and the second element is the count of part-time students.
     */
    public int[] countStudentsByTypeInCourse(Course course) {
        if (!courses.contains(course)) {
            return new int[]{0, 0};
        }
        int fullTimeCount = 0, partTimeCount = 0;
        for (Student student : course.getEnrolledStudents()) {
            if (student.getType().equalsIgnoreCase("full-time")) {
                fullTimeCount++;
            } else if (student.getType().equalsIgnoreCase("part-time")) {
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
            if (course.getType().equalsIgnoreCase("research-based")) {
                researchBasedCount++;
            } else if (course.getType().equalsIgnoreCase("project-based")) {
                projectBasedCount++;
            }
        }
        return new int[]{researchBasedCount, projectBasedCount};
    }

    // Getters and Setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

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
 * Represents a Student in the University.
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
 * Represents a Course in the University.
 */
class Course {
    private String courseId;
    private String courseName;
    private String type; // "research-based" or "project-based"
    private List<Student> enrolledStudents;

public Course() {
        this.enrolledStudents = new ArrayList<>();
    }
    public Course(String courseId, String courseName, String type) {
        this.courseId = courseId;
        this.courseName = courseName;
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
    public String getCourseId() {
        return courseId;
    }

    public void setCourseId(String courseId) {
        this.courseId = courseId;
    }

    public String getCourseName() {
        return courseName;
    }

    public void setCourseName(String courseName) {
        this.courseName = courseName;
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
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Course course = (Course) obj;
        return courseId.equals(course.courseId);
    }

    @Override
    public int hashCode() {
        return courseId.hashCode();
    }
}
/*=== COMPILE LOG ===
2025-06-29 12:40:42
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
