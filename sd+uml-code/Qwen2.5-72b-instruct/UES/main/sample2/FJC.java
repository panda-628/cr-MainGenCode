import java.util.*;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

/**
 * Represents a university that manages students and courses.
 */
 class University {
    private List<Student> students;
    private List<Course> courses;
    private LocalDate openningDate;

    /**
     * Constructs a new University instance.
     * @param openningDate The semester's opening date.
     */
    public University(LocalDate openningDate) {
        this.students = new ArrayList<>();
        this.courses = new ArrayList<>();
        this.openningDate = openningDate;
    }

    /**
     * Adds a new course to the current semester if it does not already exist.
     * @param course The course to add.
     * @return True if the course was successfully added; false otherwise.
     */
    public boolean addCourse(Course course) {
        if (courses.stream().anyMatch(c -> c.getName().equals(course.getName()))) {
            return false;
        }
        courses.add(course);
        return true;
    }

    /**
     * Counts full-time and part-time students enrolled in a specific course.
     * @param course The course to evaluate.
     * @return A pair containing the counts of full-time and part-time students.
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
     * Counts the total number of research-based and project-based courses.
     * @return A pair containing the counts of research-based and project-based courses.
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
 * Represents a student who can enroll in courses.
 */
 class Student {
    private String name;
    private String ID;
    private StudentType type;
    private List<Course> courses;

    /**
     * Constructs a new Student instance.
     * @param name The student's name.
     * @param ID The student's unique ID.
     * @param type The student's type (full-time or part-time).
     */
    public Student(String name, String ID, StudentType type) {
        this.name = name;
        this.ID = ID;
        this.type = type;
        this.courses = new ArrayList<>();
    }

    /**
     * Enrolls the student in a course if they are registered in fewer than five courses.
     * @param course The course to enroll in.
     * @param currentDate The current date.
     * @return True if enrollment is successful; false otherwise.
     */
    public boolean enroll(Course course, LocalDate currentDate) {
        if (courses.size() >= 5 || !course.isValid()) {
            return false;
        }
        courses.add(course);
        return true;
    }

    /**
     * Drops a course if the current date is within the first two weeks after the opening date.
     * @param course The course to drop.
     * @param currentDate The current date.
     * @return True if the course is successfully dropped; false otherwise.
     */
    public boolean drop(Course course, LocalDate currentDate) {
        if (!isWithinDropPeriod(currentDate) || !courses.contains(course)) {
            return false;
        }
        courses.remove(course);
        return true;
    }

    /**
     * Checks if the current date is within the first two weeks after the opening date.
     * @param currentDate The current date.
     * @return True if within the drop period; false otherwise.
     */
    private boolean isWithinDropPeriod(LocalDate currentDate) {
        long daysSinceOpening = ChronoUnit.DAYS.between(openningDate, currentDate);
        return daysSinceOpening <= 14;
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
 * Represents a course offered by the university.
 */
 class Course {
    private String name;
    private CourseType type;

    /**
     * Constructs a new Course instance.
     * @param name The course's name.
     * @param type The course's type (research-based or project-based).
     */
    public Course(String name, CourseType type) {
        this.name = name;
        this.type = type;
    }

    /**
     * Checks if the course is valid.
     * @return True if the course is valid; false otherwise.
     */
    public boolean isValid() {
        return name != null && !name.isEmpty() && type != null;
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

/**
 * Utility class to represent a pair of values.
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
/*=== COMPILE LOG ===
2025-07-02 15:46:49
RESULT\RQ1\openai\Qwen2.5-72b-instruct(uml)\UES_sample7\src\FJC.java:156: 错误: 找不到符号
        long daysSinceOpening = ChronoUnit.DAYS.between(openningDate, currentDate);
                                                        ^
  符号:   变量 openningDate
  位置: 类 Student
1 个错误
=== END COMPILE LOG ===*/
