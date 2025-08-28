/**
 * Represents a Course in an Academic Program.
 */
 class Course {
    private String name;
    private String code;
    private LocalTime startTime;
    private LocalTime endTime;
    private Set<String> days;
    private Classroom classroom;
    private List<Instructor> instructors;
    private List<Student> students;
    private int quota;
    private int hoursPerWeek;

    // Getters and Setters
public Course() {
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

    public Set<String> getDays() {
        return days;
    }

    public void setDays(Set<String> days) {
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

    public int getQuota() {
        return quota;
    }

    public void setQuota(int quota) {
        this.quota = quota;
    }

    public int getHoursPerWeek() {
        return hoursPerWeek;
    }

    public void setHoursPerWeek(int hoursPerWeek) {
        this.hoursPerWeek = hoursPerWeek;
    }
}

/**
 * Represents a Classroom in an Academic Program.
 */
 class Classroom {
    private int id;
    private int capacity;
    private int floor;
    private String block;
    private List<Course> courses;

    // Getters and Setters
public Classroom() {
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
}

/**
 * Represents an Instructor in an Academic Program.
 */
 class Instructor {
    private String name;
    private String surname;
    private String title;
    private String specialty;
    private List<Course> courses;
    private int quotaLimit;
    private int weeklyHours;

    // Getters and Setters
public Instructor() {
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

    public void increaseQuotaLimit(int increase) {
        this.quotaLimit += increase;
    }

    public void decreaseQuotaLimit(int decrease) {
        if (this.quotaLimit >= decrease) {
            this.quotaLimit -= decrease;
        }
    }

    public void addCourse(Course course) {
        this.courses.add(course);
    }

    public void removeCourse(Course course) {
        this.courses.remove(course);
    }
}

/**
 * Represents a Student in an Academic Program.
 */
 class Student {
    private String name;
    private String surname;
    private String id;
    private List<Course> enrolledCourses;
    private Map<Course, Double> grades;

    // Getters and Setters
public Student() {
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

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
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

    public void enrollCourse(Course course) {
        this.enrolledCourses.add(course);
    }

    public void dropCourse(Course course) {
        this.enrolledCourses.remove(course);
    }

    public void addGrade(Course course, double grade) {
        this.grades.put(course, grade);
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

    // Getters and Setters
public AcademicProgram() {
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

    /**
     * Calculate the total capacity of all classrooms in the Academic Program.
     * @return The total capacity of all classrooms.
     */
    public int totalClassroomCapacity() {
        int totalCapacity = 0;
        for (Classroom classroom : classrooms) {
            totalCapacity += classroom.getCapacity();
        }
        return totalCapacity;
    }

    /**
     * Determine the total number of students enrolled in all courses of a specific Instructor.
     * @param instructor The Instructor to check.
     * @return The total number of students in the Instructor's courses.
     */
    public int numberOfStudentsInInstructorCourses(Instructor instructor) {
        int totalStudents = 0;
        for (Course course : instructor.getCourses()) {
            totalStudents += course.getStudents().size();
        }
        return totalStudents;
    }

    /**
     * Calculate the average grade of students enrolled in a specific Course within an Academic Program.
     * @param course The Course to check.
     * @return The average grade of the students in the Course.
     */
    public double averageStudentGradeInCourse(Course course) {
        double totalGrades = 0;
        for (Student student : course.getStudents()) {
            totalGrades += student.getGrades().get(course);
        }
        return totalGrades / course.getStudents().size();
    }

    /**
     * Find the total number of courses in the Academic Program that are taught on a given day.
     * @param day The day to check.
     * @return The number of courses on the specified day.
     */
    public int coursesOnDay(String day) {
        int totalCourses = 0;
        for (Course course : courses) {
            if (course.getDays().contains(day)) {
                totalCourses++;
            }
        }
        return totalCourses;
    }

    /**
     * Calculate the remaining quota for all courses of a specific Instructor.
     * @param instructor The Instructor to check.
     * @return The remaining quota of the Instructor's courses.
     */
    public int remainingQuotaInInstructorCourses(Instructor instructor) {
        int totalQuota = 0;
        for (Course course : instructor.getCourses()) {
            totalQuota += course.getQuota() - course.getStudents().size();
        }
        return totalQuota;
    }
}
/*=== COMPILE LOG ===
2025-06-30 01:24:25
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R6_AcademicProgram_sample2\src\FJC.java:7: 错误: 找不到符号
    private LocalTime startTime;
            ^
  符号:   类 LocalTime
  位置: 类 Course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R6_AcademicProgram_sample2\src\FJC.java:8: 错误: 找不到符号
    private LocalTime endTime;
            ^
  符号:   类 LocalTime
  位置: 类 Course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R6_AcademicProgram_sample2\src\FJC.java:9: 错误: 找不到符号
    private Set<String> days;
            ^
  符号:   类 Set
  位置: 类 Course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R6_AcademicProgram_sample2\src\FJC.java:11: 错误: 找不到符号
    private List<Instructor> instructors;
            ^
  符号:   类 List
  位置: 类 Course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R6_AcademicProgram_sample2\src\FJC.java:12: 错误: 找不到符号
    private List<Student> students;
            ^
  符号:   类 List
  位置: 类 Course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R6_AcademicProgram_sample2\src\FJC.java:33: 错误: 找不到符号
    public LocalTime getStartTime() {
           ^
  符号:   类 LocalTime
  位置: 类 Course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R6_AcademicProgram_sample2\src\FJC.java:37: 错误: 找不到符号
    public void setStartTime(LocalTime startTime) {
                             ^
  符号:   类 LocalTime
  位置: 类 Course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R6_AcademicProgram_sample2\src\FJC.java:41: 错误: 找不到符号
    public LocalTime getEndTime() {
           ^
  符号:   类 LocalTime
  位置: 类 Course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R6_AcademicProgram_sample2\src\FJC.java:45: 错误: 找不到符号
    public void setEndTime(LocalTime endTime) {
                           ^
  符号:   类 LocalTime
  位置: 类 Course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R6_AcademicProgram_sample2\src\FJC.java:49: 错误: 找不到符号
    public Set<String> getDays() {
           ^
  符号:   类 Set
  位置: 类 Course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R6_AcademicProgram_sample2\src\FJC.java:53: 错误: 找不到符号
    public void setDays(Set<String> days) {
                        ^
  符号:   类 Set
  位置: 类 Course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R6_AcademicProgram_sample2\src\FJC.java:65: 错误: 找不到符号
    public List<Instructor> getInstructors() {
           ^
  符号:   类 List
  位置: 类 Course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R6_AcademicProgram_sample2\src\FJC.java:69: 错误: 找不到符号
    public void setInstructors(List<Instructor> instructors) {
                               ^
  符号:   类 List
  位置: 类 Course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R6_AcademicProgram_sample2\src\FJC.java:73: 错误: 找不到符号
    public List<Student> getStudents() {
           ^
  符号:   类 List
  位置: 类 Course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R6_AcademicProgram_sample2\src\FJC.java:77: 错误: 找不到符号
    public void setStudents(List<Student> students) {
                            ^
  符号:   类 List
  位置: 类 Course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R6_AcademicProgram_sample2\src\FJC.java:245: 错误: 找不到符号
    private List<Course> enrolledCourses;
            ^
  符号:   类 List
  位置: 类 Student
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R6_AcademicProgram_sample2\src\FJC.java:246: 错误: 找不到符号
    private Map<Course, Double> grades;
            ^
  符号:   类 Map
  位置: 类 Student
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R6_AcademicProgram_sample2\src\FJC.java:273: 错误: 找不到符号
    public List<Course> getEnrolledCourses() {
           ^
  符号:   类 List
  位置: 类 Student
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R6_AcademicProgram_sample2\src\FJC.java:277: 错误: 找不到符号
    public void setEnrolledCourses(List<Course> enrolledCourses) {
                                   ^
  符号:   类 List
  位置: 类 Student
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R6_AcademicProgram_sample2\src\FJC.java:281: 错误: 找不到符号
    public Map<Course, Double> getGrades() {
           ^
  符号:   类 Map
  位置: 类 Student
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R6_AcademicProgram_sample2\src\FJC.java:285: 错误: 找不到符号
    public void setGrades(Map<Course, Double> grades) {
                          ^
  符号:   类 Map
  位置: 类 Student
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R6_AcademicProgram_sample2\src\FJC.java:158: 错误: 找不到符号
    private List<Course> courses;
            ^
  符号:   类 List
  位置: 类 Instructor
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R6_AcademicProgram_sample2\src\FJC.java:195: 错误: 找不到符号
    public List<Course> getCourses() {
           ^
  符号:   类 List
  位置: 类 Instructor
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R6_AcademicProgram_sample2\src\FJC.java:199: 错误: 找不到符号
    public void setCourses(List<Course> courses) {
                           ^
  符号:   类 List
  位置: 类 Instructor
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R6_AcademicProgram_sample2\src\FJC.java:106: 错误: 找不到符号
    private List<Course> courses;
            ^
  符号:   类 List
  位置: 类 Classroom
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R6_AcademicProgram_sample2\src\FJC.java:141: 错误: 找不到符号
    public List<Course> getCourses() {
           ^
  符号:   类 List
  位置: 类 Classroom
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R6_AcademicProgram_sample2\src\FJC.java:145: 错误: 找不到符号
    public void setCourses(List<Course> courses) {
                           ^
  符号:   类 List
  位置: 类 Classroom
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R6_AcademicProgram_sample2\src\FJC.java:306: 错误: 找不到符号
    private List<Course> courses;
            ^
  符号:   类 List
  位置: 类 AcademicProgram
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R6_AcademicProgram_sample2\src\FJC.java:307: 错误: 找不到符号
    private List<Classroom> classrooms;
            ^
  符号:   类 List
  位置: 类 AcademicProgram
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R6_AcademicProgram_sample2\src\FJC.java:308: 错误: 找不到符号
    private List<Instructor> instructors;
            ^
  符号:   类 List
  位置: 类 AcademicProgram
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R6_AcademicProgram_sample2\src\FJC.java:309: 错误: 找不到符号
    private List<Student> students;
            ^
  符号:   类 List
  位置: 类 AcademicProgram
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R6_AcademicProgram_sample2\src\FJC.java:312: 错误: 找不到符号
    public List<Course> getCourses() {
           ^
  符号:   类 List
  位置: 类 AcademicProgram
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R6_AcademicProgram_sample2\src\FJC.java:316: 错误: 找不到符号
    public void setCourses(List<Course> courses) {
                           ^
  符号:   类 List
  位置: 类 AcademicProgram
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R6_AcademicProgram_sample2\src\FJC.java:320: 错误: 找不到符号
    public List<Classroom> getClassrooms() {
           ^
  符号:   类 List
  位置: 类 AcademicProgram
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R6_AcademicProgram_sample2\src\FJC.java:324: 错误: 找不到符号
    public void setClassrooms(List<Classroom> classrooms) {
                              ^
  符号:   类 List
  位置: 类 AcademicProgram
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R6_AcademicProgram_sample2\src\FJC.java:328: 错误: 找不到符号
    public List<Instructor> getInstructors() {
           ^
  符号:   类 List
  位置: 类 AcademicProgram
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R6_AcademicProgram_sample2\src\FJC.java:332: 错误: 找不到符号
    public void setInstructors(List<Instructor> instructors) {
                               ^
  符号:   类 List
  位置: 类 AcademicProgram
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R6_AcademicProgram_sample2\src\FJC.java:336: 错误: 找不到符号
    public List<Student> getStudents() {
           ^
  符号:   类 List
  位置: 类 AcademicProgram
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R6_AcademicProgram_sample2\src\FJC.java:340: 错误: 找不到符号
    public void setStudents(List<Student> students) {
                            ^
  符号:   类 List
  位置: 类 AcademicProgram
39 个错误
=== END COMPILE LOG ===*/
