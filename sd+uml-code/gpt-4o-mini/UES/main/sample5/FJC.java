import java.util.ArrayList;
import java.util.Date;
import java.util.List;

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
     * @return True if the course was added successfully, false if it already exists.
     */
    public boolean addCourse(Course course) {
        for (Course c : courses) {
            if (c.getName().equals(course.getName())) {
                return false; // Course already exists
            }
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
     * Counts the number of courses by type in the current semester.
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
     * Enrolls the student in a course if possible.
     * @param course The course to enroll in.
     * @param currentDate The current date for validation.
     * @return True if enrollment was successful, false otherwise.
     */
    public boolean enroll(Course course) {
        if (courses.size() >= 5 || courses.contains(course)) {
            return false; // Already enrolled in 5 courses or already enrolled in the course
        }
        courses.add(course);
        return true;
    }

    /**
     * Drops a course if within the allowed period.
     * @param course The course to drop.
     * @param currentDate The current date for validation.
     * @param openingDate The opening date of the semester.
     * @return True if the course was dropped, false otherwise.
     */
    public boolean drop(Course course, Date currentDate, Date openingDate) {
        long diff = currentDate.getTime() - openingDate.getTime();
        long daysBetween = diff / (1000 * 60 * 60 * 24);
        
        if (daysBetween <= 14 && courses.contains(course)) {
            courses.remove(course);
            return true; // Dropped successfully
        }
        return false; // Not within allowed drop period or not enrolled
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
 * Enum representing student types.
 */
enum StudentType {
    PART_TIME,
    FULL_TIME
}

/**
 * Enum representing course types.
 */
enum CourseType {
    RESEARCH_BASED,
    PROJECT_BASED
}

/**
 * A simple pair class to hold two values.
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
2025-06-30 16:54:36
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
