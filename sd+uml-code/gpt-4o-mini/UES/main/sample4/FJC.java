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
        this.students = new ArrayList<>();
        this.courses = new ArrayList<>();
        this.openingDate = openingDate;
    }

    /**
     * Adds a new course to the university if it does not already exist.
     * @param course the course to be added
     * @return true if the course is added successfully, false if it already exists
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
     * Counts the number of full-time and part-time students in a specified course.
     * @param course the course to check
     * @return a pair containing the counts of full-time and part-time students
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
     * Counts the total number of research-based and project-based courses.
     * @return a pair containing the counts of research-based and project-based courses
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

    // Getter and Setter methods for students, courses, and openingDate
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

    public Date getOpeningDate() {
        return openingDate;
    }

    public void setOpeningDate(Date openingDate) {
        this.openingDate = openingDate;
    }
}

/**
 * Represents a student enrolled in a university.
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
     * Enrolls the student in a course if they meet the criteria.
     * @param course the course to enroll in
     * @param currentDate the current date to check against the opening date
     * @return true if the enrollment is successful, false otherwise
     */
    public boolean enroll(Course course, Date currentDate) {
        if (courses.size() >= 5) {
            return false; // Already enrolled in 5 courses
        }
        courses.add(course);
        return true;
    }

    /**
     * Allows the student to drop a course within the first two weeks after the semester's opening date.
     * @param course the course to drop
     * @param currentDate the current date to check against the opening date
     * @return true if the drop is successful, false if the time limit has passed
     */
    public boolean drop(Course course, Date currentDate) {
        long diffInMillies = currentDate.getTime() - this.getUniversity().getOpeningDate().getTime();
        long diffInDays = diffInMillies / (1000 * 60 * 60 * 24);
        if (diffInDays <= 14 && courses.contains(course)) {
            courses.remove(course);
            return true; // Successfully dropped
        }
        return false; // Drop not allowed
    }

    // Getter and Setter methods for name, ID, type, and courses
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
 * Represents a course offered by the university.
 */
class Course {
    private String name;
    private CourseType type;

    public Course(String name, CourseType type) {
        this.name = name;
        this.type = type;
    }

    // Getter and Setter methods for name and type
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
 * Enumeration representing the types of students.
 */
enum StudentType {
    PART_TIME,
    FULL_TIME
}

/**
 * Enumeration representing the types of courses.
 */
enum CourseType {
    RESEARCH_BASED,
    PROJECT_BASED
}

/**
 * Simple Pair class to hold two related values.
 * @param <A> type of the first value
 * @param <B> type of the second value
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
2025-06-30 16:35:32
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_140056_gpt-4o-mini\UES_sample4\src\FJC.java:134: 错误: 找不到符号
        long diffInMillies = currentDate.getTime() - this.getUniversity().getOpeningDate().getTime();
                                                         ^
  符号: 方法 getUniversity()
1 个错误
=== END COMPILE LOG ===*/
