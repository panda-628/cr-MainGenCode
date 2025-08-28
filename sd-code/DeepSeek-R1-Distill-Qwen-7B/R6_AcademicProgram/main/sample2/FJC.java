package academicProgramSystem;

import java.util.ArrayList;
import java.util.List;

/**
 * Represents an academic program with courses, students, and other related information.
 */
 class AcademicProgram {
    private final List<Course> courses;
    private final List<Student> students;
    private String start_time;
    private String end_time;
    private String[] days;
    private List<Instructor> instructors;

public AcademicProgram() {
    }
    public AcademicProgram(List<Course> courses, List<Student> students, String start_time, String end_time, String[] days, List<Instructor> instructors) {
        this.courses = courses;
        this.students = students;
        this.start_time = start_time;
        this.end_time = end_time;
        this.days = days;
        this.instructors = instructors;
    }

    public void addCourse(Course course) {
        courses.add(course);
    }

    public void removeCourse(Course course) {
        courses.remove(course);
    }

    public void addStudent(Student student) {
        students.add(student);
    }

    public void removeStudent(Student student) {
        students.remove(student);
    }

    public List<Course> getCourses() {
        return courses;
    }

    public List<Student> getStudents() {
        return students;
    }

    public void setStart_time(String start_time) {
        this.start_time = start_time;
    }

    public void setEnd_time(String end_time) {
        this.end_time = end_time;
    }

    public void setDays(String[] days) {
        this.days = days;
    }

    public void setInstructors(List<Instructor> instructors) {
        this.instructors = instructors;
    }

    /**
     * Calculates the total capacity of all classrooms in this academic program.
     * @return The total capacity of all classrooms
     */
    public int getTotalClassroomCapacity() {
        int total = 0;
        for (Course course : courses) {
            total += course.getClassroom().getCapacity();
        }
        return total;
    }

    /**
     * Calculates the total number of students enrolled in all courses of a specific instructor.
     * @param instructor The instructor whose courses to count
     * @return The total number of students
     */
    public int countStudentsPerInstructor(Instructor instructor) {
        int total = 0;
        for (Course course : instructorsToCourses(instructor)) {
            total += course.getEnrolledStudents().size();
        }
        return total;
    }

    /**
     * Calculates the average student grade in a course.
     * @param course The course to calculate grades for
     * @return The average grade or 0 if no grades are present
     */
    public double averageGrade(Course course) {
        List<Student> grades = course.getGrades();
        if (grades.isEmpty()) {
            return 0.0;
        }
        double sum = 0;
        for (Student student : grades) {
            sum += student.getGrade();
        }
        return sum / grades.size();
    }

    /**
     * Counts the number of courses taught on a specific day.
     * @param day The day to count courses for
     * @return The number of courses on the given day
     */
    public int countCoursesPerDay(String day) {
        int count = 0;
        for (Course course : courses) {
            if (course.isTaughtOn(day)) {
                count++;
            }
        }
        return count;
    }

    /**
     * Calculates the remaining quota for all courses of a specific instructor.
     * @param instructor The instructor whose courses to calculate quota for
     * @return The total remaining quota capacity
     */
    public int remainingQuotaPerInstructor(Instructor instructor) {
        int total = 0;
        for (Course course : instructorsToCourses(instructor)) {
            int remaining = course.getClassroom().getCapacity() - course.getEnrolledStudents().size();
            total += remaining;
        }
        return total;
    }

    /**
     * Helper method to get a list of courses for a specific instructor.
     * @param instructor The instructor to get courses for
     * @return A list of courses taught by the instructor
     */
    private List<Course> instructorsToCourses(Instructor instructor) {
        List<Course> courses = new ArrayList<>();
        for (Course course : courses) {
            if (course.getInstructors().contains(instructor)) {
                courses.add(course);
            }
        }
        return courses;
    }
}

