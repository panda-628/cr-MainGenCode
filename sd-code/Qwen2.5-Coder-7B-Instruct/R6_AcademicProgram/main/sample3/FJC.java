/**
 * Represents an Academic Program in a Software Engineering Department.
 */
 class AcademicProgram {
    private List<Course> courses;
    private List<Classroom> classrooms;
    private List<Instructor> instructors;

    /**
     * Adds a course to the academic program.
     * @param course The course to add.
     */
public AcademicProgram() {
    }
    public void addCourse(Course course) {
        courses.add(course);
    }

    /**
     * Adds a classroom to the academic program.
     * @param classroom The classroom to add.
     */
    public void addClassroom(Classroom classroom) {
        classrooms.add(classroom);
    }

    /**
     * Adds an instructor to the academic program.
     * @param instructor The instructor to add.
     */
    public void addInstructor(Instructor instructor) {
        instructors.add(instructor);
    }

    /**
     * Calculates the total capacity of all classrooms in the academic program.
     * @return The total capacity.
     */
    public int getTotalClassroomCapacity() {
        int totalCapacity = 0;
        for (Classroom classroom : classrooms) {
            totalCapacity += classroom.getCapacity();
        }
        return totalCapacity;
    }

    // Getters and setters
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
}

/**
 * Represents a Course within an Academic Program.
 */
 class Course {
    private String name;
    private String code;
    private String startTime;
    private String endTime;
    private List<String> days;
    private Classroom classroom;
    private List<Instructor> instructors;
    private List<Student> students;

    /**
     * Adds an instructor to the course.
     * @param instructor The instructor to add.
     */
public Course() {
    }
    public void addInstructor(Instructor instructor) {
        instructors.add(instructor);
    }

    /**
     * Adds a student to the course.
     * @param student The student to add.
     */
    public void addStudent(Student student) {
        students.add(student);
    }

    /**
     * Calculates the average grade of students in the course.
     * @return The average grade.
     */
    public double calculateAverageGrade() {
        double totalGrade = 0;
        for (Student student : students) {
            totalGrade += student.getGrade();
        }
        return totalGrade / students.size();
    }

    // Getters and setters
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

    public String getStartTime() {
        return startTime;
    }

    public void setStartTime(String startTime) {
        this.startTime = startTime;
    }

    public String getEndTime() {
        return endTime;
    }

    public void setEndTime(String endTime) {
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
 * Represents a Classroom in an Academic Program.
 */
 class Classroom {
    private int id;
    private int capacity;
    private int floor;
    private String block;

    // Getters and setters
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

    /**
     * Adds a course to the instructor's list.
     * @param course The course to add.
     */
public Instructor() {
    }
    public void addCourse(Course course) {
        courses.add(course);
    }

    /**
     * Removes a course from the instructor's list.
     * @param course The course to remove.
     */
    public void removeCourse(Course course) {
        courses.remove(course);
    }

    /**
     * Calculates the remaining quota for all courses of the instructor.
     * @return The remaining quota.
     */
    public int calculateRemainingQuota() {
        int totalQuota = 0;
        for (Course course : courses) {
            totalQuota += course.getMaxStudents() - course.getStudents().size();
        }
        return totalQuota;
    }

    /**
     * Increases the course quota limit for all courses of the instructor.
     * @param amount The amount to increase.
     */
    public void increaseCourseQuota(int amount) {
        for (Course course : courses) {
            course.setMaxStudents(course.getMaxStudents() + amount);
        }
    }

    /**
     * Decreases the course quota limit for all courses of the instructor.
     * @param amount The amount to decrease.
     */
    public void decreaseCourseQuota(int amount) {
        for (Course course : courses) {
            course.setMaxStudents(course.getMaxStudents() - amount);
        }
    }

    // Getters and setters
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
 * Represents a Student in an Academic Program.
 */
 class Student {
    private String name;
    private String surname;
    private double grade;

    // Getters and setters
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

    public double getGrade() {
        return grade;
    }

    public void setGrade(double grade) {
        this.grade = grade;
    }
}
/*=== COMPILE LOG ===
2025-06-30 01:24:21
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R6_AcademicProgram_sample3\src\FJC.java:5: 错误: 找不到符号
    private List<Course> courses;
            ^
  符号:   类 List
  位置: 类 AcademicProgram
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R6_AcademicProgram_sample3\src\FJC.java:6: 错误: 找不到符号
    private List<Classroom> classrooms;
            ^
  符号:   类 List
  位置: 类 AcademicProgram
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R6_AcademicProgram_sample3\src\FJC.java:7: 错误: 找不到符号
    private List<Instructor> instructors;
            ^
  符号:   类 List
  位置: 类 AcademicProgram
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R6_AcademicProgram_sample3\src\FJC.java:46: 错误: 找不到符号
    public List<Course> getCourses() {
           ^
  符号:   类 List
  位置: 类 AcademicProgram
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R6_AcademicProgram_sample3\src\FJC.java:50: 错误: 找不到符号
    public void setCourses(List<Course> courses) {
                           ^
  符号:   类 List
  位置: 类 AcademicProgram
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R6_AcademicProgram_sample3\src\FJC.java:54: 错误: 找不到符号
    public List<Classroom> getClassrooms() {
           ^
  符号:   类 List
  位置: 类 AcademicProgram
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R6_AcademicProgram_sample3\src\FJC.java:58: 错误: 找不到符号
    public void setClassrooms(List<Classroom> classrooms) {
                              ^
  符号:   类 List
  位置: 类 AcademicProgram
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R6_AcademicProgram_sample3\src\FJC.java:62: 错误: 找不到符号
    public List<Instructor> getInstructors() {
           ^
  符号:   类 List
  位置: 类 AcademicProgram
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R6_AcademicProgram_sample3\src\FJC.java:66: 错误: 找不到符号
    public void setInstructors(List<Instructor> instructors) {
                               ^
  符号:   类 List
  位置: 类 AcademicProgram
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R6_AcademicProgram_sample3\src\FJC.java:229: 错误: 找不到符号
    private List<Course> courses;
            ^
  符号:   类 List
  位置: 类 Instructor
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R6_AcademicProgram_sample3\src\FJC.java:312: 错误: 找不到符号
    public List<Course> getCourses() {
           ^
  符号:   类 List
  位置: 类 Instructor
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R6_AcademicProgram_sample3\src\FJC.java:316: 错误: 找不到符号
    public void setCourses(List<Course> courses) {
                           ^
  符号:   类 List
  位置: 类 Instructor
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R6_AcademicProgram_sample3\src\FJC.java:79: 错误: 找不到符号
    private List<String> days;
            ^
  符号:   类 List
  位置: 类 Course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R6_AcademicProgram_sample3\src\FJC.java:81: 错误: 找不到符号
    private List<Instructor> instructors;
            ^
  符号:   类 List
  位置: 类 Course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R6_AcademicProgram_sample3\src\FJC.java:82: 错误: 找不到符号
    private List<Student> students;
            ^
  符号:   类 List
  位置: 类 Course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R6_AcademicProgram_sample3\src\FJC.java:145: 错误: 找不到符号
    public List<String> getDays() {
           ^
  符号:   类 List
  位置: 类 Course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R6_AcademicProgram_sample3\src\FJC.java:149: 错误: 找不到符号
    public void setDays(List<String> days) {
                        ^
  符号:   类 List
  位置: 类 Course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R6_AcademicProgram_sample3\src\FJC.java:161: 错误: 找不到符号
    public List<Instructor> getInstructors() {
           ^
  符号:   类 List
  位置: 类 Course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R6_AcademicProgram_sample3\src\FJC.java:165: 错误: 找不到符号
    public void setInstructors(List<Instructor> instructors) {
                               ^
  符号:   类 List
  位置: 类 Course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R6_AcademicProgram_sample3\src\FJC.java:169: 错误: 找不到符号
    public List<Student> getStudents() {
           ^
  符号:   类 List
  位置: 类 Course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R6_AcademicProgram_sample3\src\FJC.java:173: 错误: 找不到符号
    public void setStudents(List<Student> students) {
                            ^
  符号:   类 List
  位置: 类 Course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R6_AcademicProgram_sample3\src\FJC.java:254: 错误: 找不到符号
            totalQuota += course.getMaxStudents() - course.getStudents().size();
                                ^
  符号:   方法 getMaxStudents()
  位置: 类型为Course的变量 course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R6_AcademicProgram_sample3\src\FJC.java:265: 错误: 找不到符号
            course.setMaxStudents(course.getMaxStudents() + amount);
                                        ^
  符号:   方法 getMaxStudents()
  位置: 类型为Course的变量 course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R6_AcademicProgram_sample3\src\FJC.java:275: 错误: 找不到符号
            course.setMaxStudents(course.getMaxStudents() - amount);
                                        ^
  符号:   方法 getMaxStudents()
  位置: 类型为Course的变量 course
24 个错误
=== END COMPILE LOG ===*/
