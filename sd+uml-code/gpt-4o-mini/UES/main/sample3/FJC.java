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
     * Adds a new course to the university if it does not already exist.
     * @param course The course to be added.
     * @return True if the course was added successfully, otherwise false.
     */
    public boolean addCourse(Course course) {
        for (Course existingCourse : courses) {
            if (existingCourse.getName().equals(course.getName())) {
                return false; // Course already exists
            }
        }
        courses.add(course);
        return true;
    }

    /**
     * Counts full-time and part-time students enrolled in a specific course.
     * @param course The course to count students for.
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
     * Counts the total number of research-based and project-based courses.
     * @return A pair containing the number of research-based and project-based courses.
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
}

/**
 * Represents a student in the university.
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
     * Enrolls the student in a course if they are eligible.
     * @param course The course to enroll in.
     * @param currentDate The current date.
     * @return True if enrollment is successful, otherwise false.
     */
    public boolean enroll(Course course, Date currentDate) {
        if (courses.size() >= 5 || !courseExists(course)) {
            return false; // Already enrolled in 5 courses or course is invalid
        }
        courses.add(course);
        return true;
    }

    /**
     * Drops a course if it's within the allowed time frame.
     * @param course The course to drop.
     * @param currentDate The current date.
     * @return True if the course was dropped successfully, otherwise false.
     */
    public boolean drop(Course course, Date currentDate) {
        if (!courses.contains(course)) {
            return false; // Not enrolled in this course
        }
        Calendar cal = Calendar.getInstance();
        cal.setTime(openingDate);
        cal.add(Calendar.DAY_OF_MONTH, 14);
        Date dropDeadline = cal.getTime();

        if (currentDate.before(dropDeadline)) {
            courses.remove(course);
            return true;
        }
        return false; // Drop period expired
    }

    // Helper methods to get properties
    public List<Course> getCourses() {
        return courses;
    }

    public StudentType getType() {
        return type;
    }

    private boolean courseExists(Course course) {
        return courses.contains(course);
    }
}

/**
 * Represents a course in the university.
 */
class Course {
    private String name;
    private CourseType type;

    public Course(String name, CourseType type) {
        this.name = name;
        this.type = type;
    }

    public String getName() {
        return name;
    }

    public CourseType getType() {
        return type;
    }
}

/**
 * Enum for student types.
 */
enum StudentType {
    PART_TIME,
    FULL_TIME
}

/**
 * Enum for course types.
 */
enum CourseType {
    RESEARCH_BASED,
    PROJECT_BASED
}

/**
 * Pair class to hold two values.
 */
class Pair<K, V> {
    private K key;
    private V value;

    public Pair(K key, V value) {
        this.key = key;
        this.value = value;
    }

    public K getKey() {
        return key;
    }

    public V getValue() {
        return value;
    }
}
/*=== COMPILE LOG ===
2025-06-30 16:35:26
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_140056_gpt-4o-mini\UES_sample3\src\FJC.java:117: 错误: 找不到符号
        cal.setTime(openingDate);
                    ^
  符号:   变量 openingDate
  位置: 类 Student
1 个错误
=== END COMPILE LOG ===*/
