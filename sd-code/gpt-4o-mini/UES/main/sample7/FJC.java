import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Represents a student in the university.
 */
class Student {
    private String name;
    private String id;
    private boolean isFullTime;
    private List<Course> courses;

public Student() {
        this.courses = new ArrayList<>();
    }
    public Student(String name, String id, boolean isFullTime) {
        this.name = name;
        this.id = id;
        this.isFullTime = isFullTime;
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

    public boolean isFullTime() {
        return isFullTime;
    }

    public void setFullTime(boolean fullTime) {
        isFullTime = fullTime;
    }

    public List<Course> getCourses() {
        return courses;
    }

    /**
     * Enroll a student in a course.
     * @param course The course to enroll the student in.
     * @return true if enrollment is successful, false otherwise.
     */
    public boolean enrollInCourse(Course course) {
        if (courses.size() < 5 && course != null && !courses.contains(course)) {
            courses.add(course);
            course.addStudent(this);
            return true;
        }
        return false;
    }

    /**
     * Drop a course within the allowed period.
     * @param course The course to drop.
     * @param dropDate The date the course is dropped.
     * @param openingDate The opening date of the semester.
     * @return true if the course is dropped successfully, false otherwise.
     */
    public boolean dropCourse(Course course, LocalDate dropDate, LocalDate openingDate) {
        if (courses.contains(course) && dropDate.isBefore(openingDate.plusDays(14))) {
            courses.remove(course);
            course.removeStudent(this);
            return true;
        }
        return false;
    }
}

/**
 * Represents a course in the university.
 */
class Course {
    private String courseName;
    private String courseType; // "research-based" or "project-based"
    private List<Student> students;

public Course() {
        this.students = new ArrayList<>();
    }
    public Course(String courseName, String courseType) {
        this.courseName = courseName;
        this.courseType = courseType;
        this.students = new ArrayList<>();
    }

    public String getCourseName() {
        return courseName;
    }

    public void setCourseName(String courseName) {
        this.courseName = courseName;
    }

    public String getCourseType() {
        return courseType;
    }

    public void setCourseType(String courseType) {
        this.courseType = courseType;
    }

    public List<Student> getStudents() {
        return students;
    }

    /**
     * Add a student to the course.
     * @param student The student to add.
     */
    public void addStudent(Student student) {
        if (!students.contains(student)) {
            students.add(student);
        }
    }

    /**
     * Remove a student from the course.
     * @param student The student to remove.
     */
    public void removeStudent(Student student) {
        students.remove(student);
    }
}

/**
 * Represents the university that manages students and courses.
 */
class University {
    private LocalDate openingDate;
    private List<Course> courses;

public University() {
        this.courses = new ArrayList<>();
    }
    public University(LocalDate openingDate) {
        this.openingDate = openingDate;
        this.courses = new ArrayList<>();
    }

    public LocalDate getOpeningDate() {
        return openingDate;
    }

    public void setOpeningDate(LocalDate openingDate) {
        this.openingDate = openingDate;
    }

    public List<Course> getCourses() {
        return courses;
    }

    /**
     * Add a new course if it doesn't already exist.
     * @param newCourse The course to add.
     * @return true if the course is added successfully, false otherwise.
     */
    public boolean addCourse(Course newCourse) {
        for (Course course : courses) {
            if (course.getCourseName().equals(newCourse.getCourseName())) {
                return false; // Course already exists
            }
        }
        courses.add(newCourse);
        return true;
    }

    /**
     * Count full-time and part-time students in a specific course.
     * @param course The course to count students in.
     * @return A map containing counts of full-time and part-time students.
     */
    public Map<String, Integer> countStudentsInCourse(Course course) {
        if (!courses.contains(course)) {
            return Map.of("fullTimeCount", 0, "partTimeCount", 0);
        }
        
        int fullTimeCount = 0;
        int partTimeCount = 0;

        for (Student student : course.getStudents()) {
            if (student.isFullTime()) {
                fullTimeCount++;
            } else {
                partTimeCount++;
            }
        }

        Map<String, Integer> counts = new HashMap<>();
        counts.put("fullTimeCount", fullTimeCount);
        counts.put("partTimeCount", partTimeCount);
        return counts;
    }

    /**
     * Count courses by type in the current semester.
     * @return A map containing counts of research-based and project-based courses.
     */
    public Map<String, Integer> countCoursesByType() {
        int researchCount = 0;
        int projectCount = 0;

        for (Course course : courses) {
            if ("research-based".equals(course.getCourseType())) {
                researchCount++;
            } else if ("project-based".equals(course.getCourseType())) {
                projectCount++;
            }
        }

        Map<String, Integer> counts = new HashMap<>();
        counts.put("researchCount", researchCount);
        counts.put("projectCount", projectCount);
        return counts;
    }
}
/*=== COMPILE LOG ===
2025-06-30 11:44:41
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