/**
 * Represents a course with its own details and the instructors teaching it.
 */
 class Course {
    private final String code;
    private final String name;
    private String start_time;
    private String end_time;
    private String[] days;
    private final Classroom classroom;
    private List<Instructor> instructors;

public Course() {
    }
    public Course(String code, String name, String start_time, String end_time, String[] days, Classroom classroom, List<Instructor> instructors) {
        this.code = code;
        this.name = name;
        this.start_time = start_time;
        this.end_time = end_time;
        this.days = days;
        this.classroom = classroom;
        this.instructors = instructors;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getStart_time() {
        return start_time;
    }

    public void setStart_time(String start_time) {
        this.start_time = start_time;
    }

    public String getEnd_time() {
        return end_time;
    }

    public void setEnd_time(String end_time) {
        this.end_time = end_time;
    }

    public String[] getDays() {
        return days;
    }

    public void setDays(String[] days) {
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

    /**
     * Retrieves the number of enrolled students in a course.
     * @param course The course to count students for
     * @return The number of enrolled students
     */
    public int getEnrolledStudents() {
        return getStudents().size();
    }

    /**
     * Retrieves the grades of enrolled students in a course.
     * @param course The course to get grades for
     * @return A list of grades
     */
    public List<Double> getGrades() {
        return getStudents().stream().mapToInt(Student::getGrade).boxed().collect(Collectors.toList());
    }
}

/**
 * Represents an instructor with their personal details and courses.
 */
 class Instructor {
    private final String name;
    private final String surname;
    private final String title;
    private String specialty;
    private List<Course> courses;

public Instructor() {
    }
    public Instructor(String name, String surname, String title, String specialty, List<Course> courses) {
        this.name = name;
        this.surname = surname;
        this.title = title;
        this.specialty = specialty;
        this.courses = courses;
    }

    public String getName() {
        return name;
    }

    public String getSurname() {
        return surname;
    }

    public void setName(String name) {
        this.name = name;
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

    /**
     * Retrieves the number of enrolled students in a course.
     * @param course The course to count students for
     * @return The number of enrolled students
     */
    public int getEnrolledStudents() {
        return getStudents().size();
    }

    /**
     * Retrieves the grades of enrolled students in a course.
     * @param course The course to get grades for
     * @return A list of grades
     */
    public List<Double> getGrades() {
        return getStudents().stream().mapToInt(Student::getGrade).boxed().collect(Collectors.toList());
    }
}

/**
 * Represents a student enrolled in courses.
 */
 class Student {
    private final String id;
    private final String name;
    private final String surname;
    private double grade;
    private List<Course> enrolledCourses;

public Student() {
    }
    public Student(String id, String name, String surname, double grade, List<Course> enrolledCourses) {
        this.id = id;
        this.name = name;
        this.surname = surname;
        this.grade = grade;
        this.enrolledCourses = enrolledCourses;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setId(String id) {
        this.id = id;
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

    public List<Course> getEnrolledCourses() {
        return enrolledCourses;
    }

    public void setEnrolledCourses(List<Course> enrolledCourses) {
        this.enrolledCourses = enrolledCourses;
    }

    /**
     * Retrieves the number of enrolled courses a student has.
     * @param student The student to count courses for
     * @return The number of enrolled courses
     */
    public int getNumEnrolledCourses() {
        return enrolledCourses.size();
    }
}

/**
 * Represents a classroom with its capacity and location details.
 */
 class Classroom {
    private final int id;
    private final int capacity;
    private final String floor;
    private final String block;

public Classroom() {
    }
    public Classroom(int id, int capacity, String floor, String block) {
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

    public String getFloor() {
        return floor;
    }

    public void setFloor(String floor) {
        this.floor = floor;
    }

    public String getBlock() {
        return block;
    }

    public void setBlock(String block) {
        this.block = block;
    }
}
/*=== COMPILE LOG ===
2025-06-29 18:05:55
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R6_AcademicProgram_sample2\src\FJC.java:86: 错误: 无法取消引用int
            total += course.getEnrolledStudents().size();
                                                 ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R6_AcademicProgram_sample2\src\FJC.java:97: 错误: 不兼容的类型: List<Double>无法转换为List<Student>
        List<Student> grades = course.getGrades();
                                               ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R6_AcademicProgram_sample2\src\FJC.java:116: 错误: 找不到符号
            if (course.isTaughtOn(day)) {
                      ^
  符号:   方法 isTaughtOn(String)
  位置: 类型为Course的变量 course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R6_AcademicProgram_sample2\src\FJC.java:131: 错误: 无法取消引用int
            int remaining = course.getClassroom().getCapacity() - course.getEnrolledStudents().size();
                                                                                              ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R6_AcademicProgram_sample2\src\FJC.java:184: 错误: 无法为 final 变量 code 分配值
        this.code = code;
            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R6_AcademicProgram_sample2\src\FJC.java:188: 错误: 无法为 final 变量 name 分配值
        this.name = name;
            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R6_AcademicProgram_sample2\src\FJC.java:220: 错误: 无法为 final 变量 classroom 分配值
        this.classroom = classroom;
            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R6_AcademicProgram_sample2\src\FJC.java:237: 错误: 找不到符号
        return getStudents().size();
               ^
  符号:   方法 getStudents()
  位置: 类 Course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R6_AcademicProgram_sample2\src\FJC.java:246: 错误: 找不到符号
        return getStudents().stream().mapToInt(Student::getGrade).boxed().collect(Collectors.toList());
               ^
  符号:   方法 getStudents()
  位置: 类 Course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R6_AcademicProgram_sample2\src\FJC.java:246: 错误: 找不到符号
        return getStudents().stream().mapToInt(Student::getGrade).boxed().collect(Collectors.toList());
                                                                                  ^
  符号:   变量 Collectors
  位置: 类 Course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R6_AcademicProgram_sample2\src\FJC.java:354: 错误: 无法为 final 变量 id 分配值
        this.id = id;
            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R6_AcademicProgram_sample2\src\FJC.java:358: 错误: 无法为 final 变量 name 分配值
        this.name = name;
            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R6_AcademicProgram_sample2\src\FJC.java:366: 错误: 无法为 final 变量 surname 分配值
        this.surname = surname;
            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R6_AcademicProgram_sample2\src\FJC.java:277: 错误: 无法为 final 变量 name 分配值
        this.name = name;
            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R6_AcademicProgram_sample2\src\FJC.java:281: 错误: 无法为 final 变量 surname 分配值
        this.surname = surname;
            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R6_AcademicProgram_sample2\src\FJC.java:289: 错误: 无法为 final 变量 title 分配值
        this.title = title;
            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R6_AcademicProgram_sample2\src\FJC.java:314: 错误: 找不到符号
        return getStudents().size();
               ^
  符号:   方法 getStudents()
  位置: 类 Instructor
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R6_AcademicProgram_sample2\src\FJC.java:323: 错误: 找不到符号
        return getStudents().stream().mapToInt(Student::getGrade).boxed().collect(Collectors.toList());
               ^
  符号:   方法 getStudents()
  位置: 类 Instructor
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R6_AcademicProgram_sample2\src\FJC.java:323: 错误: 找不到符号
        return getStudents().stream().mapToInt(Student::getGrade).boxed().collect(Collectors.toList());
                                                                                  ^
  符号:   变量 Collectors
  位置: 类 Instructor
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R6_AcademicProgram_sample2\src\FJC.java:416: 错误: 无法为 final 变量 id 分配值
        this.id = id;
            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R6_AcademicProgram_sample2\src\FJC.java:424: 错误: 无法为 final 变量 capacity 分配值
        this.capacity = capacity;
            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R6_AcademicProgram_sample2\src\FJC.java:432: 错误: 无法为 final 变量 floor 分配值
        this.floor = floor;
            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R6_AcademicProgram_sample2\src\FJC.java:440: 错误: 无法为 final 变量 block 分配值
        this.block = block;
            ^
23 个错误
=== END COMPILE LOG ===*/
