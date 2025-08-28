import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * Represents a student in the university.
 */
 class Student {
    private String name;
    private String id;
    private boolean isFullTime;
    private List<Course> courses;

public Student() {
        this.courses = new ArrayList<>();
    }
    public Student(String name, String id, boolean isFullTime) {
        this.name = name;
        this.id = id;
        this.isFullTime = isFullTime;
        this.courses = new ArrayList<>();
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

    public boolean isFullTime() {
        return isFullTime;
    }

    public void setFullTime(boolean fullTime) {
        isFullTime = fullTime;
    }

    public List<Course> getCourses() {
        return courses;
    }

    /**
     * Enrolls the student in a course.
     * @param course The course to enroll in.
     * @return true if enrollment is successful; false otherwise.
     */
    public boolean enrollInCourse(Course course) {
        if (courses.size() < 5 && course != null && !courses.contains(course)) {
            courses.add(course);
            course.addStudent(this);
            return true;
        }
        return false;
    }

    /**
     * Drops a course if within the allowed period.
     * @param course The course to drop.
     * @param dropDate The date when the drop is requested.
     * @param openingDate The opening date of the semester.
     * @return true if the drop is successful; false otherwise.
     */
    public boolean dropCourse(Course course, LocalDate dropDate, LocalDate openingDate) {
        if (courses.contains(course) && dropDate.isBefore(openingDate.plusDays(14))) {
            courses.remove(course);
            course.removeStudent(this);
            return true;
        }
        return false;
    }

    /**
     * Gets the count of courses the student is enrolled in.
     * @return The number of courses.
     */
    public int getCoursesCount() {
        return courses.size();
    }
}

/**
 * Represents a course in the university.
 */
 class Course {
    private String courseName;
    private boolean isResearchBased;
    private List<Student> enrolledStudents;

public Course() {
        this.enrolledStudents = new ArrayList<>();
    }
    public Course(String courseName, boolean isResearchBased) {
        this.courseName = courseName;
        this.isResearchBased = isResearchBased;
        this.enrolledStudents = new ArrayList<>();
    }

    public String getCourseName() {
        return courseName;
    }

    public void setCourseName(String courseName) {
        this.courseName = courseName;
    }

    public boolean isResearchBased() {
        return isResearchBased;
    }

    public void setResearchBased(boolean researchBased) {
        isResearchBased = researchBased;
    }

    public List<Student> getEnrolledStudents() {
        return enrolledStudents;
    }

    /**
     * Adds a student to the course.
     * @param student The student to add.
     * @return true if the student was added; false if already enrolled.
     */
    public boolean addStudent(Student student) {
        if (!enrolledStudents.contains(student)) {
            enrolledStudents.add(student);
            return true;
        }
        return false;
    }

    /**
     * Removes a student from the course.
     * @param student The student to remove.
     * @return true if the student was removed; false if not enrolled.
     */
    public boolean removeStudent(Student student) {
        return enrolledStudents.remove(student);
    }

    /**
     * Counts the number of full-time and part-time students enrolled in the course.
     * @return An array where the first element is the count of full-time students
     *         and the second element is the count of part-time students.
     */
    public int[] countStudents() {
        int fullTimeCount = 0;
        int partTimeCount = 0;
        for (Student student : enrolledStudents) {
            if (student.isFullTime()) {
                fullTimeCount++;
            } else {
                partTimeCount++;
            }
        }
        return new int[]{fullTimeCount, partTimeCount};
    }
}

/**
 * Represents a university that manages students and courses.
 */
 class University {
    private LocalDate openingDate;
    private List<Course> courses;

public University() {
        this.courses = new ArrayList<>();
    }
    public University(LocalDate openingDate) {
        this.openingDate = openingDate;
        this.courses = new ArrayList<>();
    }

    public LocalDate getOpeningDate() {
        return openingDate;
    }

    public void setOpeningDate(LocalDate openingDate) {
        this.openingDate = openingDate;
    }

    public List<Course> getCourses() {
        return courses;
    }

    /**
     * Adds a new course to the university if it does not already exist.
     * @param course The course to add.
     * @return true if the course was added; false if it already exists.
     */
    public boolean addCourse(Course course) {
        if (!courses.contains(course)) {
            courses.add(course);
            return true;
        }
        return false;
    }

    /**
     * Counts the current semester courses by type.
     * @return An array where the first element is the count of research-based courses
     *         and the second element is the count of project-based courses.
     */
    public int[] countCurrentSemesterCourses() {
        int researchCount = 0;
        int projectCount = 0;
        for (Course course : courses) {
            if (course.isResearchBased()) {
                researchCount++;
            } else {
                projectCount++;
            }
        }
        return new int[]{researchCount, projectCount};
    }
}
/*=== COMPILE LOG ===
2025-06-30 11:47:20
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
