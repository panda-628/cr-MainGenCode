import java.util.ArrayList;
import java.util.List;

 class Student {
    private String id;
    private String name;
    private boolean isFullTime;
    private List<Course> enrolledCourses;

public Student() {
        this.enrolledCourses = new ArrayList<>();
    }
    public Student(String id, String name, boolean isFullTime) {
        this.id = id;
        this.name = name;
        this.isFullTime = isFullTime;
        this.enrolledCourses = new ArrayList<>();
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getId() {
        return id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setIsFullTime(boolean isFullTime) {
        this.isFullTime = isFullTime;
    }

    public boolean isFullTime() {
        return isFullTime;
    }

    public List<Course> getEnrolledCourses() {
        return enrolledCourses;
    }

    /**
     * Enroll a student in a course.
     * @param courseId the ID of the course to enroll in
     * @param student the student to enroll
     * @throws IllegalArgumentException if the student is full-time or the course is full
     */
    public boolean enroll(String courseId, Student student) throws IllegalArgumentException {
        return canEnroll(student) && canEnrollCourse(courseId);
    }

    private boolean canEnrollStudent(Student student) {
        return !student.isFullTime();
    }

    private boolean canEnrollCourse(String courseId) {
        // Assuming that checking if course is full is done elsewhere
        return true; // Course is not full yet
    }

    public void dropCourse(String courseId, Student student) throws IllegalArgumentException {
        // Check if drop date is within the first two weeks
        // Assuming dropDate is managed elsewhere
        return true;
    }
}

 class Course {
    private String id;
    private String name;
    private boolean type;
    private int enrolledStudents;
    private int seatsLeft;
    private List<Student> enrolledStudentsList;

public Course() {
        this.enrolledStudents = 0;
        this.enrolledStudentsList = new ArrayList<>();
    }
    public Course(String id, String name, boolean type) {
        this.id = id;
        this.name = name;
        this.type = type;
        this.enrolledStudents = 0;
        this.seatsLeft = 5; // Maximum seats per course
        this.enrolledStudentsList = new ArrayList<>();
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getId() {
        return id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setType(boolean type) {
        this.type = type;
    }

    public boolean isType() {
        return type;
    }

    public int getEnrolledStudents() {
        return enrolledStudents;
    }

    public void addStudent(Student student) {
        if (seatsLeft > 0) {
            seatsLeft--;
            enrolledStudents++;
            enrolledStudentsList.add(student);
        }
    }

    public void removeStudent(Student student) {
        enrolledStudents--;
        seatsLeft++;
        enrolledStudentsList.remove(student);
    }

    public boolean canEnroll(String courseId) {
        // Course is not full yet
        return seatsLeft > 0;
    }

    public boolean canDrop(String courseId, Student student) {
        // Assuming drop date is within first two weeks
        return true;
    }

    public void dropStudent(String courseId, Student student) {
        // Remove the student from the course
        if (courseId.equals(courseId) && !enrolledStudentsList.contains(student)) {
            // Remove from list
            enrolledStudentsList.remove(student);
            // Decrease enrolled count
            enrolledStudents--;
            // If course is full, set seats back to 5
            if (enrolledStudents == 0) {
                seatsLeft = 5;
            }
        }
    }

    public int getEnrolledStudentsByType() {
        int fullTime = 0;
        int partTime = 0;
        for (Student student : enrolledStudentsList) {
            if (student.isFullTime()) {
                fullTime++;
            } else {
                partTime++;
            }
        }
        return new int[]{fullTime, partTime};
    }

    public void addCourse(String courseId, Course course) {
        // Add the course to the university
        // Notify all students if any
        for (Student student : enrolledStudentsList) {
            student.enroll(courseId);
        }
        // Assuming the university has a list to manage courses
    }

    public boolean removeCourse(String courseId) {
        // Remove the course from the university
        // Remove from all enrolled students
        for (Student student : enrolledStudentsList) {
            student.dropCourse(courseId);
        }
    }
}

 class University {
    private List<Course> courses;
    private List<Student> students;

    public University() {
        this.courses = new ArrayList<>();
        this.students = new ArrayList<>();
    }

    public void enrollStudent(String courseId, Student student) throws IllegalArgumentException {
        if (student.getIsFullTime()) {
            throw new IllegalArgumentException("Full-time students cannot be enrolled.");
        }

        for (Course course : courses) {
            if (course.canEnrollStudent(student)) {
                course.addStudent(student);
                return;
            }
        }
        throw new IllegalArgumentException("Student cannot be enrolled as all courses are full.");
    }

    public void dropCourse(String courseId, Student student) throws IllegalArgumentException {
        if (!canDropCourse(courseId, student)) {
            throw new IllegalArgumentException("Drop date is not within the first two weeks.");
        }

        for (Course course : courses) {
            if (course.getEnrolledStudentList().contains(student)) {
                course.removeStudent(student);
                return;
            }
        }
        throw new IllegalArgumentException("Student cannot drop the course as it does not exist.");
    }

    public void addCourse(String courseId, Course course) throws IllegalArgumentException {
        if (course.getCourses().contains(course)) {
            throw new IllegalArgumentException("Course already exists.");
        }

        course.addStudents();
        for (Student student : course.getEnrolledStudentsList()) {
            student.enroll(courseId);
        }
    }

    public int[] countStudentsByCourseType(String courseId) {
        Course course = getCourseById(courseId);
        if (course == null) {
            return new int[0];
        }
        return course.getEnrolledStudentsByType();
    }

    public int[] countCoursesByType() {
        int[] result = new int[2];
        for (Course course : courses) {
            result[course.getType() ? 1 : 0]++;
        }
        return result;
    }

    private boolean canDropCourse(String courseId, Student student) {
        // Assuming that the current semester opening date is a fixed date
        // Check if drop date is within the first two weeks
        // Implementation depends on how dates are managed
        return true;
    }

    private Course getCourseById(String courseId) {
        return courses.get(0);
    }
}
/*=== COMPILE LOG ===
2025-06-29 18:09:59
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\UES_sample3\src\FJC.java:52: 错误: 找不到符号
        return canEnroll(student) && canEnrollCourse(courseId);
               ^
  符号:   方法 canEnroll(Student)
  位置: 类 Student
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\UES_sample3\src\FJC.java:67: 错误: 不兼容的类型: 意外的返回值
        return true;
               ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\UES_sample3\src\FJC.java:164: 错误: 不兼容的类型: int[]无法转换为int
        return new int[]{fullTime, partTime};
               ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\UES_sample3\src\FJC.java:171: 错误: 无法将类 Student中的方法 enroll应用到给定类型;
            student.enroll(courseId);
                   ^
  需要: String,Student
  找到:    String
  原因: 实际参数列表和形式参数列表长度不同
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\UES_sample3\src\FJC.java:180: 错误: 无法将类 Student中的方法 dropCourse应用到给定类型;
            student.dropCourse(courseId);
                   ^
  需要: String,Student
  找到:    String
  原因: 实际参数列表和形式参数列表长度不同
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\UES_sample3\src\FJC.java:195: 错误: 找不到符号
        if (student.getIsFullTime()) {
                   ^
  符号:   方法 getIsFullTime()
  位置: 类型为Student的变量 student
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\UES_sample3\src\FJC.java:200: 错误: 找不到符号
            if (course.canEnrollStudent(student)) {
                      ^
  符号:   方法 canEnrollStudent(Student)
  位置: 类型为Course的变量 course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\UES_sample3\src\FJC.java:214: 错误: 找不到符号
            if (course.getEnrolledStudentList().contains(student)) {
                      ^
  符号:   方法 getEnrolledStudentList()
  位置: 类型为Course的变量 course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\UES_sample3\src\FJC.java:223: 错误: 找不到符号
        if (course.getCourses().contains(course)) {
                  ^
  符号:   方法 getCourses()
  位置: 类型为Course的变量 course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\UES_sample3\src\FJC.java:227: 错误: 找不到符号
        course.addStudents();
              ^
  符号:   方法 addStudents()
  位置: 类型为Course的变量 course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\UES_sample3\src\FJC.java:228: 错误: 找不到符号
        for (Student student : course.getEnrolledStudentsList()) {
                                     ^
  符号:   方法 getEnrolledStudentsList()
  位置: 类型为Course的变量 course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\UES_sample3\src\FJC.java:229: 错误: 无法将类 Student中的方法 enroll应用到给定类型;
            student.enroll(courseId);
                   ^
  需要: String,Student
  找到:    String
  原因: 实际参数列表和形式参数列表长度不同
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\UES_sample3\src\FJC.java:238: 错误: 不兼容的类型: int无法转换为int[]
        return course.getEnrolledStudentsByType();
                                               ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\UES_sample3\src\FJC.java:244: 错误: 找不到符号
            result[course.getType() ? 1 : 0]++;
                         ^
  符号:   方法 getType()
  位置: 类型为Course的变量 course
14 个错误
=== END COMPILE LOG ===*/
