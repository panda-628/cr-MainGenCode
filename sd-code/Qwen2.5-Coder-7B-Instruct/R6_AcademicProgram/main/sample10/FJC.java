import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Represents an Academic Program in the Software Engineering Department.
 */
 class AcademicProgram {
    private List<Course> courses;

    public AcademicProgram() {
        this.courses = new ArrayList<>();
    }

    public List<Course> getCourses() {
        return courses;
    }

    public void setCourses(List<Course> courses) {
        this.courses = courses;
    }

    public void addCourse(Course course) {
        courses.add(course);
        course.setAcademicProgram(this);
    }

    public void removeCourse(Course course) {
        courses.remove(course);
        course.setAcademicProgram(null);
    }

    /**
     * Calculates the total capacity of all classrooms used in the Academic Program.
     * @return Total classroom capacity.
     */
    public int getTotalClassroomCapacity() {
        return courses.stream()
                .flatMap(course -> course.getClassrooms().stream())
                .mapToInt(Classroom::getCapacity)
                .sum();
    }
}

/**
 * Represents a Course in the Academic Program.
 */
 class Course {
    private String name;
    private String code;
    private int startTime;
    private int endTime;
    private List<String> days;
    private List<Classroom> classrooms;
    private List<Instructor> instructors;
    private AcademicProgram academicProgram;
    private Map<Student, Integer> studentGrades;

public Course() {
        this.classrooms = new ArrayList<>();
        this.instructors = new ArrayList<>();
        this.studentGrades = new HashMap<>();
    }
    public Course(String name, String code, int startTime, int endTime, List<String> days) {
        this.name = name;
        this.code = code;
        this.startTime = startTime;
        this.endTime = endTime;
        this.days = days;
        this.classrooms = new ArrayList<>();
        this.instructors = new ArrayList<>();
        this.studentGrades = new HashMap<>();
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public int getStartTime() {
        return startTime;
    }

    public void setStartTime(int startTime) {
        this.startTime = startTime;
    }

    public int getEndTime() {
        return endTime;
    }

    public void setEndTime(int endTime) {
        this.endTime = endTime;
    }

    public List<String> getDays() {
        return days;
    }

    public void setDays(List<String> days) {
        this.days = days;
    }

    public List<Classroom> getClassrooms() {
        return classrooms;
    }

    public void setClassrooms(List<Classroom> classrooms) {
        this.classrooms = classrooms;
    }

    public List<Instructor> getInstructors() {
        return instructors;
    }

    public void setInstructors(List<Instructor> instructors) {
        this.instructors = instructors;
    }

    public AcademicProgram getAcademicProgram() {
        return academicProgram;
    }

    public void setAcademicProgram(AcademicProgram academicProgram) {
        this.academicProgram = academicProgram;
    }

    public Map<Student, Integer> getStudentGrades() {
        return studentGrades;
    }

    public void setStudentGrades(Map<Student, Integer> studentGrades) {
        this.studentGrades = studentGrades;
    }

    public void addClassroom(Classroom classroom) {
        classrooms.add(classroom);
        classroom.addCourse(this);
    }

    public void removeClassroom(Classroom classroom) {
        classrooms.remove(classroom);
        classroom.removeCourse(this);
    }

    public void addInstructor(Instructor instructor) {
        instructors.add(instructor);
        instructor.addCourse(this);
    }

    public void removeInstructor(Instructor instructor) {
        instructors.remove(instructor);
        instructor.removeCourse(this);
    }

    public void addStudentGrade(Student student, int grade) {
        studentGrades.put(student, grade);
    }

    public void removeStudentGrade(Student student) {
        studentGrades.remove(student);
    }

    /**
     * Finds the total number of courses in the Academic Program that are taught on a given day.
     * @param day The day to check.
     * @return Number of courses on the specified day.
     */
    public int getNumberOfCoursesOnDay(String day) {
        return (int) courses.stream()
                .filter(course -> course.getDays().contains(day))
                .count();
    }
}

/**
 * Represents a Classroom in the Academic Program.
 */
 class Classroom {
    private int id;
    private int capacity;
    private int floor;
    private String block;
    private List<Course> courses;

public Classroom() {
        this.courses = new ArrayList<>();
    }
    public Classroom(int id, int capacity, int floor, String block) {
        this.id = id;
        this.capacity = capacity;
        this.floor = floor;
        this.block = block;
        this.courses = new ArrayList<>();
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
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

    public List<Course> getCourses() {
        return courses;
    }

    public void setCourses(List<Course> courses) {
        this.courses = courses;
    }

    public void addCourse(Course course) {
        courses.add(course);
        course.addClassroom(this);
    }

    public void removeCourse(Course course) {
        courses.remove(course);
        course.removeClassroom(this);
    }
}

/**
 * Represents an Instructor in the Academic Program.
 */
 class Instructor {
    private String name;
    private String surname;
    private String title;
    private String specialty;
    private List<Course> courses;
    private int quotaLimit;
    private int weeklyHours;
    private List<String> courseDays;

public Instructor() {
        this.courses = new ArrayList<>();
        this.quotaLimit = 0;
        this.weeklyHours = 0;
        this.courseDays = new ArrayList<>();
    }
    public Instructor(String name, String surname, String title, String specialty) {
        this.name = name;
        this.surname = surname;
        this.title = title;
        this.specialty = specialty;
        this.courses = new ArrayList<>();
        this.quotaLimit = 0;
        this.weeklyHours = 0;
        this.courseDays = new ArrayList<>();
    }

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

    public List<Course> getCourses() {
        return courses;
    }

    public void setCourses(List<Course> courses) {
        this.courses = courses;
    }

    public int getQuotaLimit() {
        return quotaLimit;
    }

    public void setQuotaLimit(int quotaLimit) {
        this.quotaLimit = quotaLimit;
    }

    public int getWeeklyHours() {
        return weeklyHours;
    }

    public void setWeeklyHours(int weeklyHours) {
        this.weeklyHours = weeklyHours;
    }

    public List<String> getCourseDays() {
        return courseDays;
    }

    public void setCourseDays(List<String> courseDays) {
        this.courseDays = courseDays;
    }

    public void addCourse(Course course) {
        courses.add(course);
        course.addInstructor(this);
    }

    public void removeCourse(Course course) {
        courses.remove(course);
        course.removeInstructor(this);
    }

    public void increaseQuotaLimit(int increase) {
        quotaLimit += increase;
    }

    public void decreaseQuotaLimit(int decrease) {
        quotaLimit -= decrease;
    }

    public void addWeeklyHours(int hours) {
        weeklyHours += hours;
    }

    public void subtractWeeklyHours(int hours) {
        weeklyHours -= hours;
    }

    public void addCourseDay(String day) {
        courseDays.add(day);
    }

    public void removeCourseDay(String day) {
        courseDays.remove(day);
    }

    /**
     * Calculates the remaining quota for all courses of a specific Instructor.
     * @return Remaining quota.
     */
    public int getRemainingQuota() {
        return quotaLimit - courses.stream()
                .mapToInt(course -> course.getCourseDays().size())
                .sum();
    }
}

/**
 * Represents a Student in the Academic Program.
 */
 class Student {
    private String name;
    private String surname;
    private Map<Course, Integer> enrolledCourses;

public Student() {
        this.enrolledCourses = new HashMap<>();
    }
    public Student(String name, String surname) {
        this.name = name;
        this.surname = surname;
        this.enrolledCourses = new HashMap<>();
    }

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

    public Map<Course, Integer> getEnrolledCourses() {
        return enrolledCourses;
    }

    public void setEnrolledCourses(Map<Course, Integer> enrolledCourses) {
        this.enrolledCourses = enrolledCourses;
    }

    public void enrollInCourse(Course course, int grade) {
        enrolledCourses.put(course, grade);
        course.addStudentGrade(this, grade);
    }

    public void dropCourse(Course course) {
        enrolledCourses.remove(course);
        course.removeStudentGrade(this);
    }

    /**
     * Receives a transcript for all enrolled courses.
     * @return Transcript message.
     */
    public String receiveTranscript() {
        StringBuilder transcript = new StringBuilder();
        for (Map.Entry<Course, Integer> entry : enrolledCourses.entrySet()) {
            transcript.append(entry.getKey().getName()).append(" - Grade: ").append(entry.getValue()).append("\n");
        }
        return transcript.toString();
    }

    /**
     * Requests documents related to the Academic Program.
     * @return Request message.
     */
    public String requestDocuments() {
        return "Documents requested for student: " + name + " " + surname;
    }

    /**
     * Conducts a survey for the Academic Program.
     * @return Survey message.
     */
    public String conductSurvey() {
        return "Survey conducted for student: " + name + " " + surname;
    }
}
/*=== COMPILE LOG ===
2025-06-30 01:24:29
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R6_AcademicProgram_sample10\src\FJC.java:177: 错误: 找不到符号
        return (int) courses.stream()
                     ^
  符号:   变量 courses
  位置: 类 Course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R6_AcademicProgram_sample10\src\FJC.java:380: 错误: 找不到符号
                .mapToInt(course -> course.getCourseDays().size())
                                          ^
  符号:   方法 getCourseDays()
  位置: 类型为Course的变量 course
2 个错误
=== END COMPILE LOG ===*/
