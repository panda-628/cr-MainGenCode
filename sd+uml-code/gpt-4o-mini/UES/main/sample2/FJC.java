import java.util.ArrayList;
import java.util.Date;
import java.util.List;

// Enumeration for student types
enum StudentType {
    PART_TIME,
    FULL_TIME
}

// Enumeration for course types
enum CourseType {
    RESEARCH_BASED,
    PROJECT_BASED
}

// Course class representing a course in the university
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

// Student class representing a student in the university
class Student {
    private String name;
    private String ID;
    private StudentType type;
    private List<Course> courses = new ArrayList<>();

    public Student(String name, String ID, StudentType type) {
        this.name = name;
        this.ID = ID;
        this.type = type;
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

    public List<Course> getCourses() {
        return courses;
    }

    /**
     * Enrolls a student in a course if the student is not already enrolled in five courses.
     * @param course The course to enroll in.
     * @param currentDate The current date to check against the opening date.
     * @return True if enrollment is successful, false otherwise.
     */
    public boolean enroll(Course course) {
        if (courses.size() < 5 && !courses.contains(course)) {
            courses.add(course);
            return true;
        }
        return false;
    }

    /**
     * Drops a course within the first two weeks of the opening date.
     * @param course The course to drop.
     * @param currentDate The current date to check against the opening date.
     * @return True if the drop is successful, false otherwise.
     */
    public boolean drop(Course course, Date openingDate, Date currentDate) {
        long diffInMillies = currentDate.getTime() - openingDate.getTime();
        long daysBetween = diffInMillies / (1000 * 60 * 60 * 24);
        
        if (daysBetween <= 14 && courses.remove(course)) {
            return true;
        }
        return false;
    }
}

// University class managing students and courses
class University {
    private List<Student> students = new ArrayList<>();
    private List<Course> courses = new ArrayList<>();
    private Date openingDate;

    public University(Date openingDate) {
        this.openingDate = openingDate;
    }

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

    /**
     * Adds a new course to the university if it does not already exist.
     * @param course The course to add.
     * @return True if the course is added successfully, false if it exists.
     */
    public boolean addCourse(Course course) {
        if (!courses.contains(course)) {
            courses.add(course);
            return true;
        }
        return false;
    }

    /**
     * Counts the number of full-time and part-time students enrolled in a course.
     * @param course The course to check.
     * @return An array where the first element is the count of full-time students and the second is the count of part-time students.
     */
    public int[] countStudentsByType(Course course) {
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
        return new int[]{fullTimeCount, partTimeCount};
    }

    /**
     * Counts the total number of research-based and project-based courses.
     * @return An array where the first element is the count of research-based courses and the second is the count of project-based courses.
     */
    public int[] countCoursesByType() {
        int researchCount = 0;
        int projectCount = 0;

        for (Course course : courses) {
            if (course.getType() == CourseType.RESEARCH_BASED) {
                researchCount++;
            } else {
                projectCount++;
            }
        }
        return new int[]{researchCount, projectCount};
    }
}
/*=== COMPILE LOG ===
2025-06-30 16:58:19
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
