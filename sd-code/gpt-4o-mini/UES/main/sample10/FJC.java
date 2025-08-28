import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Represents a university that manages students and courses.
 */
class University {
    private List<Student> students;
    private List<Course> courses;

    public University() {
        students = new ArrayList<>();
        courses = new ArrayList<>();
    }

    /**
     * Adds a new course to the university if it does not already exist.
     * @param course The course to be added.
     * @return true if the course was added successfully, false if it already exists.
     */
    public boolean addCourse(Course course) {
        if (courses.contains(course)) {
            return false; // Course already exists
        }
        courses.add(course);
        return true;
    }

    /**
     * Counts current-semester courses by type.
     * @return An array where the first element is the number of research-based courses, 
     *         and the second element is the number of project-based courses.
     */
    public int[] countCoursesByType() {
        int researchCount = 0;
        int projectCount = 0;

        for (Course course : courses) {
            if (course.getCourseType() == CourseType.RESEARCH_BASED) {
                researchCount++;
            } else if (course.getCourseType() == CourseType.PROJECT_BASED) {
                projectCount++;
            }
        }
        return new int[]{researchCount, projectCount};
    }

    // Getters and Setters for students and courses
    public List<Student> getStudents() {
        return students;
    }

    public List<Course> getCourses() {
        return courses;
    }
}

/**
 * Represents a student in a university.
 */
class Student {
    private String name;
    private String id;
    private StudentType studentType;
    private List<Course> enrolledCourses;

public Student() {
        this.enrolledCourses = new ArrayList<>();
    }
    public Student(String name, String id, StudentType studentType) {
        this.name = name;
        this.id = id;
        this.studentType = studentType;
        this.enrolledCourses = new ArrayList<>();
    }

    /**
     * Enrolls the student in a course if they are not already enrolled in five courses.
     * @param course The course to enroll in.
     * @return true if the enrollment is successful, false otherwise.
     */
    public boolean enrollInCourse(Course course) {
        if (enrolledCourses.size() >= 5 || !course.isValid()) {
            return false; // Cannot enroll
        }
        enrolledCourses.add(course);
        course.addStudent(this);
        return true;
    }

    /**
     * Drops a course if within the first two weeks of the semester.
     * @param course The course to drop.
     * @param dropDate The date the student wishes to drop the course.
     * @param semesterStartDate The opening date of the semester.
     * @return true if the drop is successful, false otherwise.
     */
    public boolean dropCourse(Course course, LocalDate dropDate, LocalDate semesterStartDate) {
        if (dropDate.isBefore(semesterStartDate.plusDays(14)) && enrolledCourses.contains(course)) {
            enrolledCourses.remove(course);
            course.removeStudent(this);
            return true;
        }
        return false; // Drop not successful
    }

    // Getters and Setters for name, id, studentType, and enrolledCourses
    public String getName() {
        return name;
    }

    public String getId() {
        return id;
    }

    public StudentType getStudentType() {
        return studentType;
    }

    public List<Course> getEnrolledCourses() {
        return enrolledCourses;
    }
}

/**
 * Represents a course in the university.
 */
class Course {
    private String courseName;
    private CourseType courseType;
    private List<Student> enrolledStudents;

public Course() {
        this.enrolledStudents = new ArrayList<>();
    }
    public Course(String courseName, CourseType courseType) {
        this.courseName = courseName;
        this.courseType = courseType;
        this.enrolledStudents = new ArrayList<>();
    }

    /**
     * Adds a student to the course.
     * @param student The student to be added.
     */
    public void addStudent(Student student) {
        if (!enrolledStudents.contains(student)) {
            enrolledStudents.add(student);
        }
    }

    /**
     * Removes a student from the course.
     * @param student The student to be removed.
     */
    public void removeStudent(Student student) {
        enrolledStudents.remove(student);
    }

    /**
     * Counts full-time and part-time students enrolled in the course.
     * @return An array where the first element is the count of full-time students,
     *         and the second element is the count of part-time students.
     */
    public int[] countStudentsByType() {
        int fullTimeCount = 0;
        int partTimeCount = 0;

        for (Student student : enrolledStudents) {
            if (student.getStudentType() == StudentType.FULL_TIME) {
                fullTimeCount++;
            } else if (student.getStudentType() == StudentType.PART_TIME) {
                partTimeCount++;
            }
        }
        return new int[]{fullTimeCount, partTimeCount};
    }

    // Getters for courseName, courseType, and enrolledStudents
    public String getCourseName() {
        return courseName;
    }

    public CourseType getCourseType() {
        return courseType;
    }

    public List<Student> getEnrolledStudents() {
        return enrolledStudents;
    }

    public boolean isValid() {
        // Placeholder for actual validation logic
        return true;
    }
}

/**
 * Enum representing types of students.
 */
enum StudentType {
    FULL_TIME,
    PART_TIME
}

/**
 * Enum representing types of courses.
 */
enum CourseType {
    RESEARCH_BASED,
    PROJECT_BASED
}
/*=== COMPILE LOG ===
2025-06-30 11:47:49
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
