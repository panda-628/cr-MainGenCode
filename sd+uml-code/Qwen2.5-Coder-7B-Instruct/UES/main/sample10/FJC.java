import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Represents a University with students and courses.
 */
 class University {
    private List<Student> students;
    private List<Course> courses;
    private Date openningDate;

    /**
     * Adds a new course to the university's course list.
     * @param course The course to add.
     * @return true if the course is added successfully; false if the course already exists.
     */
    public boolean addCourse(Course course) {
        return courses.add(course);
    }

    /**
     * Counts the number of full-time and part-time students in a given course.
     * @param course The course to count students for.
     * @return A pair with the count of full-time and part-time students.
     */
    public Map<StudentType, Integer> countStudentsByType(Course course) {
        Map<StudentType, Integer> countMap = new HashMap<>();
        countMap.put(StudentType.FULL_TIME, 0);
        countMap.put(StudentType.PART_TIME, 0);

        for (Student student : students) {
            if (student.getCourses().contains(course)) {
                countMap.put(student.getType(), countMap.get(student.getType()) + 1);
            }
        }

        return countMap;
    }

    /**
     * Counts the number of research-based and project-based courses.
     * @return A pair with the count of research-based and project-based courses.
     */
    public Map<CourseType, Integer> countCoursesByType() {
        Map<CourseType, Integer> countMap = new HashMap<>();
        countMap.put(CourseType.RESEARCH_BASED, 0);
        countMap.put(CourseType.PROJECT_BASED, 0);

        for (Course course : courses) {
            countMap.put(course.getType(), countMap.get(course.getType()) + 1);
        }

        return countMap;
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
 * Represents a student with a name, ID, type, and enrolled courses.
 */
 class Student {
    private String name;
    private String ID;
    private StudentType type;
    private List<Course> courses;

    /**
     * Enrolls the student in a course if possible.
     * @param course The course to enroll in.
     * @param currentDate The current date.
     * @return true if the student is enrolled successfully; false if the student is already enrolled in five courses or the course is invalid.
     */
    public boolean enroll(Course course, Date currentDate) {
        if (courses.size() < 5 && courses.stream().noneMatch(c -> c.equals(course))) {
            courses.add(course);
            return true;
        }
        return false;
    }

    /**
     * Drops a course by the student within the first two weeks after the openning date.
     * @param course The course to drop.
     * @param currentDate The current date.
     * @return true if the course is dropped successfully; false if the drop date is not within the allowed period.
     */
    public boolean drop(Course course, Date currentDate) {
        if (isWithinTwoWeeks(currentDate, openningDate)) {
            courses.remove(course);
            return true;
        }
        return false;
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

    private boolean isWithinTwoWeeks(Date currentDate, Date openningDate) {
        long diffInMillies = Math.abs(currentDate.getTime() - openningDate.getTime());
        long diffInDays = diffInMillies / (24 * 60 * 60 * 1000);
        return diffInDays <= 14;
    }
}

/**
 * Represents a course with a name and type.
 */
 enum CourseType {
    RESEARCH_BASED,
    PROJECT_BASED
}

 class Course {
    private String name;
    private CourseType type;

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

 enum StudentType {
    PART_TIME,
    FULL_TIME
}
/*=== COMPILE LOG ===
2025-06-28 22:17:33
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\UES_sample10\src\FJC.java:114: 错误: 找不到符号
        if (isWithinTwoWeeks(currentDate, openningDate)) {
                                          ^
  符号:   变量 openningDate
  位置: 类 Student
1 个错误
=== END COMPILE LOG ===*/
