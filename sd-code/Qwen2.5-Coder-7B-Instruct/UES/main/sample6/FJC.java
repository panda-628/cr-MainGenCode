import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * Represents a student at the university.
 */
 class Student {
    private String name;
    private String id;
    private String studentType;
    private List<Course> enrolledCourses;

    /**
     * Constructor for Student.
     * @param name The name of the student.
     * @param id The ID of the student.
     * @param studentType The type of the student (part-time/full-time).
     */
public Student() {
        this.enrolledCourses = new ArrayList<>();
    }
    public Student(String name, String id, String studentType) {
        this.name = name;
        this.id = id;
        this.studentType = studentType;
        this.enrolledCourses = new ArrayList<>();
    }

    // Getter and Setter methods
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

    public String getStudentType() {
        return studentType;
    }

    public void setStudentType(String studentType) {
        this.studentType = studentType;
    }

    public List<Course> getEnrolledCourses() {
        return enrolledCourses;
    }

    public void setEnrolledCourses(List<Course> enrolledCourses) {
        this.enrolledCourses = enrolledCourses;
    }
}

/**
 * Represents a course at the university.
 */
 class Course {
    private String name;
    private String courseType;
    private List<Student> studentsEnrolled;

    /**
     * Constructor for Course.
     * @param name The name of the course.
     * @param courseType The type of the course (research-based/project-based).
     */
public Course() {
        this.studentsEnrolled = new ArrayList<>();
    }
    public Course(String name, String courseType) {
        this.name = name;
        this.courseType = courseType;
        this.studentsEnrolled = new ArrayList<>();
    }

    // Getter and Setter methods
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCourseType() {
        return courseType;
    }

    public void setCourseType(String courseType) {
        this.courseType = courseType;
    }

    public List<Student> getStudentsEnrolled() {
        return studentsEnrolled;
    }

    public void setStudentsEnrolled(List<Student> studentsEnrolled) {
        this.studentsEnrolled = studentsEnrolled;
    }
}

/**
 * Represents the current semester at the university.
 */
 class Semester {
    private LocalDate openingDate;
    private List<Course> courses;

    /**
     * Constructor for Semester.
     * @param openingDate The opening date of the semester.
     */
public Semester() {
        this.courses = new ArrayList<>();
    }
    public Semester(LocalDate openingDate) {
        this.openingDate = openingDate;
        this.courses = new ArrayList<>();
    }

    /**
     * Checks if a course is valid for enrollment.
     * @param course The course to check.
     * @return true if the course is valid, false otherwise.
     */
    public boolean isCourseValid(Course course) {
        return !courses.contains(course);
    }

    /**
     * Checks if the drop period is active.
     * @return true if the drop period is active, false otherwise.
     */
    public boolean isDropPeriodActive() {
        LocalDate twoWeeksAfterOpening = openingDate.plusDays(14);
        return LocalDate.now().isBefore(twoWeeksAfterOpening);
    }

    /**
     * Checks if a student is enrolled in a course.
     * @param student The student to check.
     * @param course The course to check.
     * @return true if the student is enrolled in the course, false otherwise.
     */
    public boolean isStudentEnrolled(Student student, Course course) {
        return student.getEnrolledCourses().contains(course);
    }

    /**
     * Checks if a course is enrolled by a student.
     * @param student The student to check.
     * @param course The course to check.
     * @return true if the course is enrolled by the student, false otherwise.
     */
    public boolean isCourseEnrolled(Course course, Student student) {
        return course.getStudentsEnrolled().contains(student);
    }
}

/**
 * Represents the university.
 */
 class University {
    private List<Student> students;
    private List<Course> courses;
    private Semester currentSemester;

    /**
     * Constructor for University.
     * @param students The list of students.
     * @param courses The list of courses.
     * @param currentSemester The current semester.
     */
public University() {
    }
    public University(List<Student> students, List<Course> courses, Semester currentSemester) {
        this.students = students;
        this.courses = courses;
        this.currentSemester = currentSemester;
    }

    /**
     * Enrolls a student in a course.
     * @param student The student to enroll.
     * @param course The course to enroll in.
     * @return true if the student is successfully enrolled, false otherwise.
     */
    public boolean enrollStudent(Student student, Course course) {
        if (student.getEnrolledCourses().size() >= 5 || !currentSemester.isCourseValid(course)) {
            return false;
        }
        student.getEnrolledCourses().add(course);
        course.getStudentsEnrolled().add(student);
        return true;
    }

    /**
     * Drops a course by a student.
     * @param student The student to drop the course.
     * @param course The course to drop.
     * @return true if the course is successfully dropped, false otherwise.
     */
    public boolean dropCourse(Student student, Course course) {
        if (!currentSemester.isDropPeriodActive() || !currentSemester.isStudentEnrolled(student, course)) {
            return false;
        }
        student.getEnrolledCourses().remove(course);
        course.getStudentsEnrolled().remove(student);
        return true;
    }

    /**
     * Adds a new course to the current semester.
     * @param course The course to add.
     * @return true if the course is successfully added, false otherwise.
     */
    public boolean addCourse(Course course) {
        if (!currentSemester.isCourseValid(course)) {
            return false;
        }
        courses.add(course);
        return true;
    }

    /**
     * Counts full-time and part-time students in a course.
     * @param course The course to count students for.
     * @return An array of two integers representing the count of full-time and part-time students.
     */
    public int[] countStudentsByType(Course course) {
        int[] counts = {0, 0};
        for (Student student : course.getStudentsEnrolled()) {
            if ("full-time".equals(student.getStudentType())) {
                counts[0]++;
            } else if ("part-time".equals(student.getStudentType())) {
                counts[1]++;
            }
        }
        return counts;
    }

    /**
     * Counts current-semester courses by type.
     * @return An array of two integers representing the count of research-based and project-based courses.
     */
    public int[] countCoursesByType() {
        int[] counts = {0, 0};
        for (Course course : courses) {
            if ("research-based".equals(course.getCourseType())) {
                counts[0]++;
            } else if ("project-based".equals(course.getCourseType())) {
                counts[1]++;
            }
        }
        return counts;
    }
}
/*=== COMPILE LOG ===
2025-06-30 01:49:31
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
