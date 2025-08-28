import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Represents an academic program containing multiple courses.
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

    /**
     * Calculate the total capacity of all classrooms used in the Academic Program.
     * @return Total capacity of classrooms.
     */
    public int totalClassroomCapacity() {
        int totalCapacity = 0;
        for (Course course : courses) {
            totalCapacity += course.getClassroom().getCapacity();
        }
        return totalCapacity;
    }

    /**
     * Find the total number of courses in an Academic Program that are taught on a given day.
     * @param day The day of the week for which to count courses.
     * @return The number of courses on the specified day.
     */
    public int coursesOnSpecificDay(String day) {
        int count = 0;
        for (Course course : courses) {
            if (course.getDays().contains(day)) {
                count++;
            }
        }
        return count;
    }
}

/**
 * Represents a course in an academic program.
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

public Course() {
        this.instructors = new ArrayList<>();
        this.students = new ArrayList<>();
    }
    public Course(String name, String code, String startTime, String endTime, List<String> days, Classroom classroom) {
        this.name = name;
        this.code = code;
        this.startTime = startTime;
        this.endTime = endTime;
        this.days = days;
        this.classroom = classroom;
        this.instructors = new ArrayList<>();
        this.students = new ArrayList<>();
    }

    // Getters and Setters
    // ...

    /**
     * Calculate the average grade of students enrolled in this course.
     * @return The average grade of the students.
     */
    public double averageStudentGrade() {
        if (students.isEmpty()) return 0.0;

        double totalGrade = 0.0;
        for (Student student : students) {
            totalGrade += student.getGrade(); // Assuming Student has a method getGrade()
        }
        return totalGrade / students.size();
    }

    public Classroom getClassroom() {
        return classroom;
    }

    public void setClassroom(Classroom classroom) {
        this.classroom = classroom;
    }

    public List<String> getDays() {
        return days;
    }

    public void setDays(List<String> days) {
        this.days = days;
    }

    public void addInstructor(Instructor instructor) {
        if (!instructors.contains(instructor)) {
            instructors.add(instructor);
            instructor.addCourse(this);
        }
    }

    public void addStudent(Student student) {
        if (!students.contains(student)) {
            students.add(student);
            student.addCourse(this);
        }
    }

    // Other methods...
}

/**
 * Represents a classroom in the academic program.
 */
class Classroom {
    private String id;
    private int capacity;
    private int floor;
    private String block;

public Classroom() {
    }
    public Classroom(String id, int capacity, int floor, String block) {
        this.id = id;
        this.capacity = capacity;
        this.floor = floor;
        this.block = block;
    }

    // Getters and Setters
    // ...
}

/**
 * Represents an instructor in the academic program.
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

    // Getters and Setters
    // ...

    /**
     * Calculate the total number of students enrolled in all courses of this instructor.
     * @return The total number of students.
     */
    public int totalStudentsInCourses() {
        int totalStudents = 0;
        for (Course course : courses) {
            totalStudents += course.students.size(); // Assuming Course has a field 'students'
        }
        return totalStudents;
    }

    /**
     * Calculate the remaining quota for all courses of this instructor.
     * @return The remaining quota.
     */
    public int remainingQuota() {
        int remaining = 0;
        for (Course course : courses) {
            remaining += (course.getClassroom().getCapacity() - course.students.size());
        }
        return remaining;
    }
}

/**
 * Represents a student in the academic program.
 */
class Student {
    private String name;
    private String surname;
    private Map<Course, Double> courseGrades; // Course and corresponding grade

public Student() {
        this.courseGrades = new HashMap<>();
    }
    public Student(String name, String surname) {
        this.name = name;
        this.surname = surname;
        this.courseGrades = new HashMap<>();
    }

    // Getters and Setters
    // ...

    /**
     * Add a course for this student and associate a grade.
     * @param course The course to add.
     * @param grade The grade in that course.
     */
    public void addCourse(Course course, double grade) {
        courseGrades.put(course, grade);
        course.addStudent(this);
    }

    /**
     * Get the grade of the student in a specific course.
     * @return The grade in the course.
     */
    public double getGrade() {
        // For simplicity, return the average of all grades
        if (courseGrades.isEmpty()) return 0.0;
        double total = 0.0;
        for (double grade : courseGrades.values()) {
            total += grade;
        }
        return total / courseGrades.size();
    }
}
/*=== COMPILE LOG ===
2025-06-30 11:12:17
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_081711_gpt-4o-mini\R6_AcademicProgram_sample4\src\FJC.java:31: 错误: 找不到符号
            totalCapacity += course.getClassroom().getCapacity();
                                                  ^
  符号:   方法 getCapacity()
  位置: 类 Classroom
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_081711_gpt-4o-mini\R6_AcademicProgram_sample4\src\FJC.java:112: 错误: 找不到符号
            instructor.addCourse(this);
                      ^
  符号:   方法 addCourse(Course)
  位置: 类型为Instructor的变量 instructor
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_081711_gpt-4o-mini\R6_AcademicProgram_sample4\src\FJC.java:119: 错误: 无法将类 Student中的方法 addCourse应用到给定类型;
            student.addCourse(this);
                   ^
  需要: Course,double
  找到:    Course
  原因: 实际参数列表和形式参数列表长度不同
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_081711_gpt-4o-mini\R6_AcademicProgram_sample4\src\FJC.java:174: 错误: students 在 Course 中是 private 访问控制
            totalStudents += course.students.size(); // Assuming Course has a field 'students'
                                   ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_081711_gpt-4o-mini\R6_AcademicProgram_sample4\src\FJC.java:186: 错误: 找不到符号
            remaining += (course.getClassroom().getCapacity() - course.students.size());
                                               ^
  符号:   方法 getCapacity()
  位置: 类 Classroom
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_081711_gpt-4o-mini\R6_AcademicProgram_sample4\src\FJC.java:186: 错误: students 在 Course 中是 private 访问控制
            remaining += (course.getClassroom().getCapacity() - course.students.size());
                                                                      ^
6 个错误
=== END COMPILE LOG ===*/
