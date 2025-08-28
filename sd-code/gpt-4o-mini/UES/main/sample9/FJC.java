import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

 class University {
    private List<Student> students;
    private List<Course> courses;

    public University() {
        this.students = new ArrayList<>();
        this.courses = new ArrayList<>();
    }

    /**
     * Add a new course to the current semester.
     * @param courseName The name of the course to be added.
     * @param courseType The type of the course (e.g., "research-based" or "project-based").
     * @return True if the course was added successfully; otherwise, false.
     */
    public boolean addCourse(String courseName, String courseType) {
        for (Course course : courses) {
            if (course.getName().equals(courseName)) {
                return false; // Course already exists
            }
        }
        courses.add(new Course(courseName, courseType));
        return true;
    }

    /**
     * Count current-semester courses by type.
     * @return An array containing the total counts of research-based and project-based courses.
     */
    public int[] countCoursesByType() {
        int researchCount = 0;
        int projectCount = 0;
        for (Course course : courses) {
            if (course.getType().equals("research-based")) {
                researchCount++;
            } else if (course.getType().equals("project-based")) {
                projectCount++;
            }
        }
        return new int[] { researchCount, projectCount };
    }

    // Other methods for managing students can be added here
}

class Student {
    private String name;
    private String id;
    private String type; // "full-time" or "part-time"
    private List<Course> enrolledCourses;
    private LocalDate admissionDate;

public Student() {
        this.enrolledCourses = new ArrayList<>();
    }
    public Student(String name, String id, String type, LocalDate admissionDate) {
        this.name = name;
        this.id = id;
        this.type = type;
        this.admissionDate = admissionDate;
        this.enrolledCourses = new ArrayList<>();
    }

    /**
     * Enroll a student in a course.
     * @param course The course to enroll in.
     * @return True if enrollment was successful; otherwise, false.
     */
    public boolean enrollInCourse(Course course) {
        if (enrolledCourses.size() < 5 && !enrolledCourses.contains(course)) {
            enrolledCourses.add(course);
            course.addStudent(this);
            return true;
        }
        return false;
    }

    /**
     * Drop a course within the first two weeks of the semester start date.
     * @param course The course to drop.
     * @return True if the course was dropped successfully; otherwise, false.
     */
    public boolean dropCourse(Course course) {
        long daysBetween = ChronoUnit.DAYS.between(admissionDate, LocalDate.now());
        if (daysBetween <= 14 && enrolledCourses.remove(course)) {
            course.removeStudent(this);
            return true;
        }
        return false;
    }

    // Getters and Setters for private fields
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

    public LocalDate getAdmissionDate() {
        return admissionDate;
    }
}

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

    /**
     * Add a student to the course.
     * @param student The student to add.
     */
    public void addStudent(Student student) {
        if (!enrolledStudents.contains(student)) {
            enrolledStudents.add(student);
        }
    }

    /**
     * Remove a student from the course.
     * @param student The student to remove.
     */
    public void removeStudent(Student student) {
        enrolledStudents.remove(student);
    }

    /**
     * Count full-time and part-time students enrolled in this course.
     * @return An array containing counts of full-time and part-time students.
     */
    public int[] countStudentsByType() {
        int fullTimeCount = 0;
        int partTimeCount = 0;
        for (Student student : enrolledStudents) {
            if (student.getType().equals("full-time")) {
                fullTimeCount++;
            } else if (student.getType().equals("part-time")) {
                partTimeCount++;
            }
        }
        return new int[] { fullTimeCount, partTimeCount };
    }

    // Getters for private fields
    public String getName() {
        return name;
    }

    public String getType() {
        return type;
    }

    public List<Student> getEnrolledStudents() {
        return enrolledStudents;
    }
}
/*=== COMPILE LOG ===
2025-06-30 11:54:03
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
