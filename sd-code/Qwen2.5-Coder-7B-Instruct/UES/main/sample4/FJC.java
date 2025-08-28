import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Represents a student with a name, ID, and type (part-time or full-time).
 */
 class Student {
    private String name;
    private String id;
    private String type; // "part-time" or "full-time"
    private List<Course> courses;

public Student() {
        this.courses = new ArrayList<>();
    }
    public Student(String name, String id, String type) {
        this.name = name;
        this.id = id;
        this.type = type;
        this.courses = new ArrayList<>();
    }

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

    /**
     * Enrolls a student in a course if they are not already enrolled in five courses and the course is valid.
     * @param course The course to enroll in.
     * @return true if enrollment is successful, false otherwise.
     */
    public boolean enrollInCourse(Course course) {
        if (courses.size() >= 5 || !course.isValid()) {
            return false;
        }
        courses.add(course);
        return true;
    }

    /**
     * Drops a course by a student if the student is enrolled and the drop date is within the first two weeks.
     * @param course The course to drop.
     * @param openingDate The semester opening date.
     * @return true if the drop is successful, false otherwise.
     */
    public boolean dropCourse(Course course, LocalDate openingDate) {
        if (!courses.contains(course) || (LocalDate.now().isAfter(openingDate.plusDays(14)))) {
            return false;
        }
        courses.remove(course);
        return true;
    }
}

/**
 * Represents a course with a name, type (research-based or project-based), and list of enrolled students.
 */
 class Course {
    private String name;
    private String type; // "research-based" or "project-based"
    private List<Student> students;

public Course() {
        this.students = new ArrayList<>();
    }
    public Course(String name, String type) {
        this.name = name;
        this.type = type;
        this.students = new ArrayList<>();
    }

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

    public List<Student> getStudents() {
        return students;
    }

    public void setStudents(List<Student> students) {
        this.students = students;
    }

    /**
     * Adds a student to the course if the student is not already enrolled and the course is valid.
     * @param student The student to add.
     * @return true if the student is added successfully, false otherwise.
     */
    public boolean addStudent(Student student) {
        if (students.contains(student) || !isValid()) {
            return false;
        }
        students.add(student);
        return true;
    }

    /**
     * Removes a student from the course if the student is enrolled.
     * @param student The student to remove.
     * @return true if the student is removed successfully, false otherwise.
     */
    public boolean removeStudent(Student student) {
        if (!students.contains(student)) {
            return false;
        }
        students.remove(student);
        return true;
    }

    /**
     * Checks if the course is valid (e.g., not already added).
     * @return true if the course is valid, false otherwise.
     */
    public boolean isValid() {
        // Implement logic to check if the course is valid
        return true;
    }
}

/**
 * Represents a university with a list of students and courses.
 */
 class University {
    private List<Student> students;
    private List<Course> courses;
    private LocalDate openingDate;

public University() {
        this.students = new ArrayList<>();
        this.courses = new ArrayList<>();
    }
    public University(LocalDate openingDate) {
        this.students = new ArrayList<>();
        this.courses = new ArrayList<>();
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

    public LocalDate getOpeningDate() {
        return openingDate;
    }

    public void setOpeningDate(LocalDate openingDate) {
        this.openingDate = openingDate;
    }

    /**
     * Adds a new course to the university if it does not already exist.
     * @param course The course to add.
     * @return true if the course is added successfully, false otherwise.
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
     * @param course The course to count students in.
     * @return A map with keys "part-time" and "full-time" and their respective counts.
     */
    public Map<String, Integer> countStudentsByTypeInCourse(Course course) {
        Map<String, Integer> countMap = new HashMap<>();
        countMap.put("part-time", 0);
        countMap.put("full-time", 0);
        for (Student student : course.getStudents()) {
            if (student.getType().equals("part-time")) {
                countMap.put("part-time", countMap.get("part-time") + 1);
            } else if (student.getType().equals("full-time")) {
                countMap.put("full-time", countMap.get("full-time") + 1);
            }
        }
        return countMap;
    }

    /**
     * Counts the total number of research-based and project-based courses.
     * @return A map with keys "research-based" and "project-based" and their respective counts.
     */
    public Map<String, Integer> countCoursesByType() {
        Map<String, Integer> countMap = new HashMap<>();
        countMap.put("research-based", 0);
        countMap.put("project-based", 0);
        for (Course course : courses) {
            if (course.getType().equals("research-based")) {
                countMap.put("research-based", countMap.get("research-based") + 1);
            } else if (course.getType().equals("project-based")) {
                countMap.put("project-based", countMap.get("project-based") + 1);
            }
        }
        return countMap;
    }
}
/*=== COMPILE LOG ===
2025-06-30 01:50:24
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
