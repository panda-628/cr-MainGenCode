import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;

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

    public String getName() {
        return name;
    }

    public String getId() {
        return id;
    }

    public String getType() {
        return type;
    }

    public List<Course> getEnrolledCourses() {
        return enrolledCourses;
    }

    /**
     * Enroll a student in a course.
     * @param course The course to enroll in.
     * @return true if the enrollment is successful, otherwise false.
     */
    public boolean enrollInCourse(Course course) {
        if (enrolledCourses.size() < 5 && course != null && !enrolledCourses.contains(course)) {
            enrolledCourses.add(course);
            course.addStudent(this);
            return true;
        }
        return false;
    }

    /**
     * Drop a course within the allowed drop period.
     * @param course The course to drop.
     * @param semesterStartDate The opening date of the semester.
     * @return true if the course drop is successful, otherwise false.
     */
    public boolean dropCourse(Course course, LocalDate semesterStartDate) {
        if (enrolledCourses.contains(course)) {
            long daysSinceStart = ChronoUnit.DAYS.between(semesterStartDate, LocalDate.now());
            if (daysSinceStart <= 14) {
                enrolledCourses.remove(course);
                course.removeStudent(this);
                return true;
            }
        }
        return false;
    }
}

/**
 * Represents a course in the university.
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

    public String getName() {
        return name;
    }

    public String getType() {
        return type;
    }

    public List<Student> getEnrolledStudents() {
        return enrolledStudents;
    }

    /**
     * Add a student to this course.
     * @param student The student to add.
     */
    public void addStudent(Student student) {
        if (!enrolledStudents.contains(student)) {
            enrolledStudents.add(student);
        }
    }

    /**
     * Remove a student from this course.
     * @param student The student to remove.
     */
    public void removeStudent(Student student) {
        enrolledStudents.remove(student);
    }

    /**
     * Count the number of full-time and part-time students in this course.
     * @return An integer array where [0] is full-time count and [1] is part-time count.
     */
    public int[] countStudentTypes() {
        int fullTimeCount = 0;
        int partTimeCount = 0;
        for (Student student : enrolledStudents) {
            if ("full-time".equals(student.getType())) {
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
    private List<Course> courses;

    public University() {
        this.courses = new ArrayList<>();
    }

    public List<Course> getCourses() {
        return courses;
    }

    /**
     * Add a new course if it does not already exist.
     * @param course The course to add.
     * @return true if the course was added successfully, otherwise false.
     */
    public boolean addCourse(Course course) {
        if (!courses.contains(course)) {
            courses.add(course);
            return true;
        }
        return false;
    }

    /**
     * Count current-semester courses by type.
     * @return An integer array where [0] is the count of research-based courses and [1] is project-based courses.
     */
    public int[] countCoursesByType() {
        int researchCount = 0;
        int projectCount = 0;
        for (Course course : courses) {
            if ("research-based".equals(course.getType())) {
                researchCount++;
            } else {
                projectCount++;
            }
        }
        return new int[]{researchCount, projectCount};
    }
}
/*=== COMPILE LOG ===
2025-06-30 11:50:59
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
