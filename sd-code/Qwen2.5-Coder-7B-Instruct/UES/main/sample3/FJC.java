import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Represents a Student with a name, ID, and type (part-time or full-time).
 */
 class Student {
    private String name;
    private String id;
    private String type;
    private List<Course> courses = new ArrayList<>();

    /**
     * Constructs a new Student.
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
     * Gets the name of the student.
     * @return The name of the student.
     */
    public String getName() {
        return name;
    }

    /**
     * Sets the name of the student.
     * @param name The name of the student.
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Gets the ID of the student.
     * @return The ID of the student.
     */
    public String getId() {
        return id;
    }

    /**
     * Sets the ID of the student.
     * @param id The ID of the student.
     */
    public void setId(String id) {
        this.id = id;
    }

    /**
     * Gets the type of the student.
     * @return The type of the student.
     */
    public String getType() {
        return type;
    }

    /**
     * Sets the type of the student.
     * @param type The type of the student.
     */
    public void setType(String type) {
        this.type = type;
    }

    /**
     * Gets the list of courses the student is enrolled in.
     * @return The list of courses.
     */
    public List<Course> getCourses() {
        return courses;
    }

    /**
     * Sets the list of courses the student is enrolled in.
     * @param courses The list of courses.
     */
    public void setCourses(List<Course> courses) {
        this.courses = courses;
    }

    /**
     * Enrolls the student in a course if they are not already enrolled in five courses.
     * @param course The course to enroll in.
     * @return true if enrollment is successful, false otherwise.
     */
    public boolean enrollInCourse(Course course) {
        if (courses.size() >= 5) {
            return false;
        }
        courses.add(course);
        return true;
    }

    /**
     * Drops a course from the student's list of enrolled courses.
     * @param course The course to drop.
     * @return true if the course is dropped successfully, false otherwise.
     */
    public boolean dropCourse(Course course) {
        return courses.remove(course);
    }
}

/**
 * Represents a Course with a unique ID, type (research-based or project-based), and a list of enrolled students.
 */
 class Course {
    private String id;
    private String type;
    private List<Student> students = new ArrayList<>();

    /**
     * Constructs a new Course.
     * @param id The unique ID of the course.
     * @param type The type of the course (research-based or project-based).
     */
public Course() {
    }
    public Course(String id, String type) {
        this.id = id;
        this.type = type;
    }

    /**
     * Gets the unique ID of the course.
     * @return The unique ID of the course.
     */
    public String getId() {
        return id;
    }

    /**
     * Sets the unique ID of the course.
     * @param id The unique ID of the course.
     */
    public void setId(String id) {
        this.id = id;
    }

    /**
     * Gets the type of the course.
     * @return The type of the course.
     */
    public String getType() {
        return type;
    }

    /**
     * Sets the type of the course.
     * @param type The type of the course.
     */
    public void setType(String type) {
        this.type = type;
    }

    /**
     * Gets the list of students enrolled in the course.
     * @return The list of students.
     */
    public List<Student> getStudents() {
        return students;
    }

    /**
     * Sets the list of students enrolled in the course.
     * @param students The list of students.
     */
    public void setStudents(List<Student> students) {
        this.students = students;
    }

    /**
     * Adds a student to the course.
     * @param student The student to add.
     * @return true if the student is added successfully, false otherwise.
     */
    public boolean addStudent(Student student) {
        return students.add(student);
    }

    /**
     * Drops a student from the course.
     * @param student The student to drop.
     * @return true if the student is dropped successfully, false otherwise.
     */
    public boolean dropStudent(Student student) {
        return students.remove(student);
    }
}

/**
 * Represents a University with a list of students and courses.
 */
 class University {
    private List<Student> students = new ArrayList<>();
    private List<Course> courses = new ArrayList<>();

    /**
     * Enrolls a student in a course if the student is not already enrolled in five courses.
     * @param student The student to enroll.
     * @param course The course to enroll in.
     * @return true if the student is enrolled successfully, false otherwise.
     */
public University() {
    }
    public boolean enrollStudentInCourse(Student student, Course course) {
        return student.enrollInCourse(course);
    }

    /**
     * Drops a course from a student's list of enrolled courses.
     * @param student The student to drop the course from.
     * @param course The course to drop.
     * @return true if the course is dropped successfully, false otherwise.
     */
    public boolean dropStudentFromCourse(Student student, Course course) {
        return student.dropCourse(course);
    }

    /**
     * Adds a new course to the university if it does not already exist.
     * @param course The course to add.
     * @return true if the course is added successfully, false otherwise.
     */
    public boolean addCourse(Course course) {
        if (courses.stream().anyMatch(c -> c.getId().equals(course.getId()))) {
            return false;
        }
        courses.add(course);
        return true;
    }

    /**
     * Counts the number of full-time and part-time students in a course.
     * @param course The course to count students for.
     * @return An array of two integers where the first is the count of full-time students and the second is the count of part-time students.
     */
    public int[] countStudentsByType(Course course) {
        int fullTimeCount = 0;
        int partTimeCount = 0;
        for (Student student : course.getStudents()) {
            if ("full-time".equals(student.getType())) {
                fullTimeCount++;
            } else if ("part-time".equals(student.getType())) {
                partTimeCount++;
            }
        }
        return new int[]{fullTimeCount, partTimeCount};
    }

    /**
     * Counts the total number of research-based and project-based courses.
     * @return An array of two integers where the first is the count of research-based courses and the second is the count of project-based courses.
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
2025-06-30 01:44:24
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
