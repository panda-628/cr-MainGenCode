import java.util.ArrayList;
import java.util.Date;
import java.util.List;

 enum StudentType {
    FULL_TIME,
    PART_TIME
}

 enum CourseType {
    RESEARCH,
    PROJECT
}

class Course {
    private String id;
    private String name;
    private CourseType type;
    private List<Student> studentsEnrolled;

public Course() {
        this.studentsEnrolled = new ArrayList<>();
    }
    public Course(String id, String name, CourseType type) {
        this.id = id;
        this.name = name;
        this.type = type;
        this.studentsEnrolled = new ArrayList<>();
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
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

    public List<Student> getStudentsEnrolled() {
        return studentsEnrolled;
    }

    public void setStudentsEnrolled(List<Student> studentsEnrolled) {
        this.studentsEnrolled = studentsEnrolled;
    }

    public void addStudent(Student student) {
        studentsEnrolled.add(student);
    }

    public void removeStudent(Student student) {
        studentsEnrolled.remove(student);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Course course = (Course) o;
        return Objects.equals(id, course.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}

class Student {
    private String id;
    private String name;
    private StudentType type;
    private List<Course> enrolledCourses;

public Student() {
        this.enrolledCourses = new ArrayList<>();
    }
    public Student(String id, String name, StudentType type) {
        this.id = id;
        this.name = name;
        this.type = type;
        this.enrolledCourses = new ArrayList<>();
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public StudentType getType() {
        return type;
    }

    public void setType(StudentType type) {
        this.type = type;
    }

    public List<Course> getEnrolledCourses() {
        return enrolledCourses;
    }

    public void setEnrolledCourses(List<Course> enrolledCourses) {
        this.enrolledCourses = enrolledCourses;
    }

    public void enrollCourse(Course course) {
        enrolledCourses.add(course);
    }

    public void dropCourse(Course course) {
        enrolledCourses.remove(course);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Student student = (Student) o;
        return Objects.equals(id, student.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}

 class University {
    private List<Student> students;
    private List<Course> courses;
    private Date openingDate;

public University() {
        this.students = new ArrayList<>();
        this.courses = new ArrayList<>();
    }
    public University(Date openingDate) {
        this.openingDate = openingDate;
        this.students = new ArrayList<>();
        this.courses = new ArrayList<>();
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

    public Date getOpeningDate() {
        return openingDate;
    }

    public void setOpeningDate(Date openingDate) {
        this.openingDate = openingDate;
    }

    /**
     * Adds a student to the university if not already enrolled.
     * @param student The student to add.
     * @return true if added successfully, false otherwise.
     */
    public boolean addStudent(Student student) {
        if (students.contains(student)) {
            return false;
        }
        students.add(student);
        return true;
    }

    /**
     * Enrolls a student in a course if the student is eligible and the course is valid.
     * @param student The student to enroll.
     * @param course The course to enroll in.
     * @return true if enrollment is successful, false otherwise.
     */
    public boolean enrollStudentInCourse(Student student, Course course) {
        if (!students.contains(student)) {
            return false;
        }
        if (!courses.contains(course)) {
            return false;
        }
        if (course.getStudentsEnrolled().contains(student)) {
            return false;
        }
        if (student.getEnrolledCourses().size() >= 5) {
            return false;
        }
        student.enrollCourse(course);
        course.addStudent(student);
        return true;
    }

    /**
     * Allows a student to drop a course if within the allowed period.
     * @param student The student dropping the course.
     * @param course The course to drop.
     * @param dropDate The date the student is dropping the course.
     * @return true if the drop is successful, false otherwise.
     */
    public boolean dropCourse(Student student, Course course, Date dropDate) {
        if (!students.contains(student)) {
            return false;
        }
        if (!courses.contains(course)) {
            return false;
        }
        if (!course.getStudentsEnrolled().contains(student)) {
            return false;
        }
        long diff = dropDate.getTime() - openingDate.getTime();
        if (diff < 0 || diff > (14 * 24 * 60 * 60 * 1000)) {
            return false;
        }
        student.dropCourse(course);
        course.removeStudent(student);
        return true;
    }

    /**
     * Adds a new course to the university if it doesn't already exist.
     * @param course The course to add.
     * @return true if added successfully, false otherwise.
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
     * @param course The course to count students in.
     * @return An array where the first element is the count of full-time students,
     * and the second element is the count of part-time students.
     */
    public int[] countStudentsInCourse(Course course) {
        if (!courses.contains(course)) {
            return new int[]{0, 0};
        }
        int fullTime = 0;
        int partTime = 0;
        for (Student student : course.getStudentsEnrolled()) {
            if (student.getType() == StudentType.FULL_TIME) {
                fullTime++;
            } else {
                partTime++;
            }
        }
        return new int[]{fullTime, partTime};
    }

    /**
     * Counts the number of research-based and project-based courses in the current semester.
     * @return An array where the first element is the count of research-based courses,
     * and the second element is the count of project-based courses.
     */
    public int[] countCourseTypes() {
        int research = 0;
        int project = 0;
        for (Course c : courses) {
            if (c.getType() == CourseType.RESEARCH) {
                research++;
            } else {
                project++;
            }
        }
        return new int[]{research, project};
    }
}
/*=== COMPILE LOG ===
2025-06-29 22:17:40
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\UES_sample6\src\FJC.java:73: 错误: 找不到符号
        return Objects.equals(id, course.id);
               ^
  符号:   变量 Objects
  位置: 类 Course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\UES_sample6\src\FJC.java:78: 错误: 找不到符号
        return Objects.hash(id);
               ^
  符号:   变量 Objects
  位置: 类 Course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\UES_sample6\src\FJC.java:140: 错误: 找不到符号
        return Objects.equals(id, student.id);
               ^
  符号:   变量 Objects
  位置: 类 Student
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\UES_sample6\src\FJC.java:145: 错误: 找不到符号
        return Objects.hash(id);
               ^
  符号:   变量 Objects
  位置: 类 Student
4 个错误
=== END COMPILE LOG ===*/
