import java.time.DayOfWeek;
import java.util.*;

/**
 * Represents an Academic Program in the Software Engineering Department.
 */
 class AcademicProgram {
    private List<Course> courses;

    public AcademicProgram() {
        this.courses = new ArrayList<>();
    }

    /**
     * Adds a course to the program.
     * @param course The course to add.
     */
    public void addCourse(Course course) {
        this.courses.add(course);
    }

    /**
     * Removes a course from the program.
     * @param course The course to remove.
     */
    public void removeCourse(Course course) {
        this.courses.remove(course);
    }

    /**
     * Calculates the total capacity of all classrooms in the program.
     * @return The total capacity.
     */
    public int calculateTotalClassroomCapacity() {
        return courses.stream()
                .mapToInt(course -> course.getClassroom().getCapacity())
                .sum();
    }

    /**
     * Returns a list of courses taught on a specific day.
     * @param day The day of the week.
     * @return The list of courses.
     */
    public List<Course> getCoursesOnDay(DayOfWeek day) {
        return courses.stream()
                .filter(course -> course.getDays().contains(day))
                .toList();
    }
}

/**
 * Represents a Course in the academic program.
 */
 class Course {
    private String name;
    private String code;
    private LocalTime startTime;
    private LocalTime endTime;
    private Set<DayOfWeek> days;
    private Classroom classroom;
    private List<Instructor> instructors;
    private List<Student> students;

public Course() {
        this.instructors = new ArrayList<>();
        this.students = new ArrayList<>();
    }
    public Course(String name, String code, LocalTime startTime, LocalTime endTime, Set<DayOfWeek> days, Classroom classroom) {
        this.name = name;
        this.code = code;
        this.startTime = startTime;
        this.endTime = endTime;
        this.days = days;
        this.classroom = classroom;
        this.instructors = new ArrayList<>();
        this.students = new ArrayList<>();
    }

    /**
     * Adds an instructor to the course.
     * @param instructor The instructor to add.
     */
    public void addInstructor(Instructor instructor) {
        this.instructors.add(instructor);
    }

    /**
     * Removes an instructor from the course.
     * @param instructor The instructor to remove.
     */
    public void removeInstructor(Instructor instructor) {
        this.instructors.remove(instructor);
    }

    /**
     * Adds a student to the course.
     * @param student The student to add.
     */
    public void addStudent(Student student) {
        this.students.add(student);
    }

    /**
     * Removes a student from the course.
     * @param student The student to remove.
     */
    public void removeStudent(Student student) {
        this.students.remove(student);
    }

    /**
     * Calculates the number of students enrolled in the course.
     * @return The number of students.
     */
    public int getStudentCount() {
        return students.size();
    }

    /**
     * Calculates the average grade of students enrolled in the course.
     * @return The average grade.
     */
    public double getAverageGrade() {
        if (students.isEmpty()) {
            return 0;
        }
        return students.stream()
                .mapToDouble(student -> student.getGrade(this))
                .average()
                .orElse(0);
    }

    // Getters and Setters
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

    public Set<DayOfWeek> getDays() {
        return days;
    }

    public void setDays(Set<DayOfWeek> days) {
        this.days = days;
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

    public List<Student> getStudents() {
        return students;
    }

    public void setStudents(List<Student> students) {
        this.students = students;
    }
}

/**
 * Represents a Classroom in the academic program.
 */
 class Classroom {
    private int id;
    private int capacity;
    private int floor;
    private String block;

public Classroom() {
    }
    public Classroom(int id, int capacity, int floor, String block) {
        this.id = id;
        this.capacity = capacity;
        this.floor = floor;
        this.block = block;
    }

    // Getters and Setters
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
}

/**
 * Represents an Instructor in the academic program.
 */
 class Instructor {
    private String name;
    private String surname;
    private String title;
    private String specialty;
    private Map<Course, Integer> quotaLimits;
    private Map<Course, Integer> weeklyHours;

public Instructor() {
        this.quotaLimits = new HashMap<>();
        this.weeklyHours = new HashMap<>();
    }
    public Instructor(String name, String surname, String title, String specialty) {
        this.name = name;
        this.surname = surname;
        this.title = title;
        this.specialty = specialty;
        this.quotaLimits = new HashMap<>();
        this.weeklyHours = new HashMap<>();
    }

    /**
     * Adds or updates the quota limit for a course.
     * @param course The course.
     * @param limit The quota limit.
     */
    public void setQuotaLimit(Course course, int limit) {
        this.quotaLimits.put(course, limit);
    }

    /**
     * Adds or updates the weekly hours for a course.
     * @param course The course.
     * @param hours The weekly hours.
     */
    public void setWeeklyHours(Course course, int hours) {
        this.weeklyHours.put(course, hours);
    }

    /**
     * Calculates the remaining quota for courses.
     * @return The remaining quota.
     */
    public int calculateRemainingQuota() {
        return quotaLimits.entrySet().stream()
                .mapToInt(entry -> entry.getValue() - entry.getKey().getStudentCount())
                .sum();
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

    public Map<Course, Integer> getQuotaLimits() {
        return quotaLimits;
    }

    public void setQuotaLimits(Map<Course, Integer> quotaLimits) {
        this.quotaLimits = quotaLimits;
    }

    public Map<Course, Integer> getWeeklyHours() {
        return weeklyHours;
    }

    public void setWeeklyHours(Map<Course, Integer> weeklyHours) {
        this.weeklyHours = weeklyHours;
    }
}

/**
 * Represents a Student in the academic program.
 */
 class Student {
    private String name;
    private String surname;
    private Map<Course, Double> grades;

public Student() {
        this.grades = new HashMap<>();
    }
    public Student(String name, String surname) {
        this.name = name;
        this.surname = surname;
        this.grades = new HashMap<>();
    }

    /**
     * Enrolls the student in a course.
     * @param course The course.
     */
    public void enrollInCourse(Course course) {
        course.addStudent(this);
    }

    /**
     * Drops the student from a course.
     * @param course The course.
     */
    public void dropCourse(Course course) {
        course.removeStudent(this);
    }

    /**
     * Requests a document from the instructor.
     * @param instructor The instructor.
     * @param course The course.
     * @param documentType The type of document.
     */
    public void requestDocument(Instructor instructor, Course course, String documentType) {
        // Logic to request document
    }

    /**
     * Conducts a survey for the course.
     * @param course The course.
     * @param surveyData The survey data.
     */
    public void conductSurvey(Course course, String surveyData) {
        // Logic to conduct survey
    }

    /**
     * Receives a transcript.
     * @return A message indicating the transcript has been received.
     */
    public String receiveTranscript() {
        return "Transcript received.";
    }

    /**
     * Gets the grade for a specific course.
     * @param course The course.
     * @return The grade.
     */
    public double getGrade(Course course) {
        return grades.getOrDefault(course, 0.0);
    }

    /**
     * Sets the grade for a specific course.
     * @param course The course.
     * @param grade The grade.
     */
    public void setGrade(Course course, double grade) {
        this.grades.put(course, grade);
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

    public Map<Course, Double> getGrades() {
        return grades;
    }

    public void setGrades(Map<Course, Double> grades) {
        this.grades = grades;
    }
}
/*=== COMPILE LOG ===
2025-06-30 01:24:30
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R6_AcademicProgram_sample4\src\FJC.java:58: 错误: 找不到符号
    private LocalTime startTime;
            ^
  符号:   类 LocalTime
  位置: 类 Course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R6_AcademicProgram_sample4\src\FJC.java:59: 错误: 找不到符号
    private LocalTime endTime;
            ^
  符号:   类 LocalTime
  位置: 类 Course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R6_AcademicProgram_sample4\src\FJC.java:65: 错误: 找不到符号
    public Course(String name, String code, LocalTime startTime, LocalTime endTime, Set<DayOfWeek> days, Classroom classroom) {
                                            ^
  符号:   类 LocalTime
  位置: 类 Course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R6_AcademicProgram_sample4\src\FJC.java:65: 错误: 找不到符号
    public Course(String name, String code, LocalTime startTime, LocalTime endTime, Set<DayOfWeek> days, Classroom classroom) {
                                                                 ^
  符号:   类 LocalTime
  位置: 类 Course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R6_AcademicProgram_sample4\src\FJC.java:147: 错误: 找不到符号
    public LocalTime getStartTime() {
           ^
  符号:   类 LocalTime
  位置: 类 Course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R6_AcademicProgram_sample4\src\FJC.java:151: 错误: 找不到符号
    public void setStartTime(LocalTime startTime) {
                             ^
  符号:   类 LocalTime
  位置: 类 Course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R6_AcademicProgram_sample4\src\FJC.java:155: 错误: 找不到符号
    public LocalTime getEndTime() {
           ^
  符号:   类 LocalTime
  位置: 类 Course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R6_AcademicProgram_sample4\src\FJC.java:159: 错误: 找不到符号
    public void setEndTime(LocalTime endTime) {
                           ^
  符号:   类 LocalTime
  位置: 类 Course
8 个错误
=== END COMPILE LOG ===*/
