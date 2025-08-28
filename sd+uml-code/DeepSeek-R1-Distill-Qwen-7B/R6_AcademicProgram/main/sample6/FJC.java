package academic_program;

import java.util.*;

/**
 * Represents an academic program with courses, instructors, and students.
 */
 class AcademicProgram {
    private List<Course> courses;

    public AcademicProgram() {
        this.courses = new ArrayList<>();
    }

    /**
     * Gets the total classroom capacity.
     * @return The total capacity of all classrooms used in the academic program.
     */
    public int getTotalClassroomCapacity() {
        int total = 0;
        for (Classroom classroom : getClassrooms()) {
            total += classroom.capacity;
        }
        return total;
    }

    /**
     * Gets the number of students enrolled in all courses of a specific instructor.
     * @param instructor The instructor whose courses to count.
     * @return The total number of students.
     */
    public int getInstructorEnrolledStudents(Instructor instructor) {
        int count = 0;
        for (Course course : instructor.getCourses()) {
            count += course.getEnrolledStudents();
        }
        return count;
    }

    /**
     * Gets the average grade of students in a specific course.
     * @param course The course for which to calculate the average grade.
     * @return The average grade of students in the course.
     */
    public double averageStudentGrade(Course course) {
        List<Student> students = new ArrayList<>();
        for (Enrollment enrollment : course.getEnrollments()) {
            students.add(enrollment.getStudent());
        }
        if (students.isEmpty()) {
            throw new IllegalArgumentException("No students enrolled in the course.");
        }
        double sum = 0;
        for (Student student : students) {
            sum += student.getGrade();
        }
        return sum / students.size();
    }

    /**
     * Gets the number of courses taught on a specific day.
     * @param day The day to check.
     * @return The number of courses taught on the specified day.
     */
    public int getCourseCountOnDay(String day) {
        int count = 0;
        for (Course course : courses) {
            if (contains(course.courseDays(), day)) {
                count++;
            }
        }
        return count;
    }

    /**
     * Adds a new course to the academic program.
     * @param course The course to add.
     */
    public void addCourse(Course course) {
        courses.add(course);
    }

    /**
     * Removes a course from the academic program.
     * @param course The course to remove.
     */
    public void removeCourse(Course course) {
        courses.remove(course);
    }

    /**
     * Gets all classrooms used in the academic program.
     * @return A list of classrooms.
     */
    public List<Classroom> getClassrooms() {
        return new ArrayList<>(getClassrooms());
    }

    /**
     * Gets all courses used in the academic program.
     * @return A list of courses.
     */
    public List<Course> getCourses() {
        return new ArrayList<>(courses);
    }

    /**
     * Gets all instructors associated with the academic program.
     * @return A list of instructors.
     */
    public List"Instructor> getInstructors() {
        return new ArrayList<>(getInstructors());
    }

    /**
     * Adds a student to a course.
     * @param student The student to add.
     * @param course The course to add the student to.
     */
    public void addStudentToCourse(Student student, Course course) {
        Enrollment enrollment = new Enrollment();
        enrollment.setStudent(student);
        enrollment.setCourse(course);
        course.addEnrollment(enrollment);
    }

    /**
     * Removes a student from a course.
     * @param student The student to remove.
     * @param course The course to remove the student from.
     */
    public void removeStudentFromCourse(Student student, Course course) {
        Enrollment enrollment = getEnrollmentByStudentAndCourse(student, course);
        if (enrollment != null) {
            enrollment.remove();
            course.removeEnrollment(enrollment);
        }
    }

    /**
     * Gets the number of enrolled students in a course.
     * @param course The course to check.
     * @return The number of enrolled students.
     */
    public int getEnrolledStudents(Course course) {
        return course.getEnrolledStudents();
    }

    /**
     * Gets the remaining quota in a course.
     * @param course The course to check.
     * @return The remaining quota.
     */
    public int getRemainingQuota(Course course) {
        return course.getRemainingQuota();
    }

    /**
     * Sets the remaining quota in a course.
     * @param course The course whose quota to set.
     * @param amount The amount to adjust by.
     */
    public void setRemainingQuota(Course course, int amount) {
        course.setRemainingQuota(amount);
    }

    /**
     * Gets all classrooms in the academic program.
     * @return A list of classrooms.
     */
    private List<Classroom> classrooms;

    public void setClassrooms(List<Classroom> classrooms) {
        this.classrooms = classrooms;
    }

    /**
     * Gets the classrooms associated with a course.
     * @param course The course to get classrooms from.
     * @return A list of classrooms for the course.
     */
    public List<Classroom> getClassroomsForCourse(Course course) {
        return course.getClassrooms();
    }
}

