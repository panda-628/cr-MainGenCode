// Define the AcademicProgram class
class AcademicProgram {
    private List<Course> courses;
    private List<Classroom> classrooms;

    public AcademicProgram() {
        this.courses = new ArrayList<>();
        this.classrooms = new ArrayList<>();
    }

    public void addCourse(Course course) {
        this.courses.add(course);
    }

    public void addClassroom(Classroom classroom) {
        this.classrooms.add(classroom);
    }

    /**
     * Calculate the total capacity of all classrooms in the academic program.
     * @return The total capacity
     */
    public int totalClassroomCapacity() {
        int total = 0;
        for (Classroom classroom : classrooms) {
            total += classroom.getCapacity();
        }
        return total;
    }

    public List<Course> getCourses() {
        return courses;
    }

    public List<Classroom> getClassrooms() {
        return classrooms;
    }
}

// Define the Course class
class Course {
    private String name;
    private String code;
    private Time startTime;
    private Time endTime;
    private List<Day> days;
    private Classroom classroom;
    private List<Instructor> instructors;
    private List<Student> students;
    private int quota;
    private Map<Student, Double> grades;

public Course() {
        this.instructors = new ArrayList<>();
        this.students = new ArrayList<>();
        this.quota = 0;
        this.grades = new HashMap<>();
    }
    public Course(String name, String code, Time startTime, Time endTime, List<Day> days, Classroom classroom) {
        this.name = name;
        this.code = code;
        this.startTime = startTime;
        this.endTime = endTime;
        this.days = days;
        this.classroom = classroom;
        this.instructors = new ArrayList<>();
        this.students = new ArrayList<>();
        this.quota = 0;
        this.grades = new HashMap<>();
    }

    public void addStudent(Student student) {
        if (students.size() < quota) {
            this.students.add(student);
        }
    }

    public void removeStudent(Student student) {
        this.students.remove(student);
    }

    /**
     * Calculate the average grade of students enrolled in this course.
     * @return The average grade
     */
    public double averageStudentGrade() {
        if (grades.isEmpty()) {
            return 0.0;
        }
        double sum = 0;
        for (double grade : grades.values()) {
            sum += grade;
        }
        return sum / grades.size();
    }

    public boolean isAvailable() {
        return students.size() < quota;
    }

    public void enrollStudent(Student student) {
        if (isAvailable()) {
            addStudent(student);
        }
    }

    public void dropStudent(Student student) {
        removeStudent(student);
    }

    // Getters and setters
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    // ... other getters and setters
}

// Define the Classroom class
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

    // Getters and setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    // ... other getters and setters
}

// Define the Instructor class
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

    public void addCourse(Course course) {
        this.courses.add(course);
        course.getInstructors().add(this);
    }

    public void removeCourse(Course course) {
        this.courses.remove(course);
        course.getInstructors().remove(this);
    }

    /**
     * Determine the total number of students enrolled in all courses of this instructor.
     * @return The total number of students
     */
    public int totalStudentsInCourses() {
        int total = 0;
        for (Course course : courses) {
            total += course.getStudents().size();
        }
        return total;
    }

    // Getters and setters
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    // ... other getters and setters
}

// Define the Student class
class Student {
    private String name;
    private String surname;
    private String studentId;
    private List<Course> courses;

public Student() {
        this.courses = new ArrayList<>();
    }
    public Student(String name, String surname, String studentId) {
        this.name = name;
        this.surname = surname;
        this.studentId = studentId;
        this.courses = new ArrayList<>();
    }

    public void enrollCourse(Course course) {
        course.enrollStudent(this);
        this.courses.add(course);
    }

    public void dropCourse(Course course) {
        course.dropStudent(this);
        this.courses.remove(course);
    }

    // Getters and setters
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    // ... other getters and setters
}

// Enum for days of the week
enum Day {
    MONDAY, TUESDAY, WEDNESDAY, THURSDAY, FRIDAY, SATURDAY, SUNDAY
}

// Class for Time
class Time {
    private int hour;
    private int minute;

public Time() {
    }
    public Time(int hour, int minute) {
        this.hour = hour;
        this.minute = minute;
    }

