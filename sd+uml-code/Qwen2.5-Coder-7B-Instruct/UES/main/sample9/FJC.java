import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * University represents an educational institution that admits students, manages courses, and tracks student enrollments.
 */
 class University {
    private List<Student> students;
    private List<Course> courses;
    private Date openningDate;

    /**
     * Constructs a University with an empty list of students, courses, and a specified openning date.
     * @param openningDate The opening date of the semester.
     */
    public University(Date openningDate) {
        this.students = new ArrayList<>();
        this.courses = new ArrayList<>();
        this.openningDate = openningDate;
    }

    /**
     * Adds a new course to the university's course list if it does not already exist.
     * @param course The course to add.
     * @return true if the course was added successfully, false otherwise.
     */
    public boolean addCourse(Course course) {
        if (!courses.contains(course)) {
            courses.add(course);
            return true;
        }
        return false;
    }

    /**
     * Counts the number of full-time and part-time students enrolled in a specific course.
     * @param course The course to count students for.
     * @return A pair where the first element is the count of full-time students and the second is the count of part-time students.
     */
    public Pair<Integer, Integer> countStudentsByType(Course course) {
        int fullTimeCount = 0;
        int partTimeCount = 0;
        for (Student student : students) {
            if (student.getCourses().contains(course)) {
                if (student.getType() == StudentType.FULL_TIME) {
                    fullTimeCount++;
                } else if (student.getType() == StudentType.PART_TIME) {
                    partTimeCount++;
                }
            }
        }
        return new Pair<>(fullTimeCount, partTimeCount);
    }

    /**
     * Counts the total number of research-based and project-based courses.
     * @return A pair where the first element is the count of research-based courses and the second is the count of project-based courses.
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

    /**
     * Getter for students.
     * @return List of students.
     */
    public List<Student> getStudents() {
        return students;
    }

    /**
     * Setter for students.
     * @param students List of students to set.
     */
    public void setStudents(List<Student> students) {
        this.students = students;
    }

    /**
     * Getter for courses.
     * @return List of courses.
     */
    public List<Course> getCourses() {
        return courses;
    }

    /**
     * Setter for courses.
     * @param courses List of courses to set.
     */
    public void setCourses(List<Course> courses) {
        this.courses = courses;
    }

    /**
     * Getter for openningDate.
     * @return The opening date of the semester.
     */
    public Date getOpenningDate() {
        return openningDate;
    }

    /**
     * Setter for openningDate.
     * @param openningDate The opening date of the semester to set.
     */
    public void setOpenningDate(Date openningDate) {
        this.openningDate = openningDate;
    }

    /**
     * A simple implementation of a pair class.
     */
    public static class Pair<T1, T2> {
        private T1 first;
        private T2 second;

        public Pair(T1 first, T2 second) {
            this.first = first;
            this.second = second;
        }

        public T1 getFirst() {
            return first;
        }

        public void setFirst(T1 first) {
            this.first = first;
        }

        public T2 getSecond() {
            return second;
        }

        public void setSecond(T2 second) {
            this.second = second;
        }
    }
}

/**
 * Student represents an individual student with an ID, name, type, and list of courses.
 */
class Student {
    private String name;
    private String ID;
    private StudentType type;
    private List<Course> courses;

    /**
     * Constructs a Student with the specified name, ID, type, and an empty list of courses.
     * @param name The name of the student.
     * @param ID The ID of the student.
     * @param type The type of the student (part-time or full-time).
     */
    public Student(String name, String ID, StudentType type) {
        this.name = name;
        this.ID = ID;
        this.type = type;
        this.courses = new ArrayList<>();
    }

    /**
     * Enrolls the student in a course if the student is not already enrolled in five courses and the course is valid.
     * @param course The course to enroll in.
     * @param currentDate The current date.
     * @return true if the student was enrolled successfully, false otherwise.
     */
    public boolean enroll(Course course, Date currentDate) {
        if (courses.size() < 5 && !courses.contains(course)) {
            courses.add(course);
            return true;
        }
        return false;
    }

    /**
     * Drops a course by the student if the drop date is within the first two weeks after the semester opening date.
     * @param course The course to drop.
     * @param currentDate The current date.
     * @return true if the course was dropped successfully, false otherwise.
     */
    public boolean drop(Course course, Date currentDate) {
        long timeDifference = currentDate.getTime() - University.openningDate.getTime();
        long numberOfDaysDifference = timeDifference / (1000 * 60 * 60 * 24);
        if (numberOfDaysDifference <= 14 && courses.contains(course)) {
            courses.remove(course);
            return true;
        }
        return false;
    }

    /**
     * Getter for name.
     * @return The name of the student.
     */
    public String getName() {
        return name;
    }

    /**
     * Setter for name.
     * @param name The name of the student to set.
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Getter for ID.
     * @return The ID of the student.
     */
    public String getID() {
        return ID;
    }

    /**
     * Setter for ID.
     * @param ID The ID of the student to set.
     */
    public void setID(String ID) {
        this.ID = ID;
    }

    /**
     * Getter for type.
     * @return The type of the student (part-time or full-time).
     */
    public StudentType getType() {
        return type;
    }

    /**
     * Setter for type.
     * @param type The type of the student to set.
     */
    public void setType(StudentType type) {
        this.type = type;
    }

    /**
     * Getter for courses.
     * @return List of courses.
     */
    public List<Course> getCourses() {
        return courses;
    }

    /**
     * Setter for courses.
     * @param courses List of courses to set.
     */
    public void setCourses(List<Course> courses) {
        this.courses = courses;
    }
}

/**
 * Course represents a course with a name and type.
 */
class Course {
    private String name;
    private CourseType type;

    /**
     * Constructs a Course with the specified name and type.
     * @param name The name of the course.
     * @param type The type of the course (research-based or project-based).
     */
    public Course(String name, CourseType type) {
        this.name = name;
        this.type = type;
    }

    /**
     * Getter for name.
     * @return The name of the course.
     */
    public String getName() {
        return name;
    }

    /**
     * Setter for name.
     * @param name The name of the course to set.
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Getter for type.
     * @return The type of the course (research-based or project-based).
     */
    public CourseType getType() {
        return type;
    }

    /**
     * Setter for type.
     * @param type The type of the course to set.
     */
    public void setType(CourseType type) {
        this.type = type;
    }
}

/**
 * StudentType represents the type of a student, either full-time or part-time.
 */
enum StudentType {
    FULL_TIME,
    PART_TIME
}

/**
 * CourseType represents the type of a course, either research-based or project-based.
 */
enum CourseType {
    RESEARCH_BASED,
    PROJECT_BASED
}
/*=== COMPILE LOG ===
2025-06-28 22:17:43
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\UES_sample9\src\FJC.java:194: 错误: openningDate 在 University 中是 private 访问控制
        long timeDifference = currentDate.getTime() - University.openningDate.getTime();
                                                                ^
1 个错误
=== END COMPILE LOG ===*/
