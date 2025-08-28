import java.util.ArrayList;
import java.util.Date;
import java.util.List;

class University {
    private List<Student> students;
    private List<Course> courses;
    private Date openningDate;

    public University() {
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

    public Date getOpenningDate() {
        return openningDate;
    }

    public void setOpenningDate(Date openningDate) {
        this.openningDate = openningDate;
    }

    /**
     * Add a new course to the university if it doesn't already exist.
     * @param course The course to add.
     * @return True if the course was added successfully, false otherwise.
     */
    public boolean addCourse(Course course) {
        if (courses.contains(course)) {
            return false;
        }
        course.setUniversity(this);
        courses.add(course);
        return true;
    }

    /**
     * Count the number of full-time and part-time students enrolled in a specific course.
     * @param course The course to count students in.
     * @return A pair containing the count of full-time and part-time students.
     */
    public Pair<Integer, Integer> countStudentsByType(Course course) {
        if (!courses.contains(course)) {
            return new Pair<>(0, 0);
        }
        int fullTimeCount = 0;
        int partTimeCount = 0;
        for (Student student : course.getStudents()) {
            if (student.getType() == StudentType.FULL_TIME) {
                fullTimeCount++;
            } else {
                partTimeCount++;
            }
        }
        return new Pair<>(fullTimeCount, partTimeCount);
    }

    /**
     * Count the number of research-based and project-based courses offered by the university.
     * @return A pair containing the count of research-based and project-based courses.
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

    public static class Pair<A, B> {
        public A first;
        public B second;

        public Pair(A first, B second) {
            this.first = first;
            this.second = second;
        }
    }
}

enum StudentType {
    PART_TIME,
    FULL_TIME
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
     * @param course The course to enroll in.
     * @param currentDate The current date.
     * @return True if enrollment is successful, false otherwise.
     */
    public boolean enroll(Course course, Date currentDate) {
        if (this.courses.size() >= 5) {
            return false;
        }
        if (course.getUniversity() != this.university) {
            return false;
        }
        if (this.courses.contains(course)) {
            return false;
        }
        this.courses.add(course);
        course.getStudents().add(this);
        return true;
    }

    /**
     * Drop a course if within the allowed period.
     * @param course The course to drop.
     * @param currentDate The current date.
     * @return True if the drop is successful, false otherwise.
     */
    public boolean drop(Course course, Date currentDate) {
        long timeDiff = currentDate.getTime() - this.university.getOpenningDate().getTime();
        int daysDiff = (int) (timeDiff / (1000 * 60 * 60 * 24));
        if (daysDiff < 0 || daysDiff > 14) {
            return false;
        }
        if (this.courses.remove(course)) {
            course.getStudents().remove(this);
            return true;
        }
        return false;
    }
}

enum CourseType {
    RESEARCH_BASED,
    PROJECT_BASED
}

class Course {
    private String name;
    private CourseType type;
    private List<Student> students;
    private University university;

    public Course(String name, CourseType type) {
        this.name = name;
        this.type = type;
        this.students = new ArrayList<>();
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

    public List<Student> getStudents() {
        return students;
    }

    public void setStudents(List<Student> students) {
        this.students = students;
    }

    public University getUniversity() {
        return university;
    }

    public void setUniversity(University university) {
        this.university = university;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Course)) return false;
        Course course = (Course) o;
        return Objects.equals(name, course.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name);
    }
}
/*=== COMPILE LOG ===
2025-06-28 18:17:26
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\UES_sample4\src\FJC.java:256: 错误: 找不到符号
        return Objects.equals(name, course.name);
               ^
  符号:   变量 Objects
  位置: 类 Course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\UES_sample4\src\FJC.java:261: 错误: 找不到符号
        return Objects.hash(name);
               ^
  符号:   变量 Objects
  位置: 类 Course
2 个错误
=== END COMPILE LOG ===*/
