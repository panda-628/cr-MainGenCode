import java.time.LocalDate;
import java.util.*;

/**
 * Represents a student at the university.
 */
 class Student {
    private String name;
    private String id;
    private String type;
    private Set<Course> courses = new HashSet<>();

    /**
     * Constructor for a student.
     * @param name The name of the student.
     * @param id The ID of the student.
     * @param type The type of the student (part-time or full-time).
     */
public Student() {
    }
    public Student(String name, String id, String type) {
        this.name = name;
        this.id = id;
        this.type = type;
    }

    /**
     * Enroll the student in a course if they are not already enrolled and the course is valid.
     * @param course The course to enroll in.
     * @return true if enrollment is successful, false otherwise.
     */
    public boolean enroll(Course course) {
        if (courses.size() >= 5 || !course.isValid()) {
            return false;
        }
        courses.add(course);
        return true;
    }

    /**
     * Drop a course if the student is enrolled and the drop date is within the first two weeks after the semester opening date.
     * @param course The course to drop.
     * @param dropDate The date the student is dropping the course.
     * @return true if the drop is allowed, false otherwise.
     */
    public boolean dropCourse(Course course, LocalDate dropDate) {
        if (!courses.contains(course) || !course.isDropAllowed(dropDate)) {
            return false;
        }
        courses.remove(course);
        return true;
    }

    /**
     * Get the type of the student.
     * @return The type of the student.
     */
    public String getStudentType() {
        return type;
    }

    // Getters and setters for private properties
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

    public Set<Course> getCourses() {
        return courses;
    }

    public void setCourses(Set<Course> courses) {
        this.courses = courses;
    }
}

/**
 * Represents a course at the university.
 */
 class Course {
    private String name;
    private String type; // research-based or project-based
    private LocalDate openingDate;
    private Set<Student> students = new HashSet<>();

    /**
     * Constructor for a course.
     * @param name The name of the course.
     * @param type The type of the course.
     * @param openingDate The opening date of the semester.
     */
public Course() {
    }
    public Course(String name, String type, LocalDate openingDate) {
        this.name = name;
        this.type = type;
        this.openingDate = openingDate;
    }

    /**
     * Add a student to the course if the student is not already enrolled.
     * @param student The student to add.
     * @return true if the student is added, false otherwise.
     */
    public boolean addStudent(Student student) {
        if (students.contains(student)) {
            return false;
        }
        students.add(student);
        return true;
    }

    /**
     * Remove a student from the course if the student is enrolled.
     * @param student The student to remove.
     * @return true if the student is removed, false otherwise.
     */
    public boolean removeStudent(Student student) {
        if (!students.contains(student)) {
            return false;
        }
        students.remove(student);
        return true;
    }

    /**
     * Check if the drop date is within the first two weeks after the semester opening date.
     * @param dropDate The date the student is dropping the course.
     * @return true if the drop is allowed, false otherwise.
     */
    public boolean isDropAllowed(LocalDate dropDate) {
        return dropDate.isBefore(openingDate.plusDays(14));
    }

    /**
     * Check if the course is valid.
     * @return true if the course is valid, false otherwise.
     */
    public boolean isValid() {
        return true; // Placeholder logic for course validation
    }

    // Getters and setters for private properties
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

    public LocalDate getOpeningDate() {
        return openingDate;
    }

    public void setOpeningDate(LocalDate openingDate) {
        this.openingDate = openingDate;
    }

    public Set<Student> getStudents() {
        return students;
    }

    public void setStudents(Set<Student> students) {
        this.students = students;
    }
}

/**
 * Represents the university.
 */
 class University {
    private Set<Course> courses = new HashSet<>();

    /**
     * Add a new course to the university if it does not already exist.
     * @param course The course to add.
     * @return true if the course is added, false otherwise.
     */
public University() {
    }
    public boolean addCourse(Course course) {
        if (courses.contains(course)) {
            return false;
        }
        courses.add(course);
        return true;
    }

    /**
     * Count the number of full-time and part-time students in a course.
     * @param course The course to count students for.
     * @return An array of two integers where the first integer is the count of full-time students and the second is the count of part-time students.
     */
    public int[] countStudentsByType(Course course) {
        int fullTimeCount = 0;
        int partTimeCount = 0;
        for (Student student : course.getStudents()) {
            if (student.getStudentType().equals("full-time")) {
                fullTimeCount++;
            } else {
                partTimeCount++;
            }
        }
        return new int[]{fullTimeCount, partTimeCount};
    }

    /**
     * Count the total number of research-based and project-based courses.
     * @return An array of two integers where the first integer is the count of research-based courses and the second is the count of project-based courses.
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
        return new int[]{researchCount, projectCount};
    }

    // Getters and setters for private properties
    public Set<Course> getCourses() {
        return courses;
    }

    public void setCourses(Set<Course> courses) {
        this.courses = courses;
    }
}
/*=== COMPILE LOG ===
2025-06-30 01:46:04
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
