import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Represents a University.
 */
 class University {
    private String name;
    private LocalDate openingDate;
    private List<Student> students;
    private List<Course> courses;

    /**
     * Enroll a student in a course.
     * @param student The student to enroll.
     * @param course The course to enroll in.
     * @return true if enrollment is successful, false otherwise.
     */
public University() {
    }
    public boolean enrollStudentInCourse(Student student, Course course) {
        if (student.getCourses().size() >= 5 || !course.isValid()) {
            return false;
        }
        student.addCourse(course);
        course.addStudent(student);
        return true;
    }

    /**
     * Drop a course by a student.
     * @param student The student who wants to drop the course.
     * @param course The course to drop.
     * @return true if the drop date is within the allowed period, false otherwise.
     */
    public boolean dropCourseByStudent(Student student, Course course) {
        if (!course.isDropAllowedWithinFirstTwoWeeks()) {
            return false;
        }
        student.removeCourse(course);
        course.removeStudent(student);
        return true;
    }

    /**
     * Add a new research-based or project-based course to the current semester.
     * @param courseName The name of the course.
     * @param courseType The type of the course (research-based or project-based).
     * @return true on success, false otherwise.
     */
    public boolean addCourse(String courseName, String courseType) {
        Course course = new Course(courseName, courseType);
        if (courses.stream().noneMatch(c -> c.getName().equals(courseName))) {
            courses.add(course);
            return true;
        }
        return false;
    }

    /**
     * Count full-time and part-time students in a course.
     * @param courseName The name of the course.
     * @return A map with the counts of full-time and part-time students.
     */
    public Map<String, Integer> countStudentsByTypeInCourse(String courseName) {
        Course course = courses.stream().filter(c -> c.getName().equals(courseName)).findFirst().orElse(null);
        if (course == null) {
            return new HashMap<>();
        }
        int fullTimeCount = 0;
        int partTimeCount = 0;
        for (Student student : course.getStudents()) {
            if (student.getType().equals("full-time")) {
                fullTimeCount++;
            } else if (student.getType().equals("part-time")) {
                partTimeCount++;
            }
        }
        Map<String, Integer> countMap = new HashMap<>();
        countMap.put("full-time", fullTimeCount);
        countMap.put("part-time", partTimeCount);
        return countMap;
    }

    /**
     * Count current-semester courses by type.
     * @return A map with the counts of research-based and project-based courses.
     */
    public Map<String, Integer> countCoursesByType() {
        int researchCount = 0;
        int projectCount = 0;
        for (Course course : courses) {
            if (course.getType().equals("research-based")) {
                researchCount++;
            } else if (course.getType().equals("project-based")) {
                projectCount++;
            }
        }
        Map<String, Integer> countMap = new HashMap<>();
        countMap.put("research-based", researchCount);
        countMap.put("project-based", projectCount);
        return countMap;
    }

    // Getters and setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public LocalDate getOpeningDate() {
        return openingDate;
    }

    public void setOpeningDate(LocalDate openingDate) {
        this.openingDate = openingDate;
    }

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
}

/**
 * Represents a Student.
 */
 class Student {
    private String name;
    private String id;
    private String type;
    private List<Course> courses;

    /**
     * Constructor for Student.
     * @param name The name of the student.
     * @param id The ID of the student.
     * @param type The type of the student (full-time or part-time).
     */
public Student() {
        this.courses = new ArrayList<>();
    }
    public Student(String name, String id, String type) {
        this.name = name;
        this.id = id;
        this.type = type;
        this.courses = new ArrayList<>();
    }

    /**
     * Enroll the student in a course.
     * @param course The course to enroll in.
     */
    public void addCourse(Course course) {
        courses.add(course);
    }

    /**
     * Drop a course by the student.
     * @param course The course to drop.
     */
    public void removeCourse(Course course) {
        courses.remove(course);
    }

    // Getters and setters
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

    public List<Course> getCourses() {
        return courses;
    }

    public void setCourses(List<Course> courses) {
        this.courses = courses;
    }
}

/**
 * Represents a Course.
 */
 class Course {
    private String name;
    private String type;
    private LocalDate startDate;
    private List<Student> students;

    /**
     * Constructor for Course.
     * @param name The name of the course.
     * @param type The type of the course (research-based or project-based).
     */
public Course() {
        this.startDate = LocalDate.now();
        this.students = new ArrayList<>();
    }
    public Course(String name, String type) {
        this.name = name;
        this.type = type;
        this.startDate = LocalDate.now();
        this.students = new ArrayList<>();
    }

    /**
     * Check if the course is valid.
     * @return true if the course is valid, false otherwise.
     */
    public boolean isValid() {
        // Assume all courses are valid for simplicity
        return true;
    }

    /**
     * Check if dropping the course is allowed within the first two weeks.
     * @return true if the drop date is within the allowed period, false otherwise.
     */
    public boolean isDropAllowedWithinFirstTwoWeeks() {
        return LocalDate.now().isBefore(startDate.plusDays(14));
    }

    /**
     * Enroll a student in the course.
     * @param student The student to enroll in.
     */
    public void addStudent(Student student) {
        students.add(student);
    }

    /**
     * Drop a student from the course.
     * @param student The student to drop.
     */
    public void removeStudent(Student student) {
        students.remove(student);
    }

    // Getters and setters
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

    public LocalDate getStartDate() {
        return startDate;
    }

    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
    }

    public List<Student> getStudents() {
        return students;
    }

    public void setStudents(List<Student> students) {
        this.students = students;
    }
}
/*=== COMPILE LOG ===
2025-06-30 01:47:18
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
