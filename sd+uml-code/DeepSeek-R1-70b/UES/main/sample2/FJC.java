import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

// Enum for StudentType
enum StudentType {
    PART_TIME,
    FULL_TIME
}

// Enum for CourseType
enum CourseType {
    RESEARCH_BASED,
    PROJECT_BASED
}

// Pair class to hold counts
class Pair {
    private final int fullTime;
    private final int partTime;

    public Pair(int fullTime, int partTime) {
        this.fullTime = fullTime;
        this.partTime = partTime;
    }

    public int getFullTime() {
        return fullTime;
    }

    public int getPartTime() {
        return partTime;
    }
}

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

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Course course = (Course) obj;
        return Objects.equals(name, course.name) && type == course.type;
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, type);
    }
}

class Student {
    private String name;
    private String ID;
    private StudentType type;
    private List<Course> courses;
    private University university;

    public Student(String name, String ID, StudentType type) {
        this.name = name;
        this.ID = ID;
        this.type = type;
        this.courses = new ArrayList<>();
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

    public void setCourses(List<Course> courses) {
        this.courses = courses;
    }

    public University getUniversity() {
        return university;
    }

    public void setUniversity(University university) {
        this.university = university;
    }

    /**
     * Enroll the student in a course if possible.
     * @param course the course to enroll in
     * @param currentDate the current date (not used in logic)
     * @return true if enrollment is successful, false otherwise
     */
    public boolean enroll(Course course, LocalDate currentDate) {
        if (this.courses.size() >= 5) {
            return false;
        }
        if (course == null) {
            return false;
        }
        if (!this.university.getCourses().contains(course)) {
            return false;
        }
        if (this.courses.contains(course)) {
            return false;
        }
        this.courses.add(course);
        return true;
    }

    /**
     * Drop a course if within the allowed period.
     * @param course the course to drop
     * @param currentDate the current date
     * @return true if drop is successful, false otherwise
     */
    public boolean drop(Course course, LocalDate currentDate) {
        if (!this.courses.contains(course)) {
            return false;
        }
        if (!this.university.isDropPeriod(currentDate)) {
            return false;
        }
        this.courses.remove(course);
        return true;
    }
}

class University {
    private List<Student> students;
    private List<Course> courses;
    private LocalDate openingDate;

    public University(LocalDate openingDate) {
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

    public LocalDate getOpeningDate() {
        return openingDate;
    }

    public void setOpeningDate(LocalDate openingDate) {
        this.openingDate = openingDate;
    }

    /**
     * Add a student to the university.
     * @param student the student to add
     */
    public void addStudent(Student student) {
        this.students.add(student);
        student.setUniversity(this);
    }

    /**
     * Add a course to the university if it doesn't already exist.
     * @param course the course to add
     * @return true if added successfully, false otherwise
     */
    public boolean addCourse(Course course) {
        if (this.courses.contains(course)) {
            return false;
        }
        this.courses.add(course);
        return true;
    }

    /**
     * Check if the current date is within the drop period.
     * @param currentDate the date to check
     * @return true if within the first two weeks, false otherwise
     */
    public boolean isDropPeriod(LocalDate currentDate) {
        long daysBetween = ChronoUnit.DAYS.between(this.openingDate, currentDate);
        return daysBetween <= 14;
    }

    /**
     * Count the number of full-time and part-time students enrolled in a course.
     * @param course the course to check
     * @return a Pair containing full-time and part-time counts
     */
    public Pair countStudentsByType(Course course) {
        int fullTime = 0;
        int partTime = 0;
        for (Student student : this.students) {
            if (student.getCourses().contains(course)) {
                if (student.getType() == StudentType.FULL_TIME) {
                    fullTime++;
                } else {
                    partTime++;
                }
            }
        }
        return new Pair(fullTime, partTime);
    }

    /**
     * Count the number of research-based and project-based courses.
     * @return a Pair containing research and project counts
     */
    public Pair countCoursesByType() {
        int research = 0;
        int project = 0;
        for (Course course : this.courses) {
            if (course.getType() == CourseType.RESEARCH_BASED) {
                research++;
            } else {
                project++;
            }
        }
        return new Pair(research, project);
    }
}
/*=== COMPILE LOG ===
2025-06-28 18:16:27
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\UES_sample2\src\FJC.java:66: 错误: 找不到符号
        return Objects.equals(name, course.name) && type == course.type;
               ^
  符号:   变量 Objects
  位置: 类 Course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\UES_sample2\src\FJC.java:71: 错误: 找不到符号
        return Objects.hash(name, type);
               ^
  符号:   变量 Objects
  位置: 类 Course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\UES_sample2\src\FJC.java:233: 错误: 程序包ChronoUnit不存在
        long daysBetween = ChronoUnit.DAYS.between(this.openingDate, currentDate);
                                     ^
3 个错误
=== END COMPILE LOG ===*/
