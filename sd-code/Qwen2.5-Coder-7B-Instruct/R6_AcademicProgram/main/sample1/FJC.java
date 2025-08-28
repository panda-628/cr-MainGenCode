import java.util.*;
import java.util.stream.Collectors;

/**
 * Represents an Academic Program in a Software Engineering Department.
 */
 class AcademicProgram {
    private List<Course> courses;

    public AcademicProgram() {
        this.courses = new ArrayList<>();
    }

    /**
     * Adds a course to the academic program.
     * @param course The course to be added.
     */
    public void addCourse(Course course) {
        courses.add(course);
    }

    /**
     * Removes a course from the academic program.
     * @param course The course to be removed.
     */
    public void removeCourse(Course course) {
        courses.remove(course);
    }

    /**
     * Calculates the total capacity of all classrooms used in the academic program.
     * @return The total capacity.
     */
    public int calculateTotalClassroomCapacity() {
        return courses.stream()
                .mapToInt(course -> course.getClassroom().getCapacity())
                .sum();
    }

    // Getters and Setters
    public List<Course> getCourses() {
        return courses;
    }

    public void setCourses(List<Course> courses) {
        this.courses = courses;
    }
}

/**
 * Represents a Course within an Academic Program.
 */
 class Course {
    private String name;
    private String code;
    private LocalTime startTime;
    private LocalTime endTime;
    private List<String> days;
    private Classroom classroom;
    private Instructor instructor;
    private List<Student> students;
    private int quota;
    private int currentEnrollment;

public Course() {
        this.currentEnrollment = 0;
        this.students = new ArrayList<>();
    }
    public Course(String name, String code, LocalTime startTime, LocalTime endTime, List<String> days, Classroom classroom, Instructor instructor, int quota) {
        this.name = name;
        this.code = code;
        this.startTime = startTime;
        this.endTime = endTime;
        this.days = days;
        this.classroom = classroom;
        this.instructor = instructor;
        this.quota = quota;
        this.currentEnrollment = 0;
        this.students = new ArrayList<>();
    }

    /**
     * Enrolls a student in the course.
     * @param student The student to be enrolled.
     * @throws Exception If the course is already full.
     */
    public void enrollStudent(Student student) throws Exception {
        if (currentEnrollment >= quota) {
            throw new Exception("Course is full");
        }
        students.add(student);
        currentEnrollment++;
    }

    /**
     * Drops a student from the course.
     * @param student The student to be dropped.
     */
    public void dropStudent(Student student) {
        students.remove(student);
        currentEnrollment--;
    }

    /**
     * Calculates the remaining quota in the course.
     * @return The remaining quota.
     */
    public int calculateRemainingQuota() {
        return quota - currentEnrollment;
    }

    /**
     * Calculates the average grade of students in the course.
     * @return The average grade.
     */
    public double calculateAverageStudentGrade() {
        if (students.isEmpty()) {
            return 0;
        }
        return students.stream()
                .mapToDouble(student -> student.getGrade())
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

    public List<String> getDays() {
        return days;
    }

    public void setDays(List<String> days) {
        this.days = days;
    }

    public Classroom getClassroom() {
        return classroom;
    }

    public void setClassroom(Classroom classroom) {
        this.classroom = classroom;
    }

    public Instructor getInstructor() {
        return instructor;
    }

    public void setInstructor(Instructor instructor) {
        this.instructor = instructor;
    }

    public List<Student> getStudents() {
        return students;
    }

    public void setStudents(List<Student> students) {
        this.students = students;
    }

    public int getQuota() {
        return quota;
    }

    public void setQuota(int quota) {
        this.quota = quota;
    }

    public int getCurrentEnrollment() {
        return currentEnrollment;
    }

    public void setCurrentEnrollment(int currentEnrollment) {
        this.currentEnrollment = currentEnrollment;
    }
}

/**
 * Represents a Classroom.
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
 * Represents an Instructor.
 */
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

    /**
     * Adds a course to the instructor's list.
     * @param course The course to be added.
     */
    public void addCourse(Course course) {
        courses.add(course);
    }

    /**
     * Removes a course from the instructor's list.
     * @param course The course to be removed.
     */
    public void removeCourse(Course course) {
        courses.remove(course);
    }

    /**
     * Calculates the number of students in all courses taught by the instructor.
     * @return The total number of students.
     */
    public int calculateNumberOfStudentsInCourses() {
        return courses.stream()
                .mapToInt(course -> course.getCurrentEnrollment())
                .sum();
    }

    /**
     * Increases the quota limit for all courses taught by the instructor.
     * @param increment The amount by which to increase the quota.
     */
    public void increaseCourseQuotaLimit(int increment) {
        courses.forEach(course -> course.setQuota(course.getQuota() + increment));
    }

    /**
     * Decreases the quota limit for all courses taught by the instructor.
     * @param decrement The amount by which to decrease the quota.
     */
    public void decreaseCourseQuotaLimit(int decrement) {
        courses.forEach(course -> course.setQuota(course.getQuota() - decrement));
    }

    /**
     * Changes the weekly course hours for all courses taught by the instructor.
     * @param newHours The new number of hours per week.
     */
    public void changeWeeklyCourseHours(int newHours) {
        courses.forEach(course -> course.setEndTime(course.getStartTime().plusHours(newHours - (course.getEndTime().toSecondOfDay() - course.getStartTime().toSecondOfDay()) / 3600)));
    }

    /**
     * Changes the weekly course days for all courses taught by the instructor.
     * @param newDays The new list of days.
     */
    public void changeWeeklyCourseDays(List<String> newDays) {
        courses.forEach(course -> course.setDays(newDays));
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

    public List<Course> getCourses() {
        return courses;
    }

    public void setCourses(List<Course> courses) {
        this.courses = courses;
    }
}

/**
 * Represents a Student.
 */
 class Student {
    private String name;
    private String surname;
    private double grade;

public Student() {
    }
    public Student(String name, String surname, double grade) {
        this.name = name;
        this.surname = surname;
        this.grade = grade;
    }

    /**
     * Enrolls the student in a course.
     * @param course The course to be enrolled in.
     */
    public void enrollInCourse(Course course) {
        course.enrollStudent(this);
    }

    /**
     * Drops the student from a course.
     * @param course The course to be dropped from.
     */
    public void dropCourse(Course course) {
        course.dropStudent(this);
    }

    /**
     * Receives a transcript.
     * @return A message indicating successful transcript retrieval.
     */
    public String receiveTranscript() {
        return "Transcript received successfully.";
    }

    /**
     * Requests a document.
     * @param documentType The type of document to request.
     * @return A message indicating successful document request.
     */
    public String requestDocument(String documentType) {
        return "Document requested successfully: " + documentType;
    }

    /**
     * Conducts a survey.
     * @param survey The survey to conduct.
     * @return A message indicating successful survey completion.
     */
    public String conductSurvey(String survey) {
        return "Survey conducted successfully: " + survey;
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

    public double getGrade() {
        return grade;
    }

    public void setGrade(double grade) {
        this.grade = grade;
    }
}
/*=== COMPILE LOG ===
2025-06-30 01:24:32
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R6_AcademicProgram_sample1\src\FJC.java:56: 错误: 找不到符号
    private LocalTime startTime;
            ^
  符号:   类 LocalTime
  位置: 类 Course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R6_AcademicProgram_sample1\src\FJC.java:57: 错误: 找不到符号
    private LocalTime endTime;
            ^
  符号:   类 LocalTime
  位置: 类 Course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R6_AcademicProgram_sample1\src\FJC.java:65: 错误: 找不到符号
    public Course(String name, String code, LocalTime startTime, LocalTime endTime, List<String> days, Classroom classroom, Instructor instructor, int quota) {
                                            ^
  符号:   类 LocalTime
  位置: 类 Course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R6_AcademicProgram_sample1\src\FJC.java:65: 错误: 找不到符号
    public Course(String name, String code, LocalTime startTime, LocalTime endTime, List<String> days, Classroom classroom, Instructor instructor, int quota) {
                                                                 ^
  符号:   类 LocalTime
  位置: 类 Course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R6_AcademicProgram_sample1\src\FJC.java:139: 错误: 找不到符号
    public LocalTime getStartTime() {
           ^
  符号:   类 LocalTime
  位置: 类 Course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R6_AcademicProgram_sample1\src\FJC.java:143: 错误: 找不到符号
    public void setStartTime(LocalTime startTime) {
                             ^
  符号:   类 LocalTime
  位置: 类 Course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R6_AcademicProgram_sample1\src\FJC.java:147: 错误: 找不到符号
    public LocalTime getEndTime() {
           ^
  符号:   类 LocalTime
  位置: 类 Course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R6_AcademicProgram_sample1\src\FJC.java:151: 错误: 找不到符号
    public void setEndTime(LocalTime endTime) {
                           ^
  符号:   类 LocalTime
  位置: 类 Course
8 个错误
=== END COMPILE LOG ===*/
