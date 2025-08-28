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

    public K getKey() { return key; }
    public V getValue() { return value; }
}

enum StudentType {
    PART_TIME,
    FULL_TIME
}

enum CourseType {
    RESEARCH_BASED,
    PROJECT_BASED
}

class Course {
    private String name;
    private CourseType type;
    private List<Student> students;

    public Course(String name, CourseType type) {
        this.name = name;
        this.type = type;
        this.students = new ArrayList<>();
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public CourseType getType() { return type; }
    public void setType(CourseType type) { this.type = type; }
    public List<Student> getStudents() { return students; }
    public void setStudents(List<Student> students) { this.students = students; }
    public void addStudent(Student student) { this.students.add(student); }
    public void removeStudent(Student student) { this.students.remove(student); }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Course other = (Course) obj;
        return Objects.equals(name, other.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name);
    }
}

class Student {
    private String name;
    private String ID;
    private StudentType type;
    private List<Course> courses;
    private University university;

    public Student(String name, String ID, StudentType type, University university) {
        this.name = name;
        this.ID = ID;
        this.type = type;
        this.courses = new ArrayList<>();
        this.university = university;
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getID() { return ID; }
    public void setID(String ID) { this.ID = ID; }
    public StudentType getType() { return type; }
    public void setType(StudentType type) { this.type = type; }
    public List<Course> getCourses() { return courses; }
    public void setCourses(List<Course> courses) { this.courses = courses; }
    public University getUniversity() { return university; }
    public void setUniversity(University university) { this.university = university; }

    /**
     * Enrolls the student in the specified course if possible.
     * The student can enroll if they have fewer than five courses, the course is valid,
     * and they are not already enrolled.
     * @param course the course to enroll in
     * @param currentDate the current date (not used in this method)
     * @return true if enrollment is successful, false otherwise
     */
    public boolean enroll(Course course, Date currentDate) {
        if (courses.contains(course)) {
            return false;
        }
        if (courses.size() >= 5) {
            return false;
        }
        if (!university.getCourses().contains(course)) {
            return false;
        }
        courses.add(course);
        course.addStudent(this);
        return true;
    }

    /**
     * Drops the specified course if the current date is within two weeks of the semester opening date.
     * @param course the course to drop
     * @param currentDate the current date to check against the opening date
     * @return true if the course was dropped successfully, false otherwise
     */
    public boolean drop(Course course, Date currentDate) {
        if (!courses.contains(course)) {
            return false;
        }
        long diff = currentDate.getTime() - university.getOpeningDate().getTime();
        double daysDiff = diff / (24 * 60 * 60 * 1000);
        if (daysDiff > 14) {
            return false;
        }
        courses.remove(course);
        course.removeStudent(this);
        return true;
    }

    public boolean isEnrolled(Course course) {
        return courses.contains(course);
    }
}

class University {
    private List<Student> students;
    private List<Course> courses;
    private Date openingDate;

    public University(Date openingDate) {
        this.students = new ArrayList<>();
        this.courses = new ArrayList<>();
        this.openingDate = openingDate;
    }

    public List<Student> getStudents() { return students; }
    public void setStudents(List<Student> students) { this.students = students; }
    public List<Course> getCourses() { return courses; }
    public void setCourses(List<Course> courses) { this.courses = courses; }
    public Date getOpeningDate() { return openingDate; }
    public void setOpeningDate(Date openingDate) { this.openingDate = openingDate; }

    /**
     * Adds a new course to the university if it does not already exist.
     * @param course the course to add
     * @return true if the course was added successfully, false otherwise
     */
    public boolean addCourse(Course course) {
        if (course == null) {
            return false;
        }
        for (Course existing : courses) {
            if (existing.getName().equals(course.getName())) {
                return false;
            }
        }
        courses.add(course);
        return true;
    }

    /**
     * Counts the number of full-time and part-time students enrolled in the specified course.
     * @param course the course to count students in
     * @return a Pair where the key is the number of full-time students and the value is the number of part-time students
     */
    public Pair<Integer, Integer> countStudentsByType(Course course) {
        if (course == null || !courses.contains(course)) {
            return new Pair<>(0, 0);
        }
        int fullTime = 0;
        int partTime = 0;
        for (Student student : course.getStudents()) {
            if (student.getType() == StudentType.FULL_TIME) {
                fullTime++;
            } else {
                partTime++;
            }
        }
        return new Pair<>(fullTime, partTime);
    }

    /**
     * Counts the number of research-based and project-based courses in the university.
     * @return a Pair where the key is the number of research-based courses and the value is the number of project-based courses
     */
    public Pair<Integer, Integer> countCoursesByType() {
        int research = 0;
        int project = 0;
        for (Course course : courses) {
            if (course.getType() == CourseType.RESEARCH_BASED) {
                research++;
            } else {
                project++;
            }
        }
        return new Pair<>(research, project);
    }

    public void addStudent(Student student) {
        this.students.add(student);
    }
}
/*=== COMPILE LOG ===
2025-06-28 18:17:31
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\UES_sample10\src\FJC.java:53: 错误: 找不到符号
        return Objects.equals(name, other.name);
               ^
  符号:   变量 Objects
  位置: 类 Course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\UES_sample10\src\FJC.java:58: 错误: 找不到符号
        return Objects.hash(name);
               ^
  符号:   变量 Objects
  位置: 类 Course
2 个错误
=== END COMPILE LOG ===*/
