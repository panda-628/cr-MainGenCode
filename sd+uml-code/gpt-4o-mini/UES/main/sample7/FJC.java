import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * Represents a University that manages students and courses.
 */
class University {
    private List<Student> students;
    private List<Course> courses;
    private Date openingDate;

    public University(Date openingDate) {
        this.students = new ArrayList<>();
        this.courses = new ArrayList<>();
        this.openingDate = openingDate;
    }

    /**
     * Adds a new course to the university if it does not already exist.
     * @param course The course to be added.
     * @return true if the course was added successfully; false if it already exists.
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
     * @param course The course for which to count students.
     * @return A pair representing the count of full-time and part-time students.
     */
    public Pair<Integer, Integer> countStudentsByType(Course course) {
        if (!courses.contains(course)) {
            return new Pair<>(0, 0);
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
     * Counts the current semester courses by type (research-based and project-based).
     * @return A pair representing the total number of research-based and project-based courses.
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

    // Getters and Setters for students and courses can be added if necessary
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
     * Enrolls the student in a course if they are not already enrolled in five courses.
     * @param course The course to enroll in.
     * @param currentDate The current date to check against the opening date.
     * @return true if the enrollment was successful; false otherwise.
     */
    public boolean enroll(Course course, Date currentDate) {
        if (courses.size() >= 5 || !course.isValid()) {
            return false;
        }
        courses.add(course);
        return true;
    }

    /**
     * Drops a course if done within the first two weeks of the semester.
     * @param course The course to drop.
     * @param currentDate The current date to check against the opening date.
     * @return true if the drop was successful; false otherwise.
     */
    public boolean drop(Course course, Date currentDate) {
        if (!courses.contains(course)) {
            return false;
        }
        long differenceInMillis = currentDate.getTime() - openingDate.getTime();
        long differenceInDays = differenceInMillis / (1000 * 60 * 60 * 24);
        if (differenceInDays > 14) {
            return false;
        }
        courses.remove(course);
        return true;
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

    // Getters
    public String getName() {
        return name;
    }

    public CourseType getType() {
        return type;
    }

    public boolean isValid() {
        // Assume a course is valid if it has a name and a type
        return name != null && !name.isEmpty() && type != null;
    }
}

/**
 * Represents a pair of integers.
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

/**
 * Enumeration for student types.
 */
enum StudentType {
    PART_TIME,
    FULL_TIME
}

/**
 * Enumeration for course types.
 */
enum CourseType {
    RESEARCH_BASED,
    PROJECT_BASED
}
/*=== COMPILE LOG ===
2025-06-30 16:35:29
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_140056_gpt-4o-mini\UES_sample7\src\FJC.java:115: 错误: 找不到符号
        long differenceInMillis = currentDate.getTime() - openingDate.getTime();
                                                          ^
  符号:   变量 openingDate
  位置: 类 Student
1 个错误
=== END COMPILE LOG ===*/
