import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Objects;
import java.util.Pair;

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
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Course course = (Course) o;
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

    public Student(String name, String ID, StudentType type, University university) {
        this.name = name;
        this.ID = ID;
        this.type = type;
        this.courses = new ArrayList<>();
        this.university = university;
    }

    /**
     * Enroll the student in a course.
     * The student can enroll if they have fewer than five courses, and the course is valid (exists in the University).
     * @param course The course to enroll in.
     * @return true if enrollment is successful, false otherwise.
     */
    public boolean enroll(Course course) {
        if (courses.size() >= 5) {
            return false;
        }
        if (!university.getCourses().contains(course)) {
            return false;
        }
        courses.add(course);
        return true;
    }

    /**
     * Drop a course by the student.
     * The student can drop the course if it's within the first two weeks after the semester opening date.
     * @param course The course to drop.
     * @param currentDate The current date to check against the opening date.
     * @return true if the course was dropped successfully, false otherwise.
     */
    public boolean drop(Course course, Date currentDate) {
        if (!courses.contains(course)) {
            return false;
        }
        long diff = currentDate.getTime() - university.getOpeningDate().getTime();
        if (diff > 14 * 24 * 60 * 60 * 1000) {
            return false;
        }
        courses.remove(course);
        return true;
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

    /**
     * Add a new course to the university if it doesn't already exist.
     * @param course The course to add.
     * @return true if the course was added successfully, false otherwise.
     */
    public boolean addCourse(Course course) {
        if (courses.contains(course)) {
            return false;
        }
        courses.add(course);
        return true;
    }

    /**
     * Count the number of full-time and part-time students enrolled in a specific course.
     * @param course The course to count students for.
     * @return A pair containing the count of full-time and part-time students.
     */
    public Pair<Integer, Integer> countStudentsByType(Course course) {
        if (!courses.contains(course)) {
            return new Pair<>(0, 0);
        }
        int fullTime = 0;
        int partTime = 0;
        for (Student student : students) {
            if (student.getCourses().contains(course)) {
                if (student.getType() == StudentType.FULL_TIME) {
                    fullTime++;
                } else {
                    partTime++;
                }
            }
        }
        return new Pair<>(fullTime, partTime);
    }

    /**
     * Count the number of research-based and project-based courses offered by the university.
     * @return A pair containing the count of research-based and project-based courses.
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

    public void addStudent(Student student) {
        students.add(student);
    }
}
/*=== COMPILE LOG ===
2025-06-28 18:17:09
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\UES_sample1\src\FJC.java:5: 错误: 找不到符号
import java.util.Pair;
                ^
  符号:   类 Pair
  位置: 程序包 java.util
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\UES_sample1\src\FJC.java:177: 错误: 找不到符号
    public Pair<Integer, Integer> countStudentsByType(Course course) {
           ^
  符号:   类 Pair
  位置: 类 University
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\UES_sample1\src\FJC.java:199: 错误: 找不到符号
    public Pair<Integer, Integer> countCoursesByType() {
           ^
  符号:   类 Pair
  位置: 类 University
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\UES_sample1\src\FJC.java:179: 错误: 找不到符号
            return new Pair<>(0, 0);
                       ^
  符号:   类 Pair
  位置: 类 University
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\UES_sample1\src\FJC.java:192: 错误: 找不到符号
        return new Pair<>(fullTime, partTime);
                   ^
  符号:   类 Pair
  位置: 类 University
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\UES_sample1\src\FJC.java:209: 错误: 找不到符号
        return new Pair<>(research, project);
                   ^
  符号:   类 Pair
  位置: 类 University
6 个错误
=== END COMPILE LOG ===*/
