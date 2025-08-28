import java.util.*;
import java.text.SimpleDateFormat;
import java.util.Date;

/**
 * Represents a University that manages students and courses.
 */
 class University {
    private List<Student> students = new ArrayList<>();
    private List<Course> courses = new ArrayList<>();
    private Date openningDate;

    /**
     * Constructs a University with a specified opening date.
     * @param openningDate The opening date of the semester.
     */
    public University(Date openningDate) {
        this.openningDate = openningDate;
    }

    /**
     * Adds a new course to the university if it does not already exist.
     * @param course The course to be added.
     * @return True if the course was successfully added; false if it already exists.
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
     * Counts the total number of research-based and project-based courses in the current semester.
     * @return A pair containing the counts of research-based and project-based courses.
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
 * Represents a Student who can enroll in courses.
 */
 class Student {
    private String name;
    private String ID;
    private StudentType type;
    private List<Course> courses = new ArrayList<>();

    /**
     * Constructs a Student with a name, ID, and type.
     * @param name The name of the student.
     * @param ID The unique ID of the student.
     * @param type The type of the student (FULL_TIME or PART_TIME).
     */
    public Student(String name, String ID, StudentType type) {
        this.name = name;
        this.ID = ID;
        this.type = type;
    }

    /**
     * Enrolls a student in a course if they are registered in fewer than five courses and the course is valid.
     * @param course The course to enroll in.
     * @param currentDate The current date.
     * @return True if enrollment is successful; false otherwise.
     */
    public boolean enroll(Course course, Date currentDate) {
        if (courses.size() >= 5 || !course.isValidForEnrollment(currentDate)) {
            return false;
        }
        courses.add(course);
        course.addStudent(this);
        return true;
    }

    /**
     * Drops a course if the drop date is within the first two weeks after the semester opening date.
     * @param course The course to drop.
     * @param currentDate The current date.
     * @return True if the course is successfully dropped; false otherwise.
     */
    public boolean drop(Course course, Date currentDate) {
        if (!course.isValidForDrop(currentDate)) {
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

/**
 * Represents a Course that students can enroll in.
 */
 class Course {
    private String name;
    private CourseType type;
    private List<Student> students = new ArrayList<>();

    /**
     * Constructs a Course with a name and type.
     * @param name The name of the course.
     * @param type The type of the course (RESEARCH_BASED or PROJECT_BASED).
     */
    public Course(String name, CourseType type) {
        this.name = name;
        this.type = type;
    }

    /**
     * Checks if a course is valid for enrollment based on the current date.
     * @param currentDate The current date.
     * @return True if the course is valid for enrollment; false otherwise.
     */
    public boolean isValidForEnrollment(Date currentDate) {
        return true; // Assuming all courses are always valid for enrollment.
    }

    /**
     * Checks if a course can be dropped based on the current date.
     * @param currentDate The current date.
     * @return True if the course can be dropped; false otherwise.
     */
    public boolean isValidForDrop(Date currentDate) {
        long diff = currentDate.getTime() - University.getInstance().getOpenningDate().getTime();
        long days = diff / (1000 * 60 * 60 * 24);
        return days <= 14;
    }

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
 * Enum representing the type of a student.
 */
 enum StudentType {
    FULL_TIME,
    PART_TIME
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
2025-07-02 15:46:37
RESULT\RQ1\openai\Qwen2.5-72b-instruct(uml)\UES_sample13\src\FJC.java:216: 错误: 找不到符号
        long diff = currentDate.getTime() - University.getInstance().getOpenningDate().getTime();
                                                      ^
  符号:   方法 getInstance()
  位置: 类 University
1 个错误
=== END COMPILE LOG ===*/
