import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * Represents a student with a name, ID, and enrollment type.
 */
 class Student {
    private String name;
    private String id;
    private String type; // part-time or full-time
    private List<Course> courses;

public Student() {
        this.courses = new ArrayList<>();
    }
    public Student(String name, String id, String type) {
        this.name = name;
        this.id = id;
        this.type = type;
        this.courses = new ArrayList<>();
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

    public List<Course> getCourses() {
        return courses;
    }

    public void setCourses(List<Course> courses) {
        this.courses = courses;
    }

    /**
     * Enrolls a student in a course.
     * @param course The course to enroll in.
     * @return true if the student was successfully enrolled, false otherwise.
     */
    public boolean enrollCourse(Course course) {
        if (courses.size() >= 5 || !course.isValid()) {
            return false;
        }
        courses.add(course);
        course.addStudent(this);
        return true;
    }

    /**
     * Drops a course by a student.
     * @param course The course to drop.
     * @return true if the course was successfully dropped, false otherwise.
     */
    public boolean dropCourse(Course course) {
        if (!courses.contains(course) || !course.canDrop()) {
            return false;
        }
        courses.remove(course);
        course.removeStudent(this);
        return true;
    }
}

/**
 * Represents a course with a course ID, title, type, and a list of students.
 */
 class Course {
    private String courseId;
    private String title;
    private String type; // research-based or project-based
    private List<Student> students;

public Course() {
        this.students = new ArrayList<>();
    }
    public Course(String courseId, String title, String type) {
        this.courseId = courseId;
        this.title = title;
        this.type = type;
        this.students = new ArrayList<>();
    }

    // Getters and Setters
    public String getCourseId() {
        return courseId;
    }

    public void setCourseId(String courseId) {
        this.courseId = courseId;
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

    public List<Student> getStudents() {
        return students;
    }

    public void setStudents(List<Student> students) {
        this.students = students;
    }

    /**
     * Adds a student to the course.
     * @param student The student to add.
     */
    public void addStudent(Student student) {
        students.add(student);
    }

    /**
     * Removes a student from the course.
     * @param student The student to remove.
     */
    public void removeStudent(Student student) {
        students.remove(student);
    }

    /**
     * Checks if the course is valid for enrollment.
     * @return true if the course is valid, false otherwise.
     */
    public boolean isValid() {
        // Add validation logic here
        return true;
    }

    /**
     * Checks if the course can be dropped.
     * @return true if the course can be dropped, false otherwise.
     */
    public boolean canDrop() {
        // Add drop date validation logic here
        return true;
    }
}

/**
 * Represents a university with a list of students, courses, and an opening date.
 */
 class University {
    private List<Student> students;
    private List<Course> courses;
    private LocalDate openingDate;

public University() {
        this.students = new ArrayList<>();
        this.courses = new ArrayList<>();
    }
    public University(LocalDate openingDate) {
        this.students = new ArrayList<>();
        this.courses = new ArrayList<>();
        this.openingDate = openingDate;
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

    public LocalDate getOpeningDate() {
        return openingDate;
    }

    public void setOpeningDate(LocalDate openingDate) {
        this.openingDate = openingDate;
    }

    /**
     * Enrolls a student in the university.
     * @param student The student to enroll.
     */
    public void enrollStudent(Student student) {
        students.add(student);
    }

    /**
     * Adds a new course to the university.
     * @param course The course to add.
     * @return true if the course was successfully added, false otherwise.
     */
    public boolean addCourse(Course course) {
        if (courses.contains(course)) {
            return false;
        }
        courses.add(course);
        return true;
    }
}

/**
 * Represents a semester with a list of courses and a starting date.
 */
 class Semester {
    private List<Course> courses;
    private LocalDate startingDate;

public Semester() {
        this.courses = new ArrayList<>();
    }
    public Semester(LocalDate startingDate) {
        this.courses = new ArrayList<>();
        this.startingDate = startingDate;
    }

    // Getters and Setters
    public List<Course> getCourses() {
        return courses;
    }

    public void setCourses(List<Course> courses) {
        this.courses = courses;
    }

    public LocalDate getStartingDate() {
        return startingDate;
    }

    public void setStartingDate(LocalDate startingDate) {
        this.startingDate = startingDate;
    }

    /**
     * Counts the number of research-based and project-based courses.
     * @return An array where the first element is the count of research-based courses and the second is the count of project-based courses.
     */
    public int[] countCoursesByType() {
        int[] counts = new int[2]; // [research-based, project-based]
        for (Course course : courses) {
            if ("research-based".equals(course.getType())) {
                counts[0]++;
            } else if ("project-based".equals(course.getType())) {
                counts[1]++;
            }
        }
        return counts;
    }
}
/*=== COMPILE LOG ===
2025-06-30 01:46:16
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
