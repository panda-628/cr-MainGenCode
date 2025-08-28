import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * The University class represents a university with students and courses.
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
     * Add a new course to the university if it does not already exist.
     * @param course The course to be added.
     * @return true if the course was added successfully, otherwise false.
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
     * Count full-time and part-time students in a specified course.
     * @param course The course for which to count students.
     * @return A pair containing the count of full-time and part-time students.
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
     * Count the current semester courses by type.
     * @return A pair containing the count of research-based and project-based courses.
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

    // Getters and setters for students and courses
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
 * Enumeration to define the type of students.
 */
enum StudentType {
    PART_TIME,
    FULL_TIME
}

/**
 * The Student class represents a student enrolled in the university.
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
     * Enroll a student in a course if they are eligible.
     * @param course The course to enroll in.
     * @param currentDate The current date for validation.
     * @return true if enrollment was successful, otherwise false.
     */
    public boolean enroll(Course course, Date currentDate) {
        if (courses.size() >= 5 || !isCourseValid(course)) {
            return false; // Already enrolled in max courses or invalid course
        }
        courses.add(course);
        return true;
    }

    /**
     * Drop a course if within the allowed period after the opening date.
     * @param course The course to be dropped.
     * @param currentDate The current date for validation.
     * @return true if the course was dropped successfully, otherwise false.
     */
    public boolean drop(Course course, Date currentDate) {
        long diffInMillies = currentDate.getTime() - getUniversityOpeningDate().getTime();
        long daysBetween = diffInMillies / (1000 * 60 * 60 * 24);
        
        if (daysBetween <= 14 && courses.contains(course)) {
            courses.remove(course);
            return true;
        }
        return false;
    }

    // Helper method to check if a course is valid (i.e., exists)
    private boolean isCourseValid(Course course) {
        return course != null; // This can be enhanced to check the actual university course list.
    }

    // Getters and setters
    public List<Course> getCourses() {
        return courses;
    }

    public void setCourses(List<Course> courses) {
        this.courses = courses;
    }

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

    public Date getUniversityOpeningDate() {
        // This is a placeholder method. In real implementation, 
        // you would connect to the University instance.
        return new Date(); // Replace with actual reference to University opening date
    }
}

/**
 * Enumeration to define the type of courses.
 */
enum CourseType {
    RESEARCH_BASED,
    PROJECT_BASED
}

/**
 * The Course class represents a course offered at the university.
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
 * A simple pair class to hold two related values.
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
2025-06-30 16:56:11
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
