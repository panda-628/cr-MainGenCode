import java.time.LocalDate;
import java.util.*;

/**
 * Represents a Course in the Academic Program.
 */
 class Course {
    private String name;
    private String code;
    private LocalTime startTime;
    private LocalTime endTime;
    private List<LocalDate> days;
    private Classroom classroom;
    private List<Instructor> instructors;
    private List<Student> students;
    private double weeklyHours;
    private int quota;

    // Constructor, getters, and setters

public Course() {
        this.instructors = new ArrayList<>();
        this.students = new ArrayList<>();
    }
    public Course(String name, String code, LocalTime startTime, LocalTime endTime, List<LocalDate> days, Classroom classroom, double weeklyHours, int quota) {
        this.name = name;
        this.code = code;
        this.startTime = startTime;
        this.endTime = endTime;
        this.days = days;
        this.classroom = classroom;
        this.instructors = new ArrayList<>();
        this.students = new ArrayList<>();
        this.weeklyHours = weeklyHours;
        this.quota = quota;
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

    public List<LocalDate> getDays() {
        return days;
    }

    public void setDays(List<LocalDate> days) {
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

    public double getWeeklyHours() {
        return weeklyHours;
    }

    public void setWeeklyHours(double weeklyHours) {
        this.weeklyHours = weeklyHours;
    }

    public int getQuota() {
        return quota;
    }

    public void setQuota(int quota) {
        this.quota = quota;
    }

    public void addStudent(Student student) {
        if (students.size() < quota) {
            students.add(student);
        }
    }

    public void removeStudent(Student student) {
        students.remove(student);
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

    // Constructor, getters, and setters

public Classroom() {
    }
    public Classroom(int id, int capacity, int floor, String block) {
        this.id = id;
        this.capacity = capacity;
        this.floor = floor;
        this.block = block;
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

    // Constructor, getters, and setters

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

    public void addCourse(Course course) {
        if (!courses.contains(course)) {
            courses.add(course);
        }
    }

    public void removeCourse(Course course) {
        courses.remove(course);
    }

    public void increaseQuota(int additionalQuota) {
        for (Course course : courses) {
            course.setQuota(course.getQuota() + additionalQuota);
        }
    }

    public void decreaseQuota(int reductionQuota) {
        for (Course course : courses) {
            course.setQuota(course.getQuota() - reductionQuota);
        }
    }

    public void updateWeeklyHours(double newHours) {
        for (Course course : courses) {
            course.setWeeklyHours(newHours);
        }
    }

    public void updateCourseDays(List<LocalDate> newDays) {
        for (Course course : courses) {
            course.setDays(newDays);
        }
    }
}

/**
 * Represents a Student in the Academic Program.
 */
 class Student {
    private String name;
    private String surname;
    private Map<Course, Double> grades;

    // Constructor, getters, and setters

public Student() {
        this.grades = new HashMap<>();
    }
    public Student(String name, String surname) {
        this.name = name;
        this.surname = surname;
        this.grades = new HashMap<>();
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

    public Map<Course, Double> getGrades() {
        return grades;
    }

    public void setGrades(Map<Course, Double> grades) {
        this.grades = grades;
    }

    public void enrollInCourse(Course course) {
        if (!grades.containsKey(course)) {
            grades.put(course, 0.0);
        }
    }

    public void dropCourse(Course course) {
        grades.remove(course);
    }

    public void receiveTranscript() {
        // Logic to generate and return transcript
    }

    public void requestDocuments() {
        // Logic to request documents
    }

    public void conductSurvey() {
        // Logic to conduct a survey
    }
}

/**
 * Represents an Academic Program.
 */
 class AcademicProgram {
    private List<Course> courses;
    private List<Classroom> classrooms;
    private List<Instructor> instructors;
    private List<Student> students;

    // Constructor, getters, and setters

    public AcademicProgram() {
        this.courses = new ArrayList<>();
        this.classrooms = new ArrayList<>();
        this.instructors = new ArrayList<>();
        this.students = new ArrayList<>();
    }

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

    public int totalClassroomCapacity() {
        return classrooms.stream().mapToInt(Classroom::getCapacity).sum();
    }

    public int numberOfStudentsInInstructorCourses(Instructor instructor) {
        int count = 0;
        for (Course course : instructor.getCourses()) {
            count += course.getStudents().size();
        }
        return count;
    }

    public double averageStudentGradeInCourse(Course course) {
        if (course.getStudents().isEmpty()) {
            return 0.0;
        }
        double totalGrade = course.getStudents().stream()
                .mapToDouble(student -> student.getGrades().get(course))
                .sum();
        return totalGrade / course.getStudents().size();
    }

    public int coursesOnSpecificDay(LocalDate day) {
        return (int) courses.stream()
                .filter(course -> course.getDays().contains(day))
                .count();
    }

    public int remainingQuotaInInstructorCourses(Instructor instructor) {
        int remainingQuota = 0;
        for (Course course : instructor.getCourses()) {
            remainingQuota += course.getQuota() - course.getStudents().size();
        }
        return remainingQuota;
    }
}
/*=== COMPILE LOG ===
2025-06-30 01:24:26
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R6_AcademicProgram_sample8\src\FJC.java:10: 错误: 找不到符号
    private LocalTime startTime;
            ^
  符号:   类 LocalTime
  位置: 类 Course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R6_AcademicProgram_sample8\src\FJC.java:11: 错误: 找不到符号
    private LocalTime endTime;
            ^
  符号:   类 LocalTime
  位置: 类 Course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R6_AcademicProgram_sample8\src\FJC.java:21: 错误: 找不到符号
    public Course(String name, String code, LocalTime startTime, LocalTime endTime, List<LocalDate> days, Classroom classroom, double weeklyHours, int quota) {
                                            ^
  符号:   类 LocalTime
  位置: 类 Course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R6_AcademicProgram_sample8\src\FJC.java:21: 错误: 找不到符号
    public Course(String name, String code, LocalTime startTime, LocalTime endTime, List<LocalDate> days, Classroom classroom, double weeklyHours, int quota) {
                                                                 ^
  符号:   类 LocalTime
  位置: 类 Course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R6_AcademicProgram_sample8\src\FJC.java:50: 错误: 找不到符号
    public LocalTime getStartTime() {
           ^
  符号:   类 LocalTime
  位置: 类 Course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R6_AcademicProgram_sample8\src\FJC.java:54: 错误: 找不到符号
    public void setStartTime(LocalTime startTime) {
                             ^
  符号:   类 LocalTime
  位置: 类 Course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R6_AcademicProgram_sample8\src\FJC.java:58: 错误: 找不到符号
    public LocalTime getEndTime() {
           ^
  符号:   类 LocalTime
  位置: 类 Course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R6_AcademicProgram_sample8\src\FJC.java:62: 错误: 找不到符号
    public void setEndTime(LocalTime endTime) {
                           ^
  符号:   类 LocalTime
  位置: 类 Course
8 个错误
=== END COMPILE LOG ===*/
