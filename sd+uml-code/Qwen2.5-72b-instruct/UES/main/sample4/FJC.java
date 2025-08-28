import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Represents a University with students and courses.
 */
 class University {
    private List<Student> students = new ArrayList<>();
    private List<Course> courses = new ArrayList<>();
    private LocalDate openningDate;

    /**
     * Adds a new course to the university if it does not already exist.
     * @param course The course to be added.
     * @return true if the course was successfully added, false if it already exists.
     */
    public boolean addCourse(Course course) {
        if (courses.stream().anyMatch(c -> c.getName().equals(course.getName()))) {
            return false; // Course already exists
        }
        courses.add(course);
        return true;
    }

    /**
     * Counts the number of full-time and part-time students in a specific course.
     * @param course The course to check.
     * @return A Pair containing the count of full-time and part-time students.
     */
    public Pair<Integer, Integer> countStudentsByType(Course course) {
        if (!courses.contains(course)) {
            return new Pair<>(0, 0); // Course does not exist
        }
        int fullTimeCount = 0;
        int partTimeCount = 0;
        for (Student student : students) {
            if (student.getCourses().contains(course)) {
                if (student.getType() == StudentType.FULL_TIME) {
                    fullTimeCount++;
                } else if (student.getType() == StudentType.PART_TIME) {
                    partTimeCount++;
                }
            }
        }
        return new Pair<>(fullTimeCount, partTimeCount);
    }

    /**
     * Counts the total number of research-based and project-based courses.
     * @return A Pair containing the count of research-based and project-based courses.
     */
    public Pair<Integer, Integer> countCoursesByType() {
        int researchCount = 0;
        int projectCount = 0;
        for (Course course : courses) {
            if (course.getType() == CourseType.RESEARCH_BASED) {
                researchCount++;
            } else if (course.getType() == CourseType.PROJECT_BASED) {
                projectCount++;
            }
        }
        return new Pair<>(researchCount, projectCount);
    }

    // Getters and Setters
    public List<Student> getStudents() {
        return students;
    }

    public void setStudents(List<Student> students) {
        this.students = students;
    }

    public List<Course> getCourses() {
        return courses;
    }

    public void setCourses(List<Course> courses) {
        this.courses = courses;
    }

    public LocalDate getOpenningDate() {
        return openningDate;
    }

    public void setOpenningDate(LocalDate openningDate) {
        this.openningDate = openningDate;
    }
}

/**
 * Represents a Student with a name, ID, type, and enrolled courses.
 */
 class Student {
    private String name;
    private String ID;
    private StudentType type;
    private List<Course> courses = new ArrayList<>();

    /**
     * Enrolls a student in a course if they are registered in fewer than five courses and the course is valid.
     * @param course The course to enroll in.
     * @param currentDate The current date.
     * @return true if the enrollment is successful, false otherwise.
     */
    public boolean enroll(Course course, LocalDate currentDate) {
        if (courses.size() >= 5 || !course.isValid()) {
            return false; // Enrollment limit reached or invalid course
        }
        courses.add(course);
        course.getStudents().add(this); // Maintain bidirectional relationship
        return true;
    }

    /**
     * Drops a course if the current date is within two weeks of the semester opening date.
     * @param course The course to drop.
     * @param currentDate The current date.
     * @return true if the drop is successful, false otherwise.
     */
    public boolean drop(Course course, LocalDate currentDate, LocalDate openningDate) {
        if (currentDate.isAfter(openningDate.plusDays(14))) {
            return false; // Drop period has expired
        }
        if (!courses.contains(course)) {
            return false; // Not enrolled in the course
        }
        courses.remove(course);
        course.getStudents().remove(this); // Maintain bidirectional relationship
        return true;
    }

    // Getters and Setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getID() {
        return ID;
    }

    public void setID(String ID) {
        this.ID = ID;
    }

    public StudentType getType() {
        return type;
    }

    public void setType(StudentType type) {
        this.type = type;
    }

    public List<Course> getCourses() {
        return courses;
    }

    public void setCourses(List<Course> courses) {
        this.courses = courses;
    }
}

/**
 * Represents a Course with a name and type.
 */
 class Course {
    private String name;
    private CourseType type;
    private List<Student> students = new ArrayList<>();

    /**
     * Checks if the course is valid.
     * @return true if the course is valid, false otherwise.
     */
    public boolean isValid() {
        return name != null && type != null;
    }

    // Getters and Setters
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

    public List<Student> getStudents() {
        return students;
    }

    public void setStudents(List<Student> students) {
        this.students = students;
    }
}

/**
 * Enum for StudentType.
 */
 enum StudentType {
    PART_TIME,
    FULL_TIME
}

/**
 * Enum for CourseType.
 */
 enum CourseType {
    RESEARCH_BASED,
    PROJECT_BASED
}

/**
 * Utility class to represent a pair of values.
 */
 class Pair<T, U> {
    private T first;
    private U second;

    public Pair(T first, U second) {
        this.first = first;
        this.second = second;
    }

    public T getFirst() {
        return first;
    }

    public U getSecond() {
        return second;
    }
}
/*=== COMPILE LOG ===
2025-07-02 15:46:55
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
