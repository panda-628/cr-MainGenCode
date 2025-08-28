import java.time.LocalDate;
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
     * Enrolls the student in a course if valid.
     * @param course The course to enroll in.
     * @return true if enrollment is successful, false otherwise.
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
     * Drops a course if within the allowed drop period.
     * @param course The course to drop.
     * @param semesterStart The opening date of the semester.
     * @return true if drop is successful, false otherwise.
     */
    public boolean dropCourse(Course course, LocalDate semesterStart) {
        if (enrolledCourses.contains(course) && LocalDate.now().isBefore(semesterStart.plusDays(14))) {
            enrolledCourses.remove(course);
            course.removeStudent(this);
            return true;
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

    /**
     * Adds a student to the course.
     * @param student The student to add.
     */
    public void addStudent(Student student) {
        if (!enrolledStudents.contains(student)) {
            enrolledStudents.add(student);
        }
    }

    /**
     * Removes a student from the course.
     * @param student The student to remove.
     */
    public void removeStudent(Student student) {
        enrolledStudents.remove(student);
    }

    /**
     * Counts the number of full-time and part-time students enrolled.
     * @return An array where index 0 is the count of full-time students and index 1 is the count of part-time students.
     */
    public int[] countStudentsByType() {
        int fullTimeCount = 0;
        int partTimeCount = 0;
        for (Student student : enrolledStudents) {
            if ("full-time".equals(student.getType())) {
                fullTimeCount++;
            } else if ("part-time".equals(student.getType())) {
                partTimeCount++;
            }
        }
        return new int[]{fullTimeCount, partTimeCount};
    }
}

/**
 * Represents a university that manages courses and students.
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
     * Adds a new course if it does not already exist.
     * @param course The course to add.
     * @return true if the course was added, false if it already exists.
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
     * @return An array where index 0 is the count of research-based courses and index 1 is the count of project-based courses.
     */
    public int[] countCoursesByType() {
        int researchCount = 0;
        int projectCount = 0;
        for (Course course : courses) {
            if ("research-based".equals(course.getType())) {
                researchCount++;
            } else if ("project-based".equals(course.getType())) {
                projectCount++;
            }
        }
        return new int[]{researchCount, projectCount};
    }
}
/*=== COMPILE LOG ===
2025-06-30 11:52:23
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
