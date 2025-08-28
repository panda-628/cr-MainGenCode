import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

 class University {
    private LocalDate openingDate;
    private final List<Student> students = new ArrayList<>();
    private final List<Course> courses = new ArrayList<>();

    // Getters and setters
public University() {
    }
    public LocalDate getOpeningDate() {
        return openingDate;
    }

    public void setOpeningDate(LocalDate openingDate) {
        this.openingDate = openingDate;
    }

    public List<Student> getStudents() {
        return Collections.unmodifiableList(students);
    }

    public void addStudent(Student student) {
        this.students.add(student);
    }

    public void removeStudent(Student student) {
        this.students.remove(student);
    }

    public List<Course> getCourses() {
        return Collections.unmodifiableList(courses);
    }

    public void addCourse(Course course) {
        this.courses.add(course);
    }

    public void removeCourse(Course course) {
        this.courses.remove(course);
    }

    /**
     * Enrolls a student in a course for the current semester.
     * The student must be admitted in the university, the course must be offered in the current semester,
     * the student must have less than five courses, and the student must not be already enrolled in the course.
     *
     * @param student The student to enroll
     * @param course The course to enroll the student in
     * @return true if enrollment is successful, false if any condition fails
     */
    public boolean enrollStudentInCourse(Student student, Course course) {
        if (!students.contains(student) || !courses.contains(course) 
            || student.getCoursesEnrolled().size() >= 5 
            || student.getCoursesEnrolled().contains(course)) {
            return false;
        }
        
        student.addCourse(course);
        course.addStudent(student);
        return true;
    }

    /**
     * Drops a course for a student if within the allowed period (first two weeks after semester opening).
     * The student must be enrolled in the course and the drop date must be within 14 days after opening.
     *
     * @param student The student dropping the course
     * @param course The course to be dropped
     * @param dropDate The date when the drop is requested
     * @return true if the drop is successful, false if not enrolled or drop date is invalid
     * @throws IllegalStateException if university opening date is not set
     */
    public boolean dropCourse(Student student, Course course, LocalDate dropDate) {
        if (openingDate == null) {
            throw new IllegalStateException("University opening date not set");
        }
        if (!student.getCoursesEnrolled().contains(course)) {
            return false;
        }
        LocalDate lastDropDate = openingDate.plusDays(14);
        if (dropDate.isBefore(openingDate) || dropDate.isAfter(lastDropDate)) {
            return false;
        }
        
        student.removeCourse(course);
        course.removeStudent(student);
        return true;
    }

    /**
     * Adds a new course to the current semester if it doesn't already exist.
     * Course existence is checked by ID to prevent duplicates.
     *
     * @param course The course to add to the semester
     * @return true if the course was added, false if it already exists
     */
    public boolean addCourseToSemester(Course course) {
        if (courses.contains(course)) {
            return false;
        }
        courses.add(course);
        return true;
    }

    /**
     * Counts full-time and part-time students enrolled in a specific course.
     * Verifies the course exists in the current semester before counting.
     *
     * @param course The course to count students in
     * @return An array where [0] = full-time count, [1] = part-time count
     * @throws IllegalArgumentException if the course is not in the current semester
     */
    public int[] countStudentsInCourse(Course course) {
        if (!courses.contains(course)) {
            throw new IllegalArgumentException("Course not in current semester");
        }
        
        int fullTime = 0;
        int partTime = 0;
        for (Student student : course.getEnrolledStudents()) {
            if (student.getType() == StudentType.FULL_TIME) {
                fullTime++;
            } else if (student.getType() == StudentType.PART_TIME) {
                partTime++;
            }
        }
        return new int[]{fullTime, partTime};
    }

    /**
     * Counts courses in the current semester by type.
     *
     * @return An array where [0] = research-based count, [1] = project-based count
     */
    public int[] countCoursesByType() {
        int researchBased = 0;
        int projectBased = 0;
        for (Course course : courses) {
            if (course.getType() == CourseType.RESEARCH_BASED) {
                researchBased++;
            } else if (course.getType() == CourseType.PROJECT_BASED) {
                projectBased++;
            }
        }
        return new int[]{researchBased, projectBased};
    }
}

class Student {
    private String id;
    private String name;
    private StudentType type;
    private final List<Course> coursesEnrolled = new ArrayList<>();

    // Getters and setters
public Student() {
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

    public List<Course> getCoursesEnrolled() {
        return Collections.unmodifiableList(coursesEnrolled);
    }

    // Helper methods for maintaining relationships
    public void addCourse(Course course) {
        coursesEnrolled.add(course);
    }

    public void removeCourse(Course course) {
        coursesEnrolled.remove(course);
    }

    // Equals and hashCode based on ID
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Student student = (Student) o;
        return Objects.equals(id, student.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}

class Course {
    private String id;
    private String name;
    private CourseType type;
    private final List<Student> enrolledStudents = new ArrayList<>();

    // Getters and setters
public Course() {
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
        return Collections.unmodifiableList(enrolledStudents);
    }

    // Helper methods for maintaining relationships
    public void addStudent(Student student) {
        enrolledStudents.add(student);
    }

    public void removeStudent(Student student) {
        enrolledStudents.remove(student);
    }

    // Equals and hashCode based on ID
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Course course = (Course) o;
        return Objects.equals(id, course.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}

enum StudentType {
    FULL_TIME, PART_TIME
}

enum CourseType {
    RESEARCH_BASED, PROJECT_BASED
}
/*=== COMPILE LOG ===
2025-07-01 20:14:06
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
