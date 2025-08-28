import java.util.*;

 class AcademicProgram {
    private List<Course> courses;
    private List<Classroom> classrooms;

    public AcademicProgram() {
        this.courses = new ArrayList<>();
        this.classrooms = new ArrayList<>();
    }

    public void addCourse(Course course) {
        courses.add(course);
    }

    public void addClassroom(Classroom classroom) {
        classrooms.add(classroom);
    }

    public int calculateTotalClassroomCapacity() {
        return classrooms.stream().mapToInt(Classroom::getCapacity).sum();
    }

    public int getNumberOfStudentsInInstructorCourses(Instructor instructor) {
        return courses.stream()
                .filter(course -> course.getInstructors().contains(instructor))
                .flatMapToInt(course -> course.getEnrolledStudents().stream().mapToInt(s -> 1))
                .sum();
    }

    public double getAverageStudentGradeInCourse(Course course) {
        List<Double> grades = course.getEnrolledStudents().stream()
                .mapToDouble(student -> student.getGrades().getOrDefault(course, 0.0))
                .toList();
        return grades.stream().mapToDouble(Double::doubleValue).average().orElse(0.0);
    }

    public int getCoursesOnSpecificDay(String day) {
        return (int) courses.stream()
                .filter(course -> course.getCourseDays().contains(day))
                .count();
    }

    public int getRemainingQuotaInInstructorCourses(Instructor instructor) {
        return courses.stream()
                .filter(course -> course.getInstructors().contains(instructor))
                .mapToInt(Course::getQuota)
                .sum();
    }

    // Getters and Setters
    public List<Course> getCourses() {
        return courses;
    }

    public void setCourses(List<Course> courses) {
        this.courses = courses;
    }

    public List<Classroom> getClassrooms() {
        return classrooms;
    }

    public void setClassrooms(List<Classroom> classrooms) {
        this.classrooms = classrooms;
    }
}

 class Course {
    private String courseName;
    private String courseCode;
    private LocalTime startTime;
    private LocalTime endTime;
    private Classroom classroom;
    private List<Instructor> instructors;
    private List<Student> enrolledStudents;
    private int quota;
    private int weeklyCourseHours;
    private List<String> courseDays;
    private Map<Student, Double> grades;

public Course() {
        this.instructors = new ArrayList<>();
        this.enrolledStudents = new ArrayList<>();
        this.grades = new HashMap<>();
    }
    public Course(String courseName, String courseCode, LocalTime startTime, LocalTime endTime, Classroom classroom, int quota, int weeklyCourseHours, List<String> courseDays) {
        this.courseName = courseName;
        this.courseCode = courseCode;
        this.startTime = startTime;
        this.endTime = endTime;
        this.classroom = classroom;
        this.instructors = new ArrayList<>();
        this.enrolledStudents = new ArrayList<>();
        this.quota = quota;
        this.weeklyCourseHours = weeklyCourseHours;
        this.courseDays = courseDays;
        this.grades = new HashMap<>();
    }

    public void increaseCourseQuota(int quota) {
        this.quota += quota;
    }

    public void decreaseCourseQuota(int quota) {
        this.quota -= quota;
    }

    public void addStudent(Student student) {
        if (enrolledStudents.size() < quota) {
            enrolledStudents.add(student);
            student.enrollCourse(this);
        }
    }

    public void dropStudent(Student student) {
        enrolledStudents.remove(student);
        student.dropCourse(this);
    }

    public void recordGrade(Student student, double grade) {
        grades.put(student, grade);
    }

    public void addInstructor(Instructor instructor) {
        instructors.add(instructor);
    }

    public void removeInstructor(Instructor instructor) {
        instructors.remove(instructor);
    }

    public void setWeeklyCourseHours(int hours) {
        this.weeklyCourseHours = hours;
    }

    public void setCourseDays(List<String> days) {
        this.courseDays = days;
    }

    // Getters and Setters
    public String getCourseName() {
        return courseName;
    }

    public void setCourseName(String courseName) {
        this.courseName = courseName;
    }

    public String getCourseCode() {
        return courseCode;
    }

    public void setCourseCode(String courseCode) {
        this.courseCode = courseCode;
    }

    public LocalTime getStartTime() {
        return startTime;
    }

    public void setStartTime(LocalTime startTime) {
        this.startTime = startTime;
    }

    public LocalTime getEndTime() {
        return endTime;
    }

    public void setEndTime(LocalTime endTime) {
        this.endTime = endTime;
    }

    public Classroom getClassroom() {
        return classroom;
    }

    public void setClassroom(Classroom classroom) {
        this.classroom = classroom;
    }

    public List<Instructor> getInstructors() {
        return instructors;
    }

    public void setInstructors(List<Instructor> instructors) {
        this.instructors = instructors;
    }

    public List<Student> getEnrolledStudents() {
        return enrolledStudents;
    }

    public void setEnrolledStudents(List<Student> enrolledStudents) {
        this.enrolledStudents = enrolledStudents;
    }

    public int getQuota() {
        return quota;
    }

    public void setQuota(int quota) {
        this.quota = quota;
    }

    public int getWeeklyCourseHours() {
        return weeklyCourseHours;
    }

    public void setWeeklyCourseHours(int weeklyCourseHours) {
        this.weeklyCourseHours = weeklyCourseHours;
    }

    public List<String> getCourseDays() {
        return courseDays;
    }

    public void setCourseDays(List<String> courseDays) {
        this.courseDays = courseDays;
    }

    public Map<Student, Double> getGrades() {
        return grades;
    }

    public void setGrades(Map<Student, Double> grades) {
        this.grades = grades;
    }
}

 class Instructor {
    private String name;
    private String surname;
    private String title;
    private String specialty;
    private List<Course> courses;

public Instructor() {
        this.courses = new ArrayList<>();
    }
    public Instructor(String name, String surname, String title, String specialty) {
        this.name = name;
        this.surname = surname;
        this.title = title;
        this.specialty = specialty;
        this.courses = new ArrayList<>();
    }

    public void addCourse(Course course) {
        courses.add(course);
    }

    public void dropCourse(Course course) {
        courses.remove(course);
    }

    public void increaseCourseQuota(Course course, int quota) {
        course.increaseCourseQuota(quota);
    }

    public void decreaseCourseQuota(Course course, int quota) {
        course.decreaseCourseQuota(quota);
    }

    public void setWeeklyCourseHours(Course course, int hours) {
        course.setWeeklyCourseHours(hours);
    }

    public void setCourseDays(Course course, List<String> days) {
        course.setCourseDays(days);
    }

    // Getters and Setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSurname() {
        return surname;
    }

    public void setSurname(String surname) {
        this.surname = surname;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getSpecialty() {
        return specialty;
    }

    public void setSpecialty(String specialty) {
        this.specialty = specialty;
    }

    public List<Course> getInstructorCourses() {
        return courses;
    }

    public void setInstructorCourses(List<Course> courses) {
        this.courses = courses;
    }
}

 class Classroom {
    private int classroomId;
    private int capacity;
    private int floor;
    private String block;

public Classroom() {
    }
    public Classroom(int classroomId, int capacity, int floor, String block) {
        this.classroomId = classroomId;
        this.capacity = capacity;
        this.floor = floor;
        this.block = block;
    }

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    public int getFloor() {
        return floor;
    }

    public void setFloor(int floor) {
        this.floor = floor;
    }

    public String getBlock() {
        return block;
    }

    public void setBlock(String block) {
        this.block = block;
    }
}

 class Student {
    private String name;
    private String surname;
    private List<Course> enrolledCourses;
    private Map<Course, Double> grades;

public Student() {
        this.enrolledCourses = new ArrayList<>();
        this.grades = new HashMap<>();
    }
    public Student(String name, String surname) {
        this.name = name;
        this.surname = surname;
        this.enrolledCourses = new ArrayList<>();
        this.grades = new HashMap<>();
    }

    public void enrollCourse(Course course) {
        if (course.getEnrolledStudents().size() < course.getQuota()) {
            course.addStudent(this);
            enrolledCourses.add(course);
        }
    }

    public void dropCourse(Course course) {
        course.dropStudent(this);
        enrolledCourses.remove(course);
    }

    public void requestDocument(String document) {
        // Logic to request a document
    }

    public void conductSurvey(String survey) {
        // Logic to conduct a survey
    }

    // Getters and Setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSurname() {
        return surname;
    }

    public void setSurname(String surname) {
        this.surname = surname;
    }

    public List<Course> getEnrolledCourses() {
        return enrolledCourses;
    }

    public void setEnrolledCourses(List<Course> enrolledCourses) {
        this.enrolledCourses = enrolledCourses;
    }

    public Map<Course, Double> getGrades() {
        return grades;
    }

    public void setGrades(Map<Course, Double> grades) {
        this.grades = grades;
    }
}
/*=== COMPILE LOG ===
2025-06-30 01:24:35
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R6_AcademicProgram_sample9\src\FJC.java:72: 错误: 找不到符号
    private LocalTime startTime;
            ^
  符号:   类 LocalTime
  位置: 类 Course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R6_AcademicProgram_sample9\src\FJC.java:73: 错误: 找不到符号
    private LocalTime endTime;
            ^
  符号:   类 LocalTime
  位置: 类 Course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R6_AcademicProgram_sample9\src\FJC.java:82: 错误: 找不到符号
    public Course(String courseName, String courseCode, LocalTime startTime, LocalTime endTime, Classroom classroom, int quota, int weeklyCourseHours, List<String> courseDays) {
                                                        ^
  符号:   类 LocalTime
  位置: 类 Course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R6_AcademicProgram_sample9\src\FJC.java:82: 错误: 找不到符号
    public Course(String courseName, String courseCode, LocalTime startTime, LocalTime endTime, Classroom classroom, int quota, int weeklyCourseHours, List<String> courseDays) {
                                                                             ^
  符号:   类 LocalTime
  位置: 类 Course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R6_AcademicProgram_sample9\src\FJC.java:153: 错误: 找不到符号
    public LocalTime getStartTime() {
           ^
  符号:   类 LocalTime
  位置: 类 Course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R6_AcademicProgram_sample9\src\FJC.java:157: 错误: 找不到符号
    public void setStartTime(LocalTime startTime) {
                             ^
  符号:   类 LocalTime
  位置: 类 Course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R6_AcademicProgram_sample9\src\FJC.java:161: 错误: 找不到符号
    public LocalTime getEndTime() {
           ^
  符号:   类 LocalTime
  位置: 类 Course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R6_AcademicProgram_sample9\src\FJC.java:165: 错误: 找不到符号
    public void setEndTime(LocalTime endTime) {
                           ^
  符号:   类 LocalTime
  位置: 类 Course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R6_AcademicProgram_sample9\src\FJC.java:205: 错误: 已在类 Course中定义了方法 setWeeklyCourseHours(int)
    public void setWeeklyCourseHours(int weeklyCourseHours) {
                ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R6_AcademicProgram_sample9\src\FJC.java:213: 错误: 已在类 Course中定义了方法 setCourseDays(List<String>)
    public void setCourseDays(List<String> courseDays) {
                ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R6_AcademicProgram_sample9\src\FJC.java:34: 错误: 找不到符号
                .toList();
                ^
  符号:   方法 toList()
  位置: 接口 DoubleStream
11 个错误
=== END COMPILE LOG ===*/
