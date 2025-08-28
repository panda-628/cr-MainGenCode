import java.util.ArrayList;
import java.util.Date;
import java.util.List;

// Define enums
enum StudentType {
    PART_TIME,
    FULL_TIME
}

enum CourseType {
    RESEARCH_BASED,
    PROJECT_BASED
}

// Helper classes for returning counts
class University {
    private List<Student> students;
    private List<Course> courses;
    private Date openningDate;

    public static class StudentTypeCount {
        private final int fullTime;
        private final int partTime;

        public StudentTypeCount(int fullTime, int partTime) {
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

    public static class CourseTypeCount {
        private final int research;
        private final int project;

        public CourseTypeCount(int research, int project) {
            this.research = research;
            this.project = project;
        }

        public int getResearch() {
            return research;
        }

        public int getProject() {
            return project;
        }
    }

    // Constructor
    public University() {
        this.students = new ArrayList<>();
        this.courses = new ArrayList<>();
    }

    // Getters and setters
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
     * Adds a new course to the university's current semester.
     * @param course the course to add
     * @return true if the course was added successfully, false if the course already exists
     */
    public boolean addCourse(Course course) {
        if (courses.contains(course)) {
            return false;
        }
        courses.add(course);
        return true;
    }

    /**
     * Counts the number of full-time and part-time students enrolled in the specified course.
     * @param course the course to count students for
     * @return A StudentTypeCount object containing the counts of full-time and part-time students
     */
    public StudentTypeCount countStudentsByType(Course course) {
        if (!courses.contains(course)) {
            return new StudentTypeCount(0, 0);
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
        return new StudentTypeCount(fullTime, partTime);
    }

    /**
     * Counts the number of research-based and project-based courses in the current semester.
     * @return A CourseTypeCount object containing the counts of research-based and project-based courses
     */
    public CourseTypeCount countCoursesByType() {
        int research = 0;
        int project = 0;
        for (Course course : courses) {
            if (course.getType() == CourseType.RESEARCH_BASED) {
                research++;
            } else {
                project++;
            }
        }
        return new CourseTypeCount(research, project);
    }

    // Add a student to the university
    public void addStudent(Student student) {
        students.add(student);
        student.setUniversity(this);
    }
}

class Course {
    private String name;
    private CourseType type;

    public Course(String name, CourseType type) {
        this.name = name;
        this.type = type;
    }

    // Getters and setters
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

    // Getters and setters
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
     * Enrolls the student in the specified course if possible.
     * @param course the course to enroll in
     * @param currentDate the current date
     * @return true if enrollment was successful, false if the student is already enrolled in five courses or the course is invalid
     */
    public boolean enroll(Course course, Date currentDate) {
        if (courses.size() >= 5) {
            return false;
        }
        if (!university.getCourses().contains(course)) {
            return false;
        }
        if (courses.contains(course)) {
            return false;
        }
        courses.add(course);
        return true;
    }

    /**
     * Drops the specified course if within the allowed period.
     * @param course the course to drop
     * @param currentDate the current date
     * @return true if the course was dropped successfully, false if the drop date is outside the allowed period or the student is not enrolled in the course
     */
    public boolean drop(Course course, Date currentDate) {
        if (!courses.contains(course)) {
            return false;
        }
        Date openingDate = university.getOpenningDate();
        long diff = currentDate.getTime() - openingDate.getTime();
        if (diff < 0) {
            return false;
        }
        long twoWeeks = 14 * 24 * 60 * 60 * 1000;
        if (diff > twoWeeks) {
            return false;
        }
        courses.remove(course);
        return true;
    }
}
/*=== COMPILE LOG ===
2025-06-28 18:18:28
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\UES_sample6\src\FJC.java:180: 错误: 找不到符号
        return Objects.equals(name, course.name) && type == course.type;
               ^
  符号:   变量 Objects
  位置: 类 Course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\UES_sample6\src\FJC.java:185: 错误: 找不到符号
        return Objects.hash(name, type);
               ^
  符号:   变量 Objects
  位置: 类 Course
2 个错误
=== END COMPILE LOG ===*/
