import java.util.*;

 class University {
    private List<Student> students = new ArrayList<>();
    private List<Course> courses = new ArrayList<>();
    private Date openningDate;

    /**
     * Adds a new course to the current semester if it does not already exist.
     * @param course The course to be added.
     * @return true if the course was successfully added; false if the course already exists.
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
     * @return A pair containing the count of full-time and part-time students.
     * @throws IllegalArgumentException if the course does not exist.
     */
    public Pair<Integer, Integer> countStudentsByType(Course course) {
        if (!courses.contains(course)) {
            throw new IllegalArgumentException("Course does not exist.");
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

    public Date getOpenningDate() {
        return openningDate;
    }

    public void setOpenningDate(Date openningDate) {
        this.openningDate = openningDate;
    }
}

 class Student {
    private String name;
    private String ID;
    private StudentType type;
    private List<Course> courses = new ArrayList<>();

    /**
     * Enrolls the student in a course if they are registered in fewer than five courses and the course is valid.
     * @param course The course to enroll in.
     * @param currentDate The current date.
     * @return true if enrollment is successful; false otherwise.
     */
    public boolean enroll(Course course, Date currentDate) {
        if (courses.size() >= 5 || !isValidCourse(course)) {
            return false;
        }
        courses.add(course);
        course.getStudents().add(this); // Maintain bidirectional relationship
        return true;
    }

    /**
     * Drops a course if the drop request is within two weeks of the semester's opening date.
     * @param course The course to drop.
     * @param currentDate The current date.
     * @return true if the drop is successful; false otherwise.
     */
    public boolean drop(Course course, Date currentDate) {
        if (!isWithinDropPeriod(currentDate) || !courses.contains(course)) {
            return false;
        }
        courses.remove(course);
        course.getStudents().remove(this); // Maintain bidirectional relationship
        return true;
    }

    /**
     * Checks if the course is valid (exists in the university's course list).
     * @param course The course to validate.
     * @return true if the course is valid; false otherwise.
     */
    private boolean isValidCourse(Course course) {
        University university = getUniversityInstance(); // Assume a singleton instance
        return university.getCourses().contains(course);
    }

    /**
     * Checks if the current date is within the allowed drop period (14 days after the opening date).
     * @param currentDate The current date.
     * @return true if within the drop period; false otherwise.
     */
    private boolean isWithinDropPeriod(Date currentDate) {
        University university = getUniversityInstance(); // Assume a singleton instance
        long diff = currentDate.getTime() - university.getOpenningDate().getTime();
        return diff >= 0 && diff <= 14 * 24 * 60 * 60 * 1000;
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

    private University getUniversityInstance() {
        // Assume a singleton instance of University is available
        return University.getInstance();
    }
}

 class Course {
    private String name;
    private CourseType type;
    private List<Student> students = new ArrayList<>();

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

// Utility class for returning pairs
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
2025-07-02 15:46:41
RESULT\RQ1\openai\Qwen2.5-72b-instruct(uml)\UES_sample14\src\FJC.java:179: 错误: 找不到符号
        return University.getInstance();
                         ^
  符号:   方法 getInstance()
  位置: 类 University
1 个错误
=== END COMPILE LOG ===*/
