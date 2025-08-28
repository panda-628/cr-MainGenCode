import java.util.*;
import java.util.stream.Collectors;

/**
 * Represents the University entity.
 */
 class University {
    private List<Student> students = new ArrayList<>();
    private List<Course> courses = new ArrayList<>();
    private Date openningDate;

    /**
     * Adds a new course to the university's course list if it doesn't already exist.
     * @param course The course to be added.
     * @return true if the course was successfully added; false otherwise.
     */
    public boolean addCourse(Course course) {
        if (courses.stream().anyMatch(c -> c.getName().equals(course.getName()))) {
            return false; // Course already exists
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
            return new Pair<>(0, 0); // Course does not exist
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

    public Date getOpenningDate() {
        return openningDate;
    }

    public void setOpenningDate(Date openningDate) {
        this.openningDate = openningDate;
    }
}

/**
 * Represents a Student entity.
 */
 class Student {
    private String name;
    private String ID;
    private StudentType type;
    private List<Course> courses = new ArrayList<>();

    /**
     * Enrolls the student in a course if they are registered in fewer than five courses and the course is valid.
     * @param course The course to enroll in.
     * @param currentDate The current date.
     * @return true if the enrollment was successful; false otherwise.
     */
    public boolean enroll(Course course, Date currentDate) {
        if (courses.size() >= 5 || !course.isValid()) {
            return false; // Already enrolled in 5 courses or invalid course
        }
        courses.add(course);
        return true;
    }

    /**
     * Allows the student to drop a course within the first two weeks after the semester opening date.
     * @param course The course to drop.
     * @param currentDate The current date.
     * @return true if the drop was successful; false otherwise.
     */
    public boolean drop(Course course, Date currentDate) {
        long diffInMillis = Math.abs(currentDate.getTime() - getUniversity().getOpenningDate().getTime());
        long diffInDays = diffInMillis / (24 * 60 * 60 * 1000);
        if (diffInDays > 14 || !courses.contains(course)) {
            return false; // Outside the allowed period or not enrolled
        }
        courses.remove(course);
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

    private University getUniversity() {
        // Assuming a reference to the university is maintained externally
        return null;
    }
}

/**
 * Represents a Course entity.
 */
 class Course {
    private String name;
    private CourseType type;

    /**
     * Checks if the course is valid.
     * @return true if the course is valid; false otherwise.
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
}

/**
 * Represents a pair of values.
 */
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

/**
 * Enum representing the type of student.
 */
 enum StudentType {
    PART_TIME,
    FULL_TIME
}

/**
 * Enum representing the type of course.
 */
 enum CourseType {
    RESEARCH_BASED,
    PROJECT_BASED
}
/*=== COMPILE LOG ===
2025-07-02 15:46:47
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
