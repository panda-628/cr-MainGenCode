import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * Represents a University that manages students and courses.
 */
 class University {
    private List<Student> students = new ArrayList<>();
    private List<Course> courses = new ArrayList<>();
    private LocalDate openningDate;

    /**
     * Adds a new course to the university if it doesn't already exist.
     * @param course The course to be added.
     * @return true if the course was successfully added; false if it already exists.
     */
    public boolean addCourse(Course course) {
        if (courses.stream().anyMatch(c -> c.getName().equals(course.getName()))) {
            return false;
        }
        courses.add(course);
        return true;
    }

    /**
     * Counts the number of full-time and part-time students enrolled in a specific course.
     * @param course The course to check.
     * @return A Pair containing the count of full-time and part-time students.
     */
    public Pair<Integer, Integer> countStudentsByType(Course course) {
        if (!courses.contains(course)) {
            return new Pair<>(0, 0);
        }
        int fullTimeCount = 0, partTimeCount = 0;
        for (Student student : students) {
            if (student.getCourses().contains(course)) {
                if (student.getType() == StudentType.FULL_TIME) {
                    fullTimeCount++;
                } else {
                    partTimeCount++;
                }
            }
        }
        return new Pair<>(fullTimeCount, partTimeCount);
    }

    /**
     * Counts the total number of research-based and project-based courses in the current semester.
     * @return A Pair containing the count of research-based and project-based courses.
     */
    public Pair<Integer, Integer> countCoursesByType() {
        int researchCount = 0, projectCount = 0;
        for (Course course : courses) {
            if (course.getType() == CourseType.RESEARCH_BASED) {
                researchCount++;
            } else {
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
 * Represents a Student in the university.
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
     * @return true if the enrollment was successful; false otherwise.
     */
    public boolean enroll(Course course, LocalDate currentDate) {
        if (courses.size() >= 5 || courses.contains(course)) {
            return false;
        }
        courses.add(course);
        course.addStudent(this); // Maintain bidirectional relationship
        return true;
    }

    /**
     * Drops a course if the current date is within two weeks of the semester opening date.
     * @param course The course to drop.
     * @param currentDate The current date.
     * @return true if the course was successfully dropped; false otherwise.
     */
    public boolean drop(Course course, LocalDate currentDate, LocalDate openningDate) {
        if (!courses.contains(course)) {
            return false;
        }
        if (currentDate.isAfter(openningDate.plusDays(14))) {
            return false;
        }
        courses.remove(course);
        course.removeStudent(this); // Maintain bidirectional relationship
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
 * Represents a Course offered by the university.
 */
 class Course {
    private String name;
    private CourseType type;
    private List<Student> students = new ArrayList<>();

    /**
     * Adds a student to the course.
     * @param student The student to add.
     */
    public void addStudent(Student student) {
        students.add(student);
    }

    /**
     * Removes a student from the course.
     * @param student The student to remove.
     */
    public void removeStudent(Student student) {
        students.remove(student);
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
 * Represents a pair of values.
 * @param <K> The type of the first value.
 * @param <V> The type of the second value.
 */
 class Pair<K, V> {
    private K key;
    private V value;

    public Pair(K key, V value) {
        this.key = key;
        this.value = value;
    }

    public K getKey() {
        return key;
    }

    public V getValue() {
        return value;
    }
}

/**
 * Enum representing the type of a student.
 */
 enum StudentType {
    PART_TIME,
    FULL_TIME
}

/**
 * Enum representing the type of a course.
 */
 enum CourseType {
    RESEARCH_BASED,
    PROJECT_BASED
}
/*=== COMPILE LOG ===
2025-07-02 15:46:14
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
