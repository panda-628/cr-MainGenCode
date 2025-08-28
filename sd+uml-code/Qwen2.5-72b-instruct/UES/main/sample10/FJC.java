import java.util.*;
import java.time.*;

 class University {
    private List<Student> students = new ArrayList<>();
    private List<Course> courses = new ArrayList<>();
    private LocalDate openningDate;

    public University(LocalDate openningDate) {
        this.openningDate = openningDate;
    }

    /**
     * Adds a new course to the university's list of courses if it doesn't already exist.
     * @param course The course to be added.
     * @return true if the course was successfully added; false if the course already exists.
     */
    public boolean addCourse(Course course) {
        if (courses.contains(course)) {
            return false;
        }
        courses.add(course);
        return true;
    }

    /**
     * Counts the number of full-time and part-time students enrolled in a specific course.
     * @param course The course to check.
     * @return A pair containing the count of full-time and part-time students.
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
     * @return A pair containing the count of research-based and project-based courses.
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

 class Student {
    private String name;
    private String ID;
    private StudentType type;
    private List<Course> courses = new ArrayList<>();

    public Student(String name, String ID, StudentType type) {
        this.name = name;
        this.ID = ID;
        this.type = type;
    }

    /**
     * Enrolls a student in a course if they are registered in fewer than five courses and the course is valid.
     * @param course The course to enroll in.
     * @param currentDate The current date.
     * @return true if the enrollment was successful; false otherwise.
     */
    public boolean enroll(Course course, LocalDate currentDate) {
        if (courses.size() >= 5 || !course.isValidCourse(currentDate)) {
            return false;
        }
        if (!courses.contains(course)) {
            courses.add(course);
            course.addStudent(this);
        }
        return true;
    }

    /**
     * Drops a course if the drop date is within the first two weeks after the semester opening date.
     * @param course The course to drop.
     * @param currentDate The current date.
     * @return true if the course was successfully dropped; false otherwise.
     */
    public boolean drop(Course course, LocalDate currentDate) {
        if (!courses.contains(course)) {
            return false;
        }
        if (isWithinDropPeriod(currentDate)) {
            courses.remove(course);
            course.removeStudent(this);
            return true;
        }
        return false;
    }

    private boolean isWithinDropPeriod(LocalDate currentDate) {
        LocalDate dropDeadline = University.this.getOpenningDate().plusDays(14);
        return !currentDate.isAfter(dropDeadline);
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

 class Course {
    private String name;
    private CourseType type;
    private List<Student> students = new ArrayList<>();

    public Course(String name, CourseType type) {
        this.name = name;
        this.type = type;
    }

    /**
     * Checks if the course is valid for enrollment on the given date.
     * @param currentDate The current date.
     * @return true if the course is valid; false otherwise.
     */
    public boolean isValidCourse(LocalDate currentDate) {
        // Example validation: Assume all courses are valid for simplicity
        return true;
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

// Enum Definitions
 enum StudentType {
    PART_TIME, FULL_TIME
}

 enum CourseType {
    RESEARCH_BASED, PROJECT_BASED
}

// Utility Pair Class
 class Pair<T1, T2> {
    private T1 first;
    private T2 second;

    public Pair(T1 first, T2 second) {
        this.first = first;
        this.second = second;
    }

    public T1 getFirst() {
        return first;
    }

    public T2 getSecond() {
        return second;
    }
}
/*=== COMPILE LOG ===
2025-07-02 15:46:43
RESULT\RQ1\openai\Qwen2.5-72b-instruct(uml)\UES_sample15\src\FJC.java:138: 错误: 不是封闭类: University
        LocalDate dropDeadline = University.this.getOpenningDate().plusDays(14);
                                           ^
1 个错误
=== END COMPILE LOG ===*/
