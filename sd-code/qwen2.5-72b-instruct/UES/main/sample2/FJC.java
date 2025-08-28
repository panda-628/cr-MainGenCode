import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * Represents a student in the university.
 */
class Student {
    private String name;
    private String id;
    private String type; // "part-time" or "full-time"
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

    /**
     * Adds a course to the student's enrolled courses.
     * @param course The course to add.
     */
    public void addCourse(Course course) {
        if (!enrolledCourses.contains(course)) {
            enrolledCourses.add(course);
        }
    }

    /**
     * Removes a course from the student's enrolled courses.
     * @param course The course to remove.
     */
    public void removeCourse(Course course) {
        enrolledCourses.remove(course);
    }

    /**
     * Checks if the student is already enrolled in 5 courses.
     * @return True if the student is enrolled in 5 courses, false otherwise.
     */
    public boolean isMaxCoursesEnrolled() {
        return enrolledCourses.size() >= 5;
    }
}

/**
 * Represents a course in the university.
 */
class Course {
    private String courseId;
    private String type; // "research-based" or "project-based"
    private List<Student> enrolledStudents;

public Course() {
        this.enrolledStudents = new ArrayList<>();
    }
    public Course(String courseId, String type) {
        this.courseId = courseId;
        this.type = type;
        this.enrolledStudents = new ArrayList<>();
    }

    public String getCourseId() {
        return courseId;
    }

    public void setCourseId(String courseId) {
        this.courseId = courseId;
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

    /**
     * Adds a student to the course's enrolled students.
     * @param student The student to add.
     */
    public void addStudent(Student student) {
        if (!enrolledStudents.contains(student)) {
            enrolledStudents.add(student);
        }
    }

    /**
     * Removes a student from the course's enrolled students.
     * @param student The student to remove.
     */
    public void removeStudent(Student student) {
        enrolledStudents.remove(student);
    }
}

/**
 * Represents the university managing students and courses.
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

    /**
     * Enrolls a student in a course.
     * @param student The student to enroll.
     * @param course The course to enroll in.
     * @return True if enrollment is successful, false otherwise.
     */
    public boolean enrollStudentInCourse(Student student, Course course) {
        if (student.isMaxCoursesEnrolled() || !courses.contains(course)) {
            return false;
        }
        student.addCourse(course);
        course.addStudent(student);
        return true;
    }

    /**
     * Drops a course for a student within the allowed period.
     * @param student The student dropping the course.
     * @param course The course to drop.
     * @param dropDate The date of dropping the course.
     * @return True if the drop is successful, false otherwise.
     */
    public boolean dropCourse(Student student, Course course, LocalDate dropDate) {
        long daysDifference = dropDate.toEpochDay() - semesterOpeningDate.toEpochDay();
        if (daysDifference < 0 || daysDifference > 14 || !student.getEnrolledCourses().contains(course)) {
            return false;
        }
        student.removeCourse(course);
        course.removeStudent(student);
        return true;
    }

    /**
     * Adds a new course to the university if it does not already exist.
     * @param course The course to add.
     * @return True if the course is added successfully, false otherwise.
     */
    public boolean addCourse(Course course) {
        if (courses.contains(course)) {
            return false;
        }
        courses.add(course);
        return true;
    }

    /**
     * Counts the number of full-time and part-time students in a course.
     * @param course The course to check.
     * @return An array where the first element is the count of full-time students and the second is part-time students.
     */
    public int[] countStudentsByType(Course course) {
        if (!courses.contains(course)) {
            return new int[]{0, 0};
        }
        int fullTimeCount = 0, partTimeCount = 0;
        for (Student student : course.getEnrolledStudents()) {
            if ("full-time".equals(student.getType())) {
                fullTimeCount++;
            } else if ("part-time".equals(student.getType())) {
                partTimeCount++;
            }
        }
        return new int[]{fullTimeCount, partTimeCount};
    }

    /**
     * Counts the total number of research-based and project-based courses.
     * @return An array where the first element is the count of research-based courses and the second is project-based courses.
     */
    public int[] countCoursesByType() {
        int researchBasedCount = 0, projectBasedCount = 0;
        for (Course course : courses) {
            if ("research-based".equals(course.getType())) {
                researchBasedCount++;
            } else if ("project-based".equals(course.getType())) {
                projectBasedCount++;
            }
        }
        return new int[]{researchBasedCount, projectBasedCount};
    }
}
/*=== COMPILE LOG ===
2025-06-29 12:45:08
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
