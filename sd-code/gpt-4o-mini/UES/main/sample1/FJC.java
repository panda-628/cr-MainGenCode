import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Represents a university that manages students and courses.
 */
class University {
    private List<Course> courses;

    public University() {
        this.courses = new ArrayList<>();
    }

    /**
     * Adds a new research-based or project-based course to the university.
     * @param course The course to be added.
     * @return true if the course was added successfully, false if it already exists.
     */
    public boolean addCourse(Course course) {
        for (Course existingCourse : courses) {
            if (existingCourse.getName().equals(course.getName())) {
                return false; // Course already exists
            }
        }
        courses.add(course);
        return true;
    }

    /**
     * Counts the current-semester courses by type.
     * @return An array with the number of research-based and project-based courses.
     */
    public int[] countCoursesByType() {
        int researchCount = 0;
        int projectCount = 0;

        for (Course course : courses) {
            if (course.getType() == CourseType.RESEARCH_BASED) {
                researchCount++;
            } else if (course.getType() == CourseType.PROJECT_BASED) {
                projectCount++;
            }
        }

        return new int[]{researchCount, projectCount};
    }
}

/**
 * Represents a student enrolled in the university.
 */
class Student {
    private String name;
    private String id;
    private List<Course> enrolledCourses;
    private boolean isFullTime;

public Student() {
        this.enrolledCourses = new ArrayList<>();
    }
    public Student(String name, String id, boolean isFullTime) {
        this.name = name;
        this.id = id;
        this.isFullTime = isFullTime;
        this.enrolledCourses = new ArrayList<>();
    }

    /**
     * Enrolls the student in a specified course.
     * @param course The course to enroll in.
     * @return true if the enrollment was successful, false otherwise.
     */
    public boolean enrollInCourse(Course course) {
        if (enrolledCourses.size() >= 5 || !course.isActive()) {
            return false; // Already enrolled in 5 courses or course is invalid
        }
        enrolledCourses.add(course);
        course.addStudent(this);
        return true;
    }

    /**
     * Drops a course if it's within the allowed drop period.
     * @param course The course to drop.
     * @param dropDate The date when the student wishes to drop the course.
     * @param openingDate The opening date of the semester.
     * @return true if the course was dropped successfully, false otherwise.
     */
    public boolean dropCourse(Course course, LocalDate dropDate, LocalDate openingDate) {
        if (dropDate.isBefore(openingDate.plusDays(14)) && enrolledCourses.contains(course)) {
            enrolledCourses.remove(course);
            course.removeStudent(this);
            return true; // Successfully dropped the course
        }
        return false; // Drop period exceeded or not enrolled
    }

    // Getters and Setters
    public String getName() {
        return name;
    }

    public String getId() {
        return id;
    }

    public boolean isFullTime() {
        return isFullTime;
    }

    public List<Course> getEnrolledCourses() {
        return enrolledCourses;
    }
}

/**
 * Represents a course offered by the university.
 */
class Course {
    private String name;
    private CourseType type;
    private List<Student> enrolledStudents;
    private LocalDate openingDate;

public Course() {
        this.enrolledStudents = new ArrayList<>();
    }
    public Course(String name, CourseType type, LocalDate openingDate) {
        this.name = name;
        this.type = type;
        this.openingDate = openingDate;
        this.enrolledStudents = new ArrayList<>();
    }

    /**
     * Adds a student to the course.
     * @param student The student to add.
     */
    public void addStudent(Student student) {
        enrolledStudents.add(student);
    }

    /**
     * Removes a student from the course.
     * @param student The student to remove.
     */
    public void removeStudent(Student student) {
        enrolledStudents.remove(student);
    }

    /**
     * Counts the number of full-time and part-time students in the course.
     * @return An array with counts of full-time and part-time students.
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

    public String getName() {
        return name;
    }

    public CourseType getType() {
        return type;
    }

    public boolean isActive() {
        return LocalDate.now().isAfter(openingDate); // Course is considered active after opening date
    }

    // Getters and Setters
    public LocalDate getOpeningDate() {
        return openingDate;
    }
}

/**
 * Enum for course types.
 */
enum CourseType {
    RESEARCH_BASED, PROJECT_BASED;
}
/*=== COMPILE LOG ===
2025-06-30 11:48:33
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
