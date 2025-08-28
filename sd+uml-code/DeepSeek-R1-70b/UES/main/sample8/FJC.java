import java.util.ArrayList;
import java.util.Date;
import java.util.List;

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

enum StudentType {
    PART_TIME,
    FULL_TIME
}

class Course {
    private String name;
    private CourseType type;
    private List<Student> enrolledStudents;

    public Course(String name, CourseType type) {
        this.name = name;
        this.type = type;
        this.enrolledStudents = new ArrayList<>();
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

    public List<Student> getEnrolledStudents() {
        return enrolledStudents;
    }

    public void setEnrolledStudents(List<Student> enrolledStudents) {
        this.enrolledStudents = enrolledStudents;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Course course = (Course) obj;
        return Objects.equals(name, course.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name);
    }
}

enum CourseType {
    RESEARCH_BASED,
    PROJECT_BASED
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
     * Enrolls the student in a course if the student is eligible.
     * @param course the course to enroll in
     * @param currentDate the current date to check against the university's opening date
     * @return true if enrollment is successful, false otherwise
     */
    public boolean enroll(Course course, Date currentDate) {
        if (this.courses.size() >= 5) {
            return false;
        }

        boolean courseExists = false;
        for (Course c : university.getCourses()) {
            if (c.equals(course)) {
                courseExists = true;
                break;
            }
        }
        if (!courseExists) {
            return false;
        }

        this.courses.add(course);
        course.getEnrolledStudents().add(this);
        return true;
    }

    /**
     * Drops a course if within the allowed period.
     * @param course the course to drop
     * @param currentDate the current date
     * @return true if the drop is successful, false otherwise
     */
    public boolean drop(Course course, Date currentDate) {
        if (!this.courses.contains(course)) {
            return false;
        }

        long diff = currentDate.getTime() - university.getOpeningDate().getTime();
        long twoWeeks = 14 * 24 * 60 * 60 * 1000;

        if (diff > twoWeeks) {
            return false;
        }

        this.courses.remove(course);
        course.getEnrolledStudents().remove(this);
        return true;
    }
}

class University {
    private List<Student> students;
    private List<Course> courses;
    private Date openingDate;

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
     * Adds a new course to the university if it doesn't already exist.
     * @param course the course to add
     * @return true if successful, false otherwise
     */
    public boolean addCourse(Course course) {
        for (Course c : this.courses) {
            if (c.equals(course)) {
                return false;
            }
        }
        this.courses.add(course);
        return true;
    }

    /**
     * Counts the number of full-time and part-time students in a given course.
     * @param course the course to count students in
     * @return a Pair with full-time count as key and part-time as value
     */
    public Pair<Integer, Integer> countStudentsByType(Course course) {
        boolean courseExists = false;
        for (Course c : this.courses) {
            if (c.equals(course)) {
                courseExists = true;
                break;
            }
        }
        if (!courseExists) {
            return new Pair<>(0, 0);
        }

        int fullTime = 0;
        int partTime = 0;
        for (Student student : course.getEnrolledStudents()) {
            if (student.getType() == StudentType.FULL_TIME) {
                fullTime++;
            } else {
                partTime++;
            }
        }
        return new Pair<>(fullTime, partTime);
    }

    /**
     * Counts the number of research-based and project-based courses.
     * @return a Pair with research-based count as key and project-based as value
     */
    public Pair<Integer, Integer> countCoursesByType() {
        int research = 0;
        int project = 0;
        for (Course course : this.courses) {
            if (course.getType() == CourseType.RESEARCH_BASED) {
                research++;
            } else {
                project++;
            }
        }
        return new Pair<>(research, project);
    }

    public boolean addStudent(Student student) {
        for (Student s : this.students) {
            if (s.getID().equals(student.getID())) {
                return false;
            }
        }
        this.students.add(student);
        student.setUniversity(this);
        return true;
    }
}
/*=== COMPILE LOG ===
2025-06-28 18:16:20
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\UES_sample8\src\FJC.java:68: 错误: 找不到符号
        return Objects.equals(name, course.name);
               ^
  符号:   变量 Objects
  位置: 类 Course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\UES_sample8\src\FJC.java:73: 错误: 找不到符号
        return Objects.hash(name);
               ^
  符号:   变量 Objects
  位置: 类 Course
2 个错误
=== END COMPILE LOG ===*/
