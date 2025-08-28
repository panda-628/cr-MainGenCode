// AcademicProgram.java
 class AcademicProgram {
    private List<Course> courses;

    public AcademicProgram() {
        this.courses = new ArrayList<>();
    }

    /**
     * Gets the total classroom capacity of all classrooms in the academic program.
     * @param none
     * @return the sum of all classroom capacities
     */
    public int getTotalClassroomCapacity() {
        int total = 0;
        for (Course course : courses) {
            total += course.getRoom().getCapacity();
        }
        return total;
    }

    /**
     * Gets the number of courses taught on a specific day.
     * @param day the day of the week as a String
     * @return the count of courses on that day
     */
    public int getCourseCountOnDay(String day) {
        int count = 0;
        for (Course course : courses) {
            if (Arrays.equals(course.courseDays, day)) {
                count++;
            }
        }
        return count;
    }

    /**
     * Calculates the average grade of students in a specific course.
     * @param courseCode the unique code of the course
     * @return the average grade
     */
    public double getAverageGradeInCourse(String courseCode) {
        List<Enrollment> enrollments = getEnrollmentsForCourse(courseCode);
        if (enrollments.isEmpty()) {
            return 0.0;
        }
        double sum = 0;
        int count = 0;
        for (Enrollment enrollment : enrollments) {
            sum += enrollment.getGrade();
            count++;
        }
        return sum / count;
    }

    // Helper methods for AcademicProgram
    private List<Course> getEnrollmentsForCourse(String courseCode) {
        List<Course> coursesList = new ArrayList<>();
        for (Course course : courses) {
            if (course.getCode().equals(courseCode)) {
                coursesList.add(course);
            }
        }
        return coursesList;
    }
}

// Course.java
 class Course {
    private String name;
    private String code;
    private Date startTime;
    private Date endTime;
    private String[] courseDays;
    private int quota;
    private int weeklyHours;
    private Classroom classroom;
    private Instructor instructor;

    public Course() {
        this.name = "";
        this.code = "";
        this.startTime = new Date();
        this.endTime = new Date();
        this.courseDays = new String[0];
        this.quota = 0;
        this.weeklyHours = 0;
        this.classroom = null;
        this.instructor = null;
    }

    /**
     * Gets the name of the course.
     * @return the course name
     */
    public String getName() {
        return name;
    }

    /**
     * Sets the name of the course.
     * @param name the new course name
     */
    public void setName(String name) {
        this.name = name;
    }

    // Similar methods for other fields

    /**
     * Gets the instructor of the course.
     * @return the instructor
     */
    public Instructor getInstructor() {
        return instructor;
    }

    /**
     * Sets the instructor of the course.
     * @param instructor the new instructor
     */
    public void setInstructor(Instructor instructor) {
        this.instructor = instructor;
    }

    /**
     * Gets the total number of enrolled students in the course.
     * @return the total number of students
     */
    public int getTotalEnrolledStudents() {
        int count = 0;
        for (Student student : getStudents()) {
            count++;
        }
        return count;
    }

    // Helper methods for Course
    private List<Student> getStudents() {
        List<Student> students = new ArrayList<>();
        for (Enrollment enrollment : enrolledStudents) {
            students.add(enrollment.getStudent());
        }
        return students;
    }
}