/**
 * Represents a course with various attributes and methods.
 */
 class Course {
    private String name;
    private String code;
    private Date startTime;
    private Date endTime;
    private String[] courseDays;
    private int quota;
    private int weeklyHours;
    private Classroom classroom;

    public Course(String name, String code, Date startTime, Date endTime, String[] courseDays, int quota, int weeklyHours, Classroom classroom) {
        this.name = name;
        this.code = code;
        this.startTime = startTime;
        this.endTime = endTime;
        this.courseDays = courseDays;
        this.quota = quota;
        this.weeklyHours = weeklyHours;
        this.classroom = classroom;
    }

    /**
     * Increases the course's quota by a specified amount.
     * @param amount The amount to increase by.
     */
    public void increaseQuotaBy(int amount) {
        this.quota += amount;
    }

    /**
     * Decreases the course's quota by a specified amount.
     * @param amount The amount to decrease by.
     */
    public void decreaseQuotaBy(int amount) {
        this.quota -= amount;
    }

    /**
     * Changes the weekly hours of the course.
     * @param amount The new weekly hours.
     */
    public void changeWeeklyHours(int amount) {
        this.weeklyHours = amount;
    }

    /**
     * Changes the course days of the course.
     * @param newDays The new days.
     */
    public void changeCourseDays(String[] newDays) {
        this.courseDays = newDays;
    }

    /**
     * Gets the name of the course.
     * @return The name.
     */
    public String getName() {
        return name;
    }

    /**
     * Gets the code of the course.
     * @return The code.
     */
    public String getCode() {
        return code;
    }

    /**
     * Gets the start time of the course.
     * @return The start time.
     */
    public Date getStartTime() {
        return startTime;
    }

    /**
     * Gets the end time of the course.
     * @return The end time.
     */
    public Date getEndTime() {
        return endTime;
    }

    /**
     * Gets the days of the course.
     * @return The days.
     */
    public String[] getCourseDays() {
        return courseDays;
    }

    /**
     * Gets the classroom of the course.
     * @return The classroom.
     */
    public Classroom getClassroom() {
        return classroom;
    }

    /**
     * Sets the name of the course.
     * @param name The new name.
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Sets the code of the course.
     * @param code The new code.
     */
    public void setCode(String code) {
        this.code = code;
    }

    /**
     * Sets the start time of the course.
     * @param time The new start time.
     */
    public void setStartTime(Date time) {
        this.startTime = time;
    }

    /**
     * Sets the end time of the course.
     * @param time The new end time.
     */
    public void setEndTime(Date time) {
        this.endTime = time;
    }

    /**
     * Sets the days of the course.
     * @param days The new days.
     */
    public void setCourseDays(String[] days) {
        this.courseDays = days;
    }

    /**
     * Sets the classroom of the course.
     * @param classroom The new classroom.
     */
    public void setClassroom(Classroom classroom) {
        this.classroom = classroom;
    }

    /**
     * Gets the quota of the course.
     * @return The quota.
     */
    public int getQuota() {
        return quota;
    }

    /**
     * Gets the weekly hours of the course.
     * @return The weekly hours.
     */
    public int getWeeklyHours() {
        return weeklyHours;
    }
}

/**
 * Represents a classroom with its attributes.
 */
 class Classroom {
    private String id;
    private int capacity;
    private String floor;
    private String block;

    public Classroom(String id, int capacity, String floor, String block) {
        this.id = id;
        this.capacity = capacity;
        this.floor = floor;
        this.block = block;
    }

    /**
     * Gets the id of the classroom.
     * @return The id.
     */
    public String getId() {
        return id;
    }

    /**
     * Gets the capacity of the classroom.
     * @return The capacity.
     */
    public int getCapacity() {
        return capacity;
    }

    /**
     * Gets the floor of the classroom.
     * @return The floor.
     */
    public String getFloor() {
        return floor;
    }

    /**
     * Gets the block of the classroom.
     * @return The block.
     */
    public String getBlock() {
        return block;
    }

    /**
     * Sets the id of the classroom.
     * @param id The new id.
     */
    public void setId(String id) {
        this.id = id;
    }

    /**
     * Sets the capacity of the classroom.
     * @param capacity The new capacity.
     */
    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    /**
     * Sets the floor of the classroom.
     * @param floor The new floor.
     */
    public void setFloor(String floor) {
        this.floor = floor;
    }

    /**
     * Sets the block of the classroom.
     * @param block The new block.
     */
    public void setBlock(String block) {
        this.block = block;
    }
}