    // Getters and setters
    public int getHour() { return hour; }
    public void setHour(int hour) { this.hour = hour; }
    // ... other getters and setters
}
/*=== COMPILE LOG ===
2025-06-29 21:53:38
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R6_AcademicProgram_sample5\src\FJC.java:3: 错误: 找不到符号
    private List<Course> courses;
            ^
  符号:   类 List
  位置: 类 AcademicProgram
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R6_AcademicProgram_sample5\src\FJC.java:4: 错误: 找不到符号
    private List<Classroom> classrooms;
            ^
  符号:   类 List
  位置: 类 AcademicProgram
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R6_AcademicProgram_sample5\src\FJC.java:31: 错误: 找不到符号
    public List<Course> getCourses() {
           ^
  符号:   类 List
  位置: 类 AcademicProgram
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R6_AcademicProgram_sample5\src\FJC.java:35: 错误: 找不到符号
    public List<Classroom> getClassrooms() {
           ^
  符号:   类 List
  位置: 类 AcademicProgram
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R6_AcademicProgram_sample5\src\FJC.java:46: 错误: 找不到符号
    private List<Day> days;
            ^
  符号:   类 List
  位置: 类 Course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R6_AcademicProgram_sample5\src\FJC.java:48: 错误: 找不到符号
    private List<Instructor> instructors;
            ^
  符号:   类 List
  位置: 类 Course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R6_AcademicProgram_sample5\src\FJC.java:49: 错误: 找不到符号
    private List<Student> students;
            ^
  符号:   类 List
  位置: 类 Course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R6_AcademicProgram_sample5\src\FJC.java:51: 错误: 找不到符号
    private Map<Student, Double> grades;
            ^
  符号:   类 Map
  位置: 类 Course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R6_AcademicProgram_sample5\src\FJC.java:53: 错误: 找不到符号
    public Course(String name, String code, Time startTime, Time endTime, List<Day> days, Classroom classroom) {
                                                                          ^
  符号:   类 List
  位置: 类 Course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R6_AcademicProgram_sample5\src\FJC.java:180: 错误: 找不到符号
    private List<Course> courses;
            ^
  符号:   类 List
  位置: 类 Student
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R6_AcademicProgram_sample5\src\FJC.java:137: 错误: 找不到符号
    private List<Course> courses;
            ^
  符号:   类 List
  位置: 类 Instructor
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R6_AcademicProgram_sample5\src\FJC.java:7: 错误: 找不到符号
        this.courses = new ArrayList<>();
                           ^
  符号:   类 ArrayList
  位置: 类 AcademicProgram
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R6_AcademicProgram_sample5\src\FJC.java:8: 错误: 找不到符号
        this.classrooms = new ArrayList<>();
                              ^
  符号:   类 ArrayList
  位置: 类 AcademicProgram
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R6_AcademicProgram_sample5\src\FJC.java:26: 错误: 找不到符号
            total += classroom.getCapacity();
                              ^
  符号:   方法 getCapacity()
  位置: 类型为Classroom的变量 classroom
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R6_AcademicProgram_sample5\src\FJC.java:60: 错误: 找不到符号
        this.instructors = new ArrayList<>();
                               ^
  符号:   类 ArrayList
  位置: 类 Course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R6_AcademicProgram_sample5\src\FJC.java:61: 错误: 找不到符号
        this.students = new ArrayList<>();
                            ^
  符号:   类 ArrayList
  位置: 类 Course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R6_AcademicProgram_sample5\src\FJC.java:63: 错误: 找不到符号
        this.grades = new HashMap<>();
                          ^
  符号:   类 HashMap
  位置: 类 Course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R6_AcademicProgram_sample5\src\FJC.java:144: 错误: 找不到符号
        this.courses = new ArrayList<>();
                           ^
  符号:   类 ArrayList
  位置: 类 Instructor
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R6_AcademicProgram_sample5\src\FJC.java:149: 错误: 找不到符号
        course.getInstructors().add(this);
              ^
  符号:   方法 getInstructors()
  位置: 类型为Course的变量 course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R6_AcademicProgram_sample5\src\FJC.java:154: 错误: 找不到符号
        course.getInstructors().remove(this);
              ^
  符号:   方法 getInstructors()
  位置: 类型为Course的变量 course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R6_AcademicProgram_sample5\src\FJC.java:164: 错误: 找不到符号
            total += course.getStudents().size();
                           ^
  符号:   方法 getStudents()
  位置: 类型为Course的变量 course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R6_AcademicProgram_sample5\src\FJC.java:186: 错误: 找不到符号
        this.courses = new ArrayList<>();
                           ^
  符号:   类 ArrayList
  位置: 类 Student
22 个错误
=== END COMPILE LOG ===*/
