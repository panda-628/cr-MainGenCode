import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;

enum StudentType {
    PART_TIME,
    FULL_TIME
}

enum CourseType {
    RESEARCH_BASED,
    PROJECT_BASED
}

class Student {
    private String id;
    private String name;
    private StudentType type;
    private List<Course> enrolledCourses;

public Student() {
        this.enrolledCourses = new ArrayList<>();
    }
    public Student(String id, String name, StudentType type) {
        this.id = id;
        this.name = name;
        this.type = type;
        this.enrolledCourses = new ArrayList<>();
    }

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

    public StudentType getType() {
        return type;
    }

    public void setType(StudentType type) {
        this.type = type;
    }

    public List<Course> getEnrolledCourses() {
        return enrolledCourses;
    }

    public void setEnrolledCourses(List<Course> enrolledCourses) {
        this.enrolledCourses = enrolledCourses;
    }

    void addCourse(Course course) {
        enrolledCourses.add(course);
    }

    boolean removeCourse(Course course) {
        return enrolledCourses.remove(course);
    }
}

class Course {
    private String id;
    private String name;
    private CourseType type;
    private List<Student> enrolledStudents;

public Course() {
        this.enrolledStudents = new ArrayList<>();
    }
    public Course(String id, String name, CourseType type) {
        this.id = id;
        this.name = name;
        this.type = type;
        this.enrolledStudents = new ArrayList<>();
    }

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

    public CourseType getType() {
        return type;
    }

    public void setType(CourseType type) {
        this.type = type;
    }

    public List<Student> getEnrolledStudents() {
        return enrolledStudents;
    }

    public void setEnrolledStudents(List<Student> enrolledStudents) {
        this.enrolledStudents = enrolledStudents;
    }

    void addStudent(Student student) {
        enrolledStudents.add(student);
    }

    boolean removeStudent(Student student) {
        return enrolledStudents.remove(student);
    }
}

class Semester {
    private LocalDate openingDate;
    private List<Course> courses;

public Semester() {
        this.courses = new ArrayList<>();
    }
    public Semester(LocalDate openingDate) {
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

    public void setCourses(List<Course> courses) {
        this.courses = courses;
    }

    public boolean addCourse(Course course) {
        for (Course c : courses) {
            if (c.getId().equals(course.getId())) {
                return false;
            }
        }
        courses.add(course);
        return true;
    }

    public boolean containsCourse(String courseId) {
        for (Course c : courses) {
            if (c.getId().equals(courseId)) {
                return true;
            }
        }
        return false;
    }

    public Course getCourse(String courseId) {
        for (Course c : courses) {
            if (c.getId().equals(courseId)) {
                return c;
            }
        }
        return null;
    }
}

 class University {
    private List<Student> students;
    private Semester currentSemester;

    public University() {
        students = new ArrayList<>();
    }

    public List<Student> getStudents() {
        return students;
    }

    public void setStudents(List<Student> students) {
        this.students = students;
    }

    public Semester getCurrentSemester() {
        return currentSemester;
    }

    public void setCurrentSemester(Semester currentSemester) {
        this.currentSemester = currentSemester;
    }

    /**
     * Enrolls a student in a course in the current semester.
     * Checks if the student is admitted, the course exists, and the student has fewer than 5 courses.
     *
     * @param student The student to enroll
     * @param course The course to enroll in
     * @return true if enrollment is successful, false otherwise
     */
    public boolean enrollStudentInCourse(Student student, Course course) {
        if (!students.contains(student)) {
            return false;
        }
        if (currentSemester == null || !currentSemester.containsCourse(course.getId())) {
            return false;
        }
        if (student.getEnrolledCourses().size() >= 5) {
            return false;
        }
        if (student.getEnrolledCourses().contains(course)) {
            return false;
        }
        student.addCourse(course);
        course.addStudent(student);
        return true;
    }

    /**
     * Drops a course for a student on a specific date.
     * Only allowed within 14 days of the semester opening date.
     *
     * @param student The student dropping the course
     * @param course The course to drop
     * @param dropDate The date of the drop request
     * @return true if the drop is successful, false otherwise
     */
    public boolean dropCourse(Student student, Course course, LocalDate dropDate) {
        if (!student.getEnrolledCourses().contains(course)) {
            return false;
        }
        LocalDate openingDate = currentSemester.getOpeningDate();
        long daysBetween = ChronoUnit.DAYS.between(openingDate, dropDate);
        if (daysBetween < 0 || daysBetween > 14) {
            return false;
        }
        student.removeCourse(course);
        course.removeStudent(student);
        return true;
    }

    /**
     * Adds a new course to the current semester if it doesn't already exist.
     *
     * @param course The course to add
     * @return true if the course is added, false if it already exists
     */
    public boolean addCourseToCurrentSemester(Course course) {
        if (currentSemester == null) {
            return false;
        }
        return currentSemester.addCourse(course);
    }

    /**
     * Counts full-time and part-time students enrolled in a course.
     * Verifies the course exists in the current semester.
     *
     * @param course The course to count students for
     * @return An array with full-time count at index 0 and part-time count at index 1
     * @throws IllegalArgumentException if the course does not exist in the current semester
     */
    public int[] countStudentsInCourseByType(Course course) {
        if (currentSemester == null || !currentSemester.containsCourse(course.getId())) {
            throw new IllegalArgumentException("Course does not exist in the current semester.");
        }
        int fullTimeCount = 0;
        int partTimeCount = 0;
        for (Student student : course.getEnrolledStudents()) {
            if (student.getType() == StudentType.FULL_TIME) {
                fullTimeCount++;
            } else if (student.getType() == StudentType.PART_TIME) {
                partTimeCount++;
            }
        }
        return new int[]{fullTimeCount, partTimeCount};
    }

    /**
     * Counts the number of research-based and project-based courses in the current semester.
     *
     * @return An array with research-based count at index 0 and project-based count at index 1
     */
    public int[] countCoursesByType() {
        if (currentSemester == null) {
            return new int[]{0, 0};
        }
        int researchCount = 0;
        int projectCount = 0;
        for (Course course : currentSemester.getCourses()) {
            if (course.getType() == CourseType.RESEARCH_BASED) {
                researchCount++;
            } else if (course.getType() == CourseType.PROJECT_BASED) {
                projectCount++;
            }
        }
        return new int[]{researchCount, projectCount};
    }
}
/*=== COMPILE LOG ===
2025-07-01 20:18:41
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
