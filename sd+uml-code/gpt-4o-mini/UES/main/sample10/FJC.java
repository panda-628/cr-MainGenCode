import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Calendar;

/**
 * Represents a university that manages students and courses.
 */
class University {
    private List<Student> students;
    private List<Course> courses;
    private Date openingDate;

    public University(Date openingDate) {
        this.openingDate = openingDate;
        this.students = new ArrayList<>();
        this.courses = new ArrayList<>();
    }

    /**
     * Adds a new course to the university.
     * @param course The course to be added.
     * @return true if the course was added successfully, false if it already exists.
     */
    public boolean addCourse(Course course) {
        if (courses.contains(course)) {
            return false; // Course already exists
        }
        courses.add(course);
        return true;
    }

    /**
     * Counts the number of full-time and part-time students enrolled in a specific course.
     * @param course The course for which to count students.
     * @return A pair containing the count of full-time and part-time students.
     */
    public Pair<Integer, Integer> countStudentsByType(Course course) {
        if (!courses.contains(course)) {
            return new Pair<>(0, 0); // Course does not exist
        }

        int fullTimeCount = 0;
        int partTimeCount = 0;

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
     * Counts the current semester courses by type.
     * @return A pair containing the total number of research-based and project-based courses.
     */
    public Pair<Integer, Integer> countCoursesByType() {
        int researchCount = 0;
        int projectCount = 0;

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

    public List<Course> getCourses() {
        return courses;
    }

    public Date getOpeningDate() {
        return openingDate;
    }
}

/**
 * Represents a student enrolled in the university.
 */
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
     * Enrolls the student in a course if possible.
     * @param course The course to enroll in.
     * @param currentDate The current date to check against the opening date.
     * @return true if enrollment is successful, false otherwise.
     */
    public boolean enroll(Course course) {
        if (courses.size() >= 5 || !courseExists(course)) {
            return false; // Already enrolled in 5 courses or course is invalid
        }
        courses.add(course);
        return true;
    }

    /**
     * Drops a course if within the allowed time frame.
     * @param course The course to drop.
     * @param currentDate The current date to check against the opening date.
     * @return true if the drop is successful, false otherwise.
     */
    public boolean drop(Course course, Date currentDate) {
        if (!courses.contains(course) || !isWithinDropPeriod(currentDate)) {
            return false; // Course not enrolled or drop period expired
        }
        courses.remove(course);
        return true;
    }

    private boolean isWithinDropPeriod(Date currentDate) {
        Calendar cal = Calendar.getInstance();
        cal.setTime(openingDate);
        cal.add(Calendar.DAY_OF_MONTH, 14);
        return currentDate.before(cal.getTime());
    }

    private boolean courseExists(Course course) {
        return course != null; // Additional checks can be added based on requirements
    }

    // Getters and Setters
    public String getName() {
        return name;
    }

    public String getID() {
        return ID;
    }

    public StudentType getType() {
        return type;
    }

    public List<Course> getCourses() {
        return courses;
    }
}

/**
 * Represents a course offered by the university.
 */
class Course {
    private String name;
    private CourseType type;

    public Course(String name, CourseType type) {
        this.name = name;
        this.type = type;
    }

    // Getters and Setters
    public String getName() {
        return name;
    }

    public CourseType getType() {
        return type;
    }
}

/**
 * Enum representing types of students.
 */
enum StudentType {
    PART_TIME,
    FULL_TIME
}

/**
 * Enum representing types of courses.
 */
enum CourseType {
    RESEARCH_BASED,
    PROJECT_BASED
}

/**
 * A simple Pair class to return two values.
 * @param <A> The first value type.
 * @param <B> The second value type.
 */
class Pair<A, B> {
    private A first;
    private B second;

    public Pair(A first, B second) {
        this.first = first;
        this.second = second;
    }

    public A getFirst() {
        return first;
    }

    public B getSecond() {
        return second;
    }
}
/*=== COMPILE LOG ===
2025-06-30 16:35:31
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_140056_gpt-4o-mini\UES_sample10\src\FJC.java:136: 错误: 找不到符号
        cal.setTime(openingDate);
                    ^
  符号:   变量 openingDate
  位置: 类 Student
1 个错误
=== END COMPILE LOG ===*/