/**
 * Represents an instructor with their attributes.
 */
 class Instructor {
    private String name;
    private String surname;
    private String title;
    private String specialty;

    public Instructor(String name, String surname, String title, String specialty) {
        this.name = name;
        this.surname = surname;
        this.title = title;
        this.specialty = specialty;
    }

    /**
     * Gets the name of the instructor.
     * @return The name.
     */
    public String getName() {
        return name;
    }

    /**
     * Gets the surname of the instructor.
     * @return The surname.
     */
    public String getSurname() {
        return surname;
    }

    /**
     * Gets the title of the instructor.
     * @return The title.
     */
    public String getTitle() {
        return title;
    }

    /**
     * Gets the specialty of the instructor.
     * @return The specialty.
     */
    public String getSpecialty() {
        return specialty;
    }

    /**
     * Sets the name of the instructor.
     * @param name The new name.
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Sets the surname of the instructor.
     * @param surname The new surname.
     */
    public void setSurname(String surname) {
        this.surname = surname;
    }

    /**
     * Sets the title of the instructor.
     * @param title The new title.
     */
    public void setTitle(String title) {
        this.title = title;
    }

    /**
     * Sets the specialty of the instructor.
     * @param specialty The new specialty.
     */
    public void setSpecialty(String specialty) {
        this.specialty = specialty;
    }
}

/**
 * Represents a student with their attributes.
 */
 class Student {
    private String enrolledInCourse;
    private String grade;

    public Student(String enrolledInCourse, String grade) {
        this.enrolledInCourse = enrolledInCourse;
        this.grade = grade;
    }

    /**
     * Gets the enrolled course of the student.
     * @return The course.
     */
    public String getEnrolledInCourse() {
        return enrolledInCourse;
    }

    /**
     * Gets the grade of the student.
     * @return The grade.
     */
    public String getGrade() {
        return grade;
    }

    /**
     * Sets the enrolled course of the student.
     * @param course The course.
     */
    public void setEnrolledInCourse(String course) {
        this.enrolledInCourse = course;
    }

    /**
     * Sets the grade of the student.
     * @param grade The grade.
     */
    public void setGrade(String grade) {
        this.grade = grade;
    }
}

/**
 * Represents an enrollment between a student and a course.
 */
 class Enrollment {
    private Student student;
    private Course course;
    private double grade;

    public Enrollment(double grade, Student student, Course course) {
        this.student = student;
        this.course = course;
        this.grade = grade;
    }

    /**
     * Gets the student in the enrollment.
     * @return The student.
     */
    public Student getStudent() {
        return student;
    }

    /**
     * Gets the course in the enrollment.
     * @return The course.
     */
    public Course.getCourse() {
        return course;
    }

    /**
     * Gets the grade of the enrollment.
     * @return The grade.
     */
    public double getGrade() {
        return grade;
    }

    /**
     * Sets the student in the enrollment.
     * @param student The student.
     */
    public void setStudent(Student student) {
        this.student = student;
    }

    /**
     * Sets the course in the enrollment.
     * @param course The course.
     */
    public void setCourse(Course course) {
        this.course = course;
    }

    /**
     * Sets the grade of the enrollment.
     * @param grade The grade.
     */
    public void setGrade(double grade) {
        this.grade = grade;
    }
}

/**
 * Tracks the number of enrolled students in a course.
 */
private class EnrolledStudents extends ArrayList<Student> {
    public EnrolledStudents() {
        super();
    }

    /**
     * Adds a student to the enrolled students.
     * @param student The student to add.
     */
    public void add(Student student) {
        super.add(student);
    }

    /**
     * Removes a student from the enrolled students.
     * @param student The student to remove.
     */
    public void remove(Student student) {
        super.remove(student);
    }

    /**
     * Gets the number of enrolled students.
     * @return The number of students.
     */
    public int size() {
        return super.size();
    }
}
/*=== COMPILE LOG ===
2025-06-29 03:18:09
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R6_AcademicProgram_sample6\src\FJC.java:111: 错误: 未结束的字符串文字
    public List"Instructor> getInstructors() {
               ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R6_AcademicProgram_sample6\src\FJC.java:112: 错误: 非法的类型开始
        return new ArrayList<>(getInstructors());
                             ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R6_AcademicProgram_sample6\src\FJC.java:112: 错误: 需要<标识符>
        return new ArrayList<>(getInstructors());
                              ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R6_AcademicProgram_sample6\src\FJC.java:112: 错误: 需要<标识符>
        return new ArrayList<>(getInstructors());
                                             ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R6_AcademicProgram_sample6\src\FJC.java:120: 错误: 隐式声明的类 是预览功能，默认情况下禁用。
    public void addStudentToCourse(Student student, Course course) {
           ^
  （请使用 --enable-preview 以启用 隐式声明的类）
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R6_AcademicProgram_sample6\src\FJC.java:185: 错误: 需要 class、interface、enum 或 record
}
^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R6_AcademicProgram_sample6\src\FJC.java:589: 错误: 需要<标识符>
    public Course.getCourse() {
                           ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R6_AcademicProgram_sample6\src\FJC.java:1: 错误: 隐式声明的类不应有程序包声明
package academic_program;
^
8 个错误
=== END COMPILE LOG ===*/
