import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.concurrent.TimeUnit;

/**
 * Represents a university that manages students and courses.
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
     * Adds a new course to the current semester if it does not already exist.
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
     * Counts full-time and part-time students enrolled in a given course.
     * @param course The course to check for enrolled students.
     * @return A Pair containing the count of full-time and part-time students.
     */
    public Pair<Integer, Integer> countStudentsByType(Course course) {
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
     * @return A Pair containing the counts of research-based and project-based courses.
     */
    public Pair<Integer, Integer> countCoursesByType() {
        int researchCount = 0;
        int projectCount = 0;

        for (Course course : courses) {
            if (course.getType() == CourseType.RESEARCH_BASED) {
                researchCount++;
            } else if (course.getType() == CourseType.PROJECT_BASED) {
                projectCount++;
            }
        }
        return new Pair<>(researchCount, projectCount);
    }
}

/**
 * Represents a student who can enroll in courses.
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
     * @param currentDate The current date for enrollment checking.
     * @return True if enrollment was successful, otherwise false.
     */
    public boolean enroll(Course course, Date currentDate) {
        if (courses.size() >= 5) {
            return false; // Already enrolled in maximum courses
        }
        courses.add(course);
        return true;
    }

    /**
     * Drops a course if within the allowed period.
     * @param course The course to drop.
     * @param currentDate The current date for checking the drop eligibility.
     * @return True if the course was dropped successfully, otherwise false.
     */
    public boolean drop(Course course, Date currentDate) {
        long diffInMillies = currentDate.getTime() - openingDate.getTime();
        long diff = TimeUnit.DAYS.convert(diffInMillies, TimeUnit.MILLISECONDS);
        if (diff <= 14 && courses.remove(course)) {
            return true; // Successfully dropped course within 14 days
        }
        return false; // Not eligible to drop course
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
}

/**
 * Represents a course offered at the university.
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
 * Enumeration representing the type of student.
 */
enum StudentType {
    PART_TIME,
    FULL_TIME
}

/**
 * Enumeration representing the type of course.
 */
enum CourseType {
    RESEARCH_BASED,
    PROJECT_BASED
}

/**
 * A simple Pair class to hold two values.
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
2025-06-30 16:35:27
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_140056_gpt-4o-mini\UES_sample6\src\FJC.java:112: 错误: 找不到符号
        long diffInMillies = currentDate.getTime() - openingDate.getTime();
                                                     ^
  符号:   变量 openingDate
  位置: 类 Student
1 个错误
=== END COMPILE LOG ===*/
