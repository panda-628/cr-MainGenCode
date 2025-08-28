import java.util.*;
import java.time.LocalDate;

/**
 * Represents a university with students and courses.
 */
 class University {
    private List<Student> students = new ArrayList<>();
    private List<Course> courses = new ArrayList<>();
    private LocalDate openningDate;

    /**
     * Constructs a University with a specified opening date.
     * @param openningDate The semester's opening date.
     */
    public University(LocalDate openningDate) {
        this.openningDate = openningDate;
    }

    /**
     * Adds a new course to the university if it does not already exist.
     * @param course The course to add.
     * @return True if the course was added successfully; false otherwise.
     */
    public boolean addCourse(Course course) {
        if (!courses.contains(course)) {
            courses.add(course);
            return true;
        }
        return false;
    }

    /**
     * Counts full-time and part-time students in a specific course.
     * @param course The course to evaluate.
     * @return A pair of integers representing the counts of full-time and part-time students.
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
     * Counts research-based and project-based courses in the current semester.
     * @return A pair of integers representing the counts of research-based and project-based courses.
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
 * Represents a student with a name, ID, type, and enrolled courses.
 */
 class Student {
    private String name;
    private String ID;
    private StudentType type;
    private List<Course> courses = new ArrayList<>();

    /**
     * Constructs a Student with a name, ID, and type.
     * @param name The student's name.
     * @param ID The student's ID.
     * @param type The student's type (full-time or part-time).
     */
    public Student(String name, String ID, StudentType type) {
        this.name = name;
        this.ID = ID;
        this.type = type;
    }

    /**
     * Enrolls a student in a course if they are currently registered in fewer than five courses.
     * @param course The course to enroll in.
     * @param currentDate The current date.
     * @return True if enrollment is successful; false otherwise.
     */
    public boolean enroll(Course course, LocalDate currentDate) {
        if (courses.size() >= 5 || !course.isValid(currentDate)) {
            return false;
        }
        if (!courses.contains(course)) {
            courses.add(course);
            course.addStudent(this); // Maintain bidirectional relationship
        }
        return true;
    }

    /**
     * Drops a course if the drop request is within two weeks of the semester's opening date.
     * @param course The course to drop.
     * @param currentDate The current date.
     * @return True if the course was dropped successfully; false otherwise.
     */
    public boolean drop(Course course, LocalDate currentDate, LocalDate openningDate) {
        if (!isWithinTwoWeeks(currentDate, openningDate) || !courses.contains(course)) {
            return false;
        }
        courses.remove(course);
        course.removeStudent(this); // Maintain bidirectional relationship
        return true;
    }

    /**
     * Checks if the current date is within two weeks of the semester's opening date.
     * @param currentDate The current date.
     * @param openningDate The semester's opening date.
     * @return True if the current date is within two weeks; false otherwise.
     */
    private boolean isWithinTwoWeeks(LocalDate currentDate, LocalDate openningDate) {
        return currentDate.isAfter(openningDate.minusDays(1)) && currentDate.isBefore(openningDate.plusDays(14));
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
 * Represents a course with a name and type.
 */
 class Course {
    private String name;
    private CourseType type;
    private List<Student> students = new ArrayList<>();

    /**
     * Constructs a Course with a name and type.
     * @param name The course's name.
     * @param type The course's type (research-based or project-based).
     */
    public Course(String name, CourseType type) {
        this.name = name;
        this.type = type;
    }

    /**
     * Adds a student to the course.
     * @param student The student to add.
     */
    public void addStudent(Student student) {
        if (!students.contains(student)) {
            students.add(student);
        }
    }

    /**
     * Removes a student from the course.
     * @param student The student to remove.
     */
    public void removeStudent(Student student) {
        students.remove(student);
    }

    /**
     * Checks if the course is valid based on the current date.
     * @param currentDate The current date.
     * @return True if the course is valid; false otherwise.
     */
    public boolean isValid(LocalDate currentDate) {
        // Assume all courses are valid unless additional constraints are defined
        return true;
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

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Course course = (Course) o;
        return Objects.equals(name, course.name) && type == course.type;
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, type);
    }
}

/**
 * Represents a pair of values.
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

/**
 * Enum for student types.
 */
 enum StudentType {
    PART_TIME, FULL_TIME
}

/**
 * Enum for course types.
 */
 enum CourseType {
    RESEARCH_BASED, PROJECT_BASED
}
/*=== COMPILE LOG ===
2025-07-02 15:46:53
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