// Enrollment.java
 class Enrollment {
    private Student student;
    private Course course;
    private double grade;

    public Enrollment() {
        this.student = null;
        this.course = null;
        this.grade = 0;
    }

    /**
     * Adds a student to an enrollment.
     * @param student the student
     * @param course the course
     * @param grade the grade
     */
    public void addEnrollment(Student student, Course course, double grade) {
        this.student = student;
        this.course = course;
        this.grade = grade;
    }

    /**
     * Removes an enrollment of a student from a course.
     * @param student the student
     * @param course the course
     */
    public void removeEnrollment(Student student, Course course) {
        Enrollment enrollment = findEnrollment(student, course);
        if (enrollment != null) {
            enrollment.delete();
        }
    }

    /**
     * Updates the grade of a student in a course.
     * @param student the student
     * @param course the course
     * @param grade the new grade
     */
    public void updateGrade(double grade, Student student, Course course) {
        Enrollment enrollment = findEnrollment(student, course);
        if (enrollment != null) {
            enrollment.setGrade(grade);
        }
    }

    private void setGrade(double grade) {
        this.grade = grade;
    }

    private boolean findEnrollment(Student student, Course course) {
        for (Enrollment enrollment : enrolledStudents) {
            if (enrollment.getStudent().equals(student) && enrollment.getCourse().equals(course)) {
                return true;
            }
        }
        return false;
    }

    // Helper methods for Course
    private void delete() {
        enrolledStudents.clear();
    }

    public List<Enrollment> getEnrolledStudents() {
        return enrolledStudents;
    }
}

// Student.java
 class Student {
    private String enrolledIn;
    private boolean enrolled;

    public Student() {
        this.enrolledIn = "";
        this.enrolled = false;
    }

    /**
     * Enrolls a student in a course.
     * @param course the course
     */
    public void enrollInCourse(Course course) {
        Student existing = findEnrolledStudent(course);
        if (!existing) {
            enrolledIn = course.getCode();
            enrolled = true;
        }
    }

    /**
     * Drops a student from a course.
     * @param course the course
     */
    public void dropCourse(Course course) {
        if (enrolledIn.equals(course.getCode())) {
            enrolledIn = "";
            enrolled = false;
        }
    }

    private boolean findEnrolledStudent(Course course) {
        for (Student student : students) {
            if (student.getEnrolledIn().equals(course.getCode())) {
                return true;
            }
        }
        return false;
    }

    public List<Course> getCourses() {
        return courses;
    }
}

