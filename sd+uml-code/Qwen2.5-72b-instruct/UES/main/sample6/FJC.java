import java.util.*;
import java.time.*;

 class University {
    private List<Student> students;
    private List<Course> courses;
    private LocalDate openningDate;

    public University(LocalDate openningDate) {
        this.students = new ArrayList<>();
        this.courses = new ArrayList<>();
        this.openningDate = openningDate;
    }

    /**
     * Adds a new course to the current semester if it does not already exist.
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
     * Counts full-time and part-time students in a given course.
     * @param course The course to check.
     * @return A pair of integers representing the count of full-time and part-time students.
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
     * Counts the number of research-based and project-based courses in the current semester.
     * @return A pair of integers representing the count of research-based and project-based courses.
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
    private List<Course> courses;

    public Student(String name, String ID, StudentType type) {
        this.name = name;
        this.ID = ID;
        this.type = type;
        this.courses = new ArrayList<>();
    }

    /**
     * Enrolls a student in a course if they are registered in fewer than five courses and the course is valid.
     * @param course The course to enroll in.
     * @param currentDate The current date for validation.
     * @return true if the enrollment is successful; false otherwise.
     */
    public boolean enroll(Course course, LocalDate currentDate) {
        if (courses.size() >= 5 || !course.isValid(currentDate)) {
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
     * @param currentDate The current date for validation.
     * @return true if the drop is successful; false otherwise.
     */
    public boolean drop(Course course, LocalDate currentDate) {
        if (!courses.contains(course)) {
            return false;
        }
        University university = new University(LocalDate.now());
        if (currentDate.isAfter(university.getOpenningDate().plusDays(14))) {
            return false;
        }
        courses.remove(course);
        course.removeStudent(this);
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

 class Course {
    private String name;
    private CourseType type;
    private List<Student> students;

    public Course(String name, CourseType type) {
        this.name = name;
        this.type = type;
        this.students = new ArrayList<>();
    }

    /**
     * Checks if the course is valid for enrollment based on the current date.
     * @param currentDate The current date for validation.
     * @return true if the course is valid; false otherwise.
     */
    public boolean isValid(LocalDate currentDate) {
        University university = new University(LocalDate.now());
        return !currentDate.isBefore(university.getOpenningDate());
    }

    // Helper methods for bidirectional relationship
    public void addStudent(Student student) {
        if (!students.contains(student)) {
            students.add(student);
        }
    }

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

// Enums
enum StudentType {
    PART_TIME, FULL_TIME
}

enum CourseType {
    RESEARCH_BASED, PROJECT_BASED
}

// Utility Pair class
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
2025-07-02 15:46:26
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
