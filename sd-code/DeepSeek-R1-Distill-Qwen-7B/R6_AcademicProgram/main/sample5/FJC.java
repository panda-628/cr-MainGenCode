import java.util.ArrayList;
import java.util.List;

 class AcademicProgram {
    private List<Course> courses;
    private List<Room> classrooms;

public AcademicProgram() {
    }
    public AcademicProgram(List<Course> courses, List<Room> classrooms) {
        this.courses = courses;
        this.classrooms = classrooms;
    }

    public List<Course> getCourses() {
        return courses;
    }

    public void addCourse(Course course) {
        courses.add(course);
    }

    public List<Course> getCourses() {
        return courses;
    }

    public void removeCourse(Course course) {
        courses.remove(course);
    }

    public List<Room> getClassrooms() {
        return classrooms;
    }

    public void addClassroom(Room classroom) {
        classrooms.add(classroom);
    }

    public List<Room> getClassrooms() {
        return classrooms;
    }

    public int getTotalClassroomCapacity() {
        int total = 0;
        for (Room room : classrooms) {
            total += room.capacity;
        }
        return total;
    }

    public int countCoursesOnDay(int day) {
        int count = 0;
        for (Course course : courses) {
            if (course.isScheduledOn(day)) {
                count++;
            }
        }
        return count;
    }
}

 class Course {
    private String name;
    private String code;
    private Date start;
    private Date end;
    private Set<Integer> days;
    private Instructor instructor;
    private List<Student> students;
    private Room classroom;

public Course() {
        this.students = new ArrayList<>();
    }
    public Course(String name, String code, Date start, Date end, Set<Integer> days, Instructor instructor, Room classroom) {
        this.name = name;
        this.code = code;
        this.start = start;
        this.end = end;
        this.days = days;
        this.instructor = instructor;
        this.classroom = classroom;
        this.students = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public String getCode() {
        return code;
    }

    public Date getStart() {
        return start;
    }

    public Date getEnd() {
        return end;
    }

    public Set<Integer> getDays() {
        return days;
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

    public void addStudent(Student student) {
        this.students.add(student);
    }

    public boolean isScheduledOn(int day) {
        return days.contains(day);
    }

    public int getCapacity() {
        return classroom.capacity;
    }

    public void setStudents(List<Student> students) {
        this.students = students;
    }

    public double getAverageGrade() {
        if (getStudents().isEmpty()) {
            return 0.0;
        }
        double sum = 0.0;
        for (Student student : getStudents()) {
            sum += student.getGrade();
        }
        return sum / getStudents().size();
    }
}

 class Instructor {
    private String name;
    private String surname;
    private String title;
    private String specialty;

public Instructor() {
    }
    public Instructor(String name, String surname, String title, String specialty) {
        this.name = name;
        this.surname = surname;
        this.title = title;
        this.specialty = specialty;
    }

    public String getName() {
        return name;
    }

    public String getSurname() {
        return surname;
    }

    public String getTitle() {
        return title;
    }

    public String getSpecialty() {
        return specialty;
    }

    public void addCourse(Course course) {
        this.courses.add(course);
    }

    public void removeCourse(Course course) {
        this.courses.remove(course);
    }

    public List<Course> getCourses() {
        return courses;
    }

    public int getStudentCount() {
        int count = 0;
        for (Course course : getCourses()) {
            count += course.getStudents().size();
        }
        return count;
    }

    public void remainingQuota() {
        int total = 0;
        for (Course course : getCourses()) {
            int remaining = course.getCapacity() - course.getStudents().size();
            total += Math.max(0, remaining);
        }
        // Assuming this is a display method; adjust as needed
    }
}

 class Student {
    private String id;
    private int grade;
    private Course[] courses;

public Student() {
    }
    public Student(String id, int grade, Course[] courses) {
        this.id = id;
        this.grade = grade;
        this.courses = courses;
    }

    public String getId() {
        return id;
    }

    public int getGrade() {
        return grade;
    }

    public Course[] getCourses() {
        return courses;
    }

    public void addCourse(Course course) {
        this.courses = Arrays.copyOf(courses, courses.length + 1);
        this.courses[course.length] = course;
    }
}
/*=== COMPILE LOG ===
2025-06-29 18:06:44
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R6_AcademicProgram_sample5\src\FJC.java:6: 错误: 找不到符号
    private List<Room> classrooms;
                 ^
  符号:   类 Room
  位置: 类 AcademicProgram
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R6_AcademicProgram_sample5\src\FJC.java:8: 错误: 找不到符号
    public AcademicProgram(List<Course> courses, List<Room> classrooms) {
                                                      ^
  符号:   类 Room
  位置: 类 AcademicProgram
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R6_AcademicProgram_sample5\src\FJC.java:21: 错误: 已在类 AcademicProgram中定义了方法 getCourses()
    public List<Course> getCourses() {
                        ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R6_AcademicProgram_sample5\src\FJC.java:29: 错误: 找不到符号
    public List<Room> getClassrooms() {
                ^
  符号:   类 Room
  位置: 类 AcademicProgram
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R6_AcademicProgram_sample5\src\FJC.java:33: 错误: 找不到符号
    public void addClassroom(Room classroom) {
                             ^
  符号:   类 Room
  位置: 类 AcademicProgram
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R6_AcademicProgram_sample5\src\FJC.java:37: 错误: 找不到符号
    public List<Room> getClassrooms() {
                ^
  符号:   类 Room
  位置: 类 AcademicProgram
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R6_AcademicProgram_sample5\src\FJC.java:63: 错误: 找不到符号
    private Date start;
            ^
  符号:   类 Date
  位置: 类 Course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R6_AcademicProgram_sample5\src\FJC.java:64: 错误: 找不到符号
    private Date end;
            ^
  符号:   类 Date
  位置: 类 Course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R6_AcademicProgram_sample5\src\FJC.java:65: 错误: 找不到符号
    private Set<Integer> days;
            ^
  符号:   类 Set
  位置: 类 Course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R6_AcademicProgram_sample5\src\FJC.java:68: 错误: 找不到符号
    private Room classroom;
            ^
  符号:   类 Room
  位置: 类 Course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R6_AcademicProgram_sample5\src\FJC.java:70: 错误: 找不到符号
    public Course(String name, String code, Date start, Date end, Set<Integer> days, Instructor instructor, Room classroom) {
                                            ^
  符号:   类 Date
  位置: 类 Course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R6_AcademicProgram_sample5\src\FJC.java:70: 错误: 找不到符号
    public Course(String name, String code, Date start, Date end, Set<Integer> days, Instructor instructor, Room classroom) {
                                                        ^
  符号:   类 Date
  位置: 类 Course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R6_AcademicProgram_sample5\src\FJC.java:70: 错误: 找不到符号
    public Course(String name, String code, Date start, Date end, Set<Integer> days, Instructor instructor, Room classroom) {
                                                                  ^
  符号:   类 Set
  位置: 类 Course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R6_AcademicProgram_sample5\src\FJC.java:70: 错误: 找不到符号
    public Course(String name, String code, Date start, Date end, Set<Integer> days, Instructor instructor, Room classroom) {
                                                                                                            ^
  符号:   类 Room
  位置: 类 Course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R6_AcademicProgram_sample5\src\FJC.java:89: 错误: 找不到符号
    public Date getStart() {
           ^
  符号:   类 Date
  位置: 类 Course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R6_AcademicProgram_sample5\src\FJC.java:93: 错误: 找不到符号
    public Date getEnd() {
           ^
  符号:   类 Date
  位置: 类 Course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R6_AcademicProgram_sample5\src\FJC.java:97: 错误: 找不到符号
    public Set<Integer> getDays() {
           ^
  符号:   类 Set
  位置: 类 Course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R6_AcademicProgram_sample5\src\FJC.java:43: 错误: 找不到符号
        for (Room room : classrooms) {
             ^
  符号:   类 Room
  位置: 类 AcademicProgram
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R6_AcademicProgram_sample5\src\FJC.java:171: 错误: 找不到符号
        this.courses.add(course);
            ^
  符号: 变量 courses
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R6_AcademicProgram_sample5\src\FJC.java:175: 错误: 找不到符号
        this.courses.remove(course);
            ^
  符号: 变量 courses
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R6_AcademicProgram_sample5\src\FJC.java:179: 错误: 找不到符号
        return courses;
               ^
  符号:   变量 courses
  位置: 类 Instructor
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R6_AcademicProgram_sample5\src\FJC.java:224: 错误: 找不到符号
        this.courses = Arrays.copyOf(courses, courses.length + 1);
                       ^
  符号:   变量 Arrays
  位置: 类 Student
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R6_AcademicProgram_sample5\src\FJC.java:225: 错误: 找不到符号
        this.courses[course.length] = course;
                           ^
  符号:   变量 length
  位置: 类型为Course的变量 course
23 个错误
=== END COMPILE LOG ===*/