// Instructor.java
 class Instructor {
    private String name;
    private String surname;
    private String title;
    private String specialty;

    public Instructor() {
        this.name = "";
        this.surname = "";
        this.title = "";
        this.specialty = "";
    }

    /**
     * Gets the total number of enrolled students.
     * @return the total number of students
     */
    public int getTotalEnrolledStudents() {
        int count = 0;
        for (Course course : getCourses()) {
            count += course.getTotalEnrolledStudents();
        }
        return count;
    }

    /**
     * Sets the total number of enrolled students.
     * @param count the new number of students
     */
    public void setTotalEnrolledStudents(int count) {
        for (Course course : getCourses()) {
            course.setInstructor(this);
            course.setTotalEnrolledStudents(count);
        }
    }

    public List<Course> getCourses() {
        return courses;
    }

    public void setCourses(List<Course> courses) {
        this.courses = courses;
    }
}
/*=== COMPILE LOG ===
2025-06-29 03:17:56
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R6_AcademicProgram_sample5\src\FJC.java:3: 错误: 找不到符号
    private List<Course> courses;
            ^
  符号:   类 List
  位置: 类 AcademicProgram
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R6_AcademicProgram_sample5\src\FJC.java:57: 错误: 找不到符号
    private List<Course> getEnrollmentsForCourse(String courseCode) {
            ^
  符号:   类 List
  位置: 类 AcademicProgram
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R6_AcademicProgram_sample5\src\FJC.java:72: 错误: 找不到符号
    private Date startTime;
            ^
  符号:   类 Date
  位置: 类 Course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R6_AcademicProgram_sample5\src\FJC.java:73: 错误: 找不到符号
    private Date endTime;
            ^
  符号:   类 Date
  位置: 类 Course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R6_AcademicProgram_sample5\src\FJC.java:77: 错误: 找不到符号
    private Classroom classroom;
            ^
  符号:   类 Classroom
  位置: 类 Course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R6_AcademicProgram_sample5\src\FJC.java:139: 错误: 找不到符号
    private List<Student> getStudents() {
            ^
  符号:   类 List
  位置: 类 Course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R6_AcademicProgram_sample5\src\FJC.java:262: 错误: 找不到符号
    public List<Course> getCourses() {
           ^
  符号:   类 List
  位置: 类 Student
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R6_AcademicProgram_sample5\src\FJC.java:304: 错误: 找不到符号
    public List<Course> getCourses() {
           ^
  符号:   类 List
  位置: 类 Instructor
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R6_AcademicProgram_sample5\src\FJC.java:308: 错误: 找不到符号
    public void setCourses(List<Course> courses) {
                           ^
  符号:   类 List
  位置: 类 Instructor
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R6_AcademicProgram_sample5\src\FJC.java:215: 错误: 找不到符号
    public List<Enrollment> getEnrolledStudents() {
           ^
  符号:   类 List
  位置: 类 Enrollment
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R6_AcademicProgram_sample5\src\FJC.java:6: 错误: 找不到符号
        this.courses = new ArrayList<>();
                           ^
  符号:   类 ArrayList
  位置: 类 AcademicProgram
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R6_AcademicProgram_sample5\src\FJC.java:17: 错误: 找不到符号
            total += course.getRoom().getCapacity();
                           ^
  符号:   方法 getRoom()
  位置: 类型为Course的变量 course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R6_AcademicProgram_sample5\src\FJC.java:30: 错误: courseDays 在 Course 中是 private 访问控制
            if (Arrays.equals(course.courseDays, day)) {
                                    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R6_AcademicProgram_sample5\src\FJC.java:30: 错误: 找不到符号
            if (Arrays.equals(course.courseDays, day)) {
                ^
  符号:   变量 Arrays
  位置: 类 AcademicProgram
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R6_AcademicProgram_sample5\src\FJC.java:43: 错误: 找不到符号
        List<Enrollment> enrollments = getEnrollmentsForCourse(courseCode);
        ^
  符号:   类 List
  位置: 类 AcademicProgram
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R6_AcademicProgram_sample5\src\FJC.java:50: 错误: 找不到符号
            sum += enrollment.getGrade();
                             ^
  符号:   方法 getGrade()
  位置: 类型为Enrollment的变量 enrollment
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R6_AcademicProgram_sample5\src\FJC.java:58: 错误: 找不到符号
        List<Course> coursesList = new ArrayList<>();
        ^
  符号:   类 List
  位置: 类 AcademicProgram
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R6_AcademicProgram_sample5\src\FJC.java:58: 错误: 找不到符号
        List<Course> coursesList = new ArrayList<>();
                                       ^
  符号:   类 ArrayList
  位置: 类 AcademicProgram
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R6_AcademicProgram_sample5\src\FJC.java:60: 错误: 找不到符号
            if (course.getCode().equals(courseCode)) {
                      ^
  符号:   方法 getCode()
  位置: 类型为Course的变量 course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R6_AcademicProgram_sample5\src\FJC.java:83: 错误: 找不到符号
        this.startTime = new Date();
                             ^
  符号:   类 Date
  位置: 类 Course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R6_AcademicProgram_sample5\src\FJC.java:84: 错误: 找不到符号
        this.endTime = new Date();
                           ^
  符号:   类 Date
  位置: 类 Course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R6_AcademicProgram_sample5\src\FJC.java:140: 错误: 找不到符号
        List<Student> students = new ArrayList<>();
        ^
  符号:   类 List
  位置: 类 Course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R6_AcademicProgram_sample5\src\FJC.java:140: 错误: 找不到符号
        List<Student> students = new ArrayList<>();
                                     ^
  符号:   类 ArrayList
  位置: 类 Course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R6_AcademicProgram_sample5\src\FJC.java:141: 错误: 找不到符号
        for (Enrollment enrollment : enrolledStudents) {
                                     ^
  符号:   变量 enrolledStudents
  位置: 类 Course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R6_AcademicProgram_sample5\src\FJC.java:142: 错误: 找不到符号
            students.add(enrollment.getStudent());
                                   ^
  符号:   方法 getStudent()
  位置: 类型为Enrollment的变量 enrollment
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R6_AcademicProgram_sample5\src\FJC.java:300: 错误: 找不到符号
            course.setTotalEnrolledStudents(count);
                  ^
  符号:   方法 setTotalEnrolledStudents(int)
  位置: 类型为Course的变量 course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R6_AcademicProgram_sample5\src\FJC.java:305: 错误: 找不到符号
        return courses;
               ^
  符号:   变量 courses
  位置: 类 Instructor
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R6_AcademicProgram_sample5\src\FJC.java:309: 错误: 找不到符号
        this.courses = courses;
            ^
  符号: 变量 courses
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R6_AcademicProgram_sample5\src\FJC.java:235: 错误: 不兼容的类型: boolean无法转换为Student
        Student existing = findEnrolledStudent(course);
                                              ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R6_AcademicProgram_sample5\src\FJC.java:236: 错误: 一元运算符 '!' 的操作数类型Student错误
        if (!existing) {
            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R6_AcademicProgram_sample5\src\FJC.java:237: 错误: 找不到符号
            enrolledIn = course.getCode();
                               ^
  符号:   方法 getCode()
  位置: 类型为Course的变量 course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R6_AcademicProgram_sample5\src\FJC.java:247: 错误: 找不到符号
        if (enrolledIn.equals(course.getCode())) {
                                    ^
  符号:   方法 getCode()
  位置: 类型为Course的变量 course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R6_AcademicProgram_sample5\src\FJC.java:254: 错误: 找不到符号
        for (Student student : students) {
                               ^
  符号:   变量 students
  位置: 类 Student
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R6_AcademicProgram_sample5\src\FJC.java:255: 错误: 找不到符号
            if (student.getEnrolledIn().equals(course.getCode())) {
                       ^
  符号:   方法 getEnrolledIn()
  位置: 类型为Student的变量 student
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R6_AcademicProgram_sample5\src\FJC.java:255: 错误: 找不到符号
            if (student.getEnrolledIn().equals(course.getCode())) {
                                                     ^
  符号:   方法 getCode()
  位置: 类型为Course的变量 course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R6_AcademicProgram_sample5\src\FJC.java:263: 错误: 找不到符号
        return courses;
               ^
  符号:   变量 courses
  位置: 类 Student
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R6_AcademicProgram_sample5\src\FJC.java:178: 错误: 不兼容的类型: boolean无法转换为Enrollment
        Enrollment enrollment = findEnrollment(student, course);
                                              ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R6_AcademicProgram_sample5\src\FJC.java:191: 错误: 不兼容的类型: boolean无法转换为Enrollment
        Enrollment enrollment = findEnrollment(student, course);
                                              ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R6_AcademicProgram_sample5\src\FJC.java:202: 错误: 找不到符号
        for (Enrollment enrollment : enrolledStudents) {
                                     ^
  符号:   变量 enrolledStudents
  位置: 类 Enrollment
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R6_AcademicProgram_sample5\src\FJC.java:203: 错误: 找不到符号
            if (enrollment.getStudent().equals(student) && enrollment.getCourse().equals(course)) {
                          ^
  符号:   方法 getStudent()
  位置: 类型为Enrollment的变量 enrollment
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R6_AcademicProgram_sample5\src\FJC.java:203: 错误: 找不到符号
            if (enrollment.getStudent().equals(student) && enrollment.getCourse().equals(course)) {
                                                                     ^
  符号:   方法 getCourse()
  位置: 类型为Enrollment的变量 enrollment
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R6_AcademicProgram_sample5\src\FJC.java:212: 错误: 找不到符号
        enrolledStudents.clear();
        ^
  符号:   变量 enrolledStudents
  位置: 类 Enrollment
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R6_AcademicProgram_sample5\src\FJC.java:216: 错误: 找不到符号
        return enrolledStudents;
               ^
  符号:   变量 enrolledStudents
  位置: 类 Enrollment
43 个错误
=== END COMPILE LOG ===*/
