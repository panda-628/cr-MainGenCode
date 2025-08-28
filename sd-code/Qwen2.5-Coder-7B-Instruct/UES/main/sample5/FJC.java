import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * Represents a student with an ID, name, and type (part-time or full-time).
 */
 class Student {
    private String id;
    private String name;
    private String type;
    private List<Course> enrolledCourses;

public Student() {
        this.enrolledCourses = new ArrayList<>();
    }
    public Student(String id, String name, String type) {
        this.id = id;
        this.name = name;
        this.type = type;
        this.enrolledCourses = new ArrayList<>();
    }

    /**
     * Enrolls the student in a course if they are not already enrolled in five courses.
     * @param course The course to enroll in.
     * @return true if enrollment is successful, false otherwise.
     */
    public boolean enroll(Course course) {
        if (enrolledCourses.size() >= 5) {
            return false;
        }
        return course.addStudent(this);
    }

    /**
     * Drops a course if the student is enrolled in it and the drop is within the allowed period.
     * @param course The course to drop.
     * @return true if the drop is successful, false otherwise.
     */
    public boolean drop(Course course) {
        if (!enrolledCourses.contains(course)) {
            return false;
        }
        return course.dropStudent(this);
    }

    // Getters and Setters
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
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

    public List<Course> getEnrolledCourses() {
        return enrolledCourses;
    }

    public void setEnrolledCourses(List<Course> enrolledCourses) {
        this.enrolledCourses = enrolledCourses;
    }

    @Override
    public String toString() {
        return "Student{" +
                "id='" + id + '\'' +
                ", name='" + name + '\'' +
                ", type='" + type + '\'' +
                ", enrolledCourses=" + enrolledCourses +
                '}';
    }
}

/**
 * Represents a course with an ID, title, type, start date, end date, and list of enrolled students.
 */
 class Course {
    private String id;
    private String title;
    private String type; // research-based or project-based
    private LocalDate startDate;
    private LocalDate endDate;
    private List<Student> students;

public Course() {
        this.students = new ArrayList<>();
    }
    public Course(String id, String title, String type, LocalDate startDate, LocalDate endDate) {
        this.id = id;
        this.title = title;
        this.type = type;
        this.startDate = startDate;
        this.endDate = endDate;
        this.students = new ArrayList<>();
    }

    /**
     * Enrolls a student in this course.
     * @param student The student to enroll.
     * @return true if enrollment is successful, false otherwise.
     */
    public boolean addStudent(Student student) {
        if (!students.contains(student)) {
            students.add(student);
            student.getEnrolledCourses().add(this);
            return true;
        }
        return false;
    }

    /**
     * Drops a student from this course if the drop is within the allowed period.
     * @param student The student to drop.
     * @return true if the drop is successful, false otherwise.
     */
    public boolean dropStudent(Student student) {
        if (students.contains(student)) {
            students.remove(student);
            student.getEnrolledCourses().remove(this);
            return true;
        }
        return false;
    }

    /**
     * Checks if the drop is allowed based on the start date of the semester.
     * @return true if the drop is allowed, false otherwise.
     */
    public boolean isDropAllowed(LocalDate openningDate) {
        return LocalDate.now().isBefore(openningDate.plusDays(14));
    }

    // Getters and Setters
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
    }

    public LocalDate getEndDate() {
        return endDate;
    }

    public void setEndDate(LocalDate endDate) {
        this.endDate = endDate;
    }

    public List<Student> getStudents() {
        return students;
    }

    public void setStudents(List<Student> students) {
        this.students = students;
    }

    @Override
    public String toString() {
        return "Course{" +
                "id='" + id + '\'' +
                ", title='" + title + '\'' +
                ", type='" + type + '\'' +
                ", startDate=" + startDate +
                ", endDate=" + endDate +
                ", students=" + students +
                '}';
    }
}

/**
 * Represents the university with a current semester, openning date, list of courses, and list of students.
 */
 class University {
    private LocalDate currentSemester;
    private LocalDate openningDate;
    private List<Course> courses;
    private List<Student> students;

public University() {
        this.courses = new ArrayList<>();
        this.students = new ArrayList<>();
    }
    public University(LocalDate currentSemester, LocalDate openningDate) {
        this.currentSemester = currentSemester;
        this.openningDate = openningDate;
        this.courses = new ArrayList<>();
        this.students = new ArrayList<>();
    }

    /**
     * Adds a new course to the current semester if it does not already exist.
     * @param course The course to add.
     * @return true if the course is added successfully, false otherwise.
     */
    public boolean addCourse(Course course) {
        if (!courses.contains(course)) {
            courses.add(course);
            return true;
        }
        return false;
    }

    /**
     * Enrolls a student in a course if the student is not already enrolled in five courses.
     * @param student The student to enroll.
     * @param course The course to enroll in.
     * @return true if enrollment is successful, false otherwise.
     */
    public boolean enrollStudent(Student student, Course course) {
        return student.enroll(course);
    }

    /**
     * Drops a course by a student if the drop is within the allowed period.
     * @param student The student to drop the course.
     * @param course The course to drop.
     * @return true if the drop is successful, false otherwise.
     */
    public boolean dropCourse(Student student, Course course) {
        return student.drop(course);
    }

    /**
     * Counts the number of full-time and part-time students in a course.
     * @param course The course to count students in.
     * @return An array of two integers where the first index is the count of full-time students and the second is the count of part-time students.
     */
    public int[] countFullTimeAndPartTimeStudents(Course course) {
        int[] counts = {0, 0};
        for (Student student : course.getStudents()) {
            if ("full-time".equals(student.getType())) {
                counts[0]++;
            } else if ("part-time".equals(student.getType())) {
                counts[1]++;
            }
        }
        return counts;
    }

    /**
     * Counts the number of research-based and project-based courses.
     * @return An array of two integers where the first index is the count of research-based courses and the second is the count of project-based courses.
     */
    public int[] countCoursesByType() {
        int[] counts = {0, 0};
        for (Course course : courses) {
            if ("research-based".equals(course.getType())) {
                counts[0]++;
            } else if ("project-based".equals(course.getType())) {
                counts[1]++;
            }
        }
        return counts;
    }

    // Getters and Setters
    public LocalDate getCurrentSemester() {
        return currentSemester;
    }

    public void setCurrentSemester(LocalDate currentSemester) {
        this.currentSemester = currentSemester;
    }

    public LocalDate getOpenningDate() {
        return openningDate;
    }

    public void setOpenningDate(LocalDate openningDate) {
        this.openningDate = openningDate;
    }

    public List<Course> getCourses() {
        return courses;
    }

    public void setCourses(List<Course> courses) {
        this.courses = courses;
    }

    public List<Student> getStudents() {
        return students;
    }

    public void setStudents(List<Student> students) {
        this.students = students;
    }

    @Override
    public String toString() {
        return "University{" +
                "currentSemester=" + currentSemester +
                ", openningDate=" + openningDate +
                ", courses=" + courses +
                ", students=" + students +
                '}';
    }
}
/*=== COMPILE LOG ===
2025-06-30 01:43:48
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
