import java.util.ArrayList;
import java.util.List;

 class AcademicProgram {
    private List<Course> courses;
    private List<Instructor> instructors;

public AcademicProgram() {
    }
    public List<Course> getCourses() {
        return courses;
    }

    public void setCourses(List<Course> courses) {
        this.courses = courses;
    }

    public List<Instructor> getInstructors() {
        return instructors;
    }

    public void setInstructors(List<Instructor> instructors) {
        this.instructors = instructors;
    }

    /**
     * Calculate the total capacity of all classrooms used in an Academic Program.
     * @return The total capacity of all classrooms
     */
    public int calculateTotalClassroomCapacity() {
        int totalCapacity = 0;
        for (Course course : courses) {
            totalCapacity += course.getClassroom().getCapacity();
        }
        return totalCapacity;
    }

    /**
     * Find the total number of courses in an Academic Program that are taught on a given day.
     * @param day The specific day
     * @return The number of courses on the specified day
     */
    public int findCoursesOnSpecificDay(String day) {
        int count = 0;
        for (Course course : courses) {
            if (course.getDays().contains(day)) {
                count++;
            }
        }
        return count;
    }
}

 class Course {
    private String name;
    private String code;
    private String startTime;
    private String endTime;
    private List<String> days;
    private Classroom classroom;
    private List<Student> students;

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

    public List<Student> getStudents() {
        return students;
    }

    public void setStudents(List<Student> students) {
        this.students = students;
    }

    /**
     * Calculate the average grade of students enrolled in a specific Course within an Academic Program.
     * @return The average grade of students
     */
    public double calculateAverageStudentGrade() {
        if (students.isEmpty()) {
            return 0;
        }
        double totalGrade = 0;
        for (Student student : students) {
            totalGrade += student.getGrade();
        }
        return totalGrade / students.size();
    }
}

 class Instructor {
    private String name;
    private String surname;
    private String title;
    private String specialty;
    private List<Course> courses;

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

    /**
     * Determine the total number of students enrolled in all courses of a specific Instructor.
     * @return The total number of students
     */
    public int getNumberOfStudentsInCourses() {
        int totalStudents = 0;
        for (Course course : courses) {
            totalStudents += course.getStudents().size();
        }
        return totalStudents;
    }

    /**
     * Calculate the remaining quota for all courses of a specific Instructor.
     * @return The remaining quota
     */
    public int calculateRemainingQuota() {
        int remainingQuota = 0;
        for (Course course : courses) {
            remainingQuota += course.getQuota() - course.getStudents().size();
        }
        return remainingQuota;
    }
}

 class Classroom {
    private int id;
    private int capacity;
    private int floor;
    private String block;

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

 class Student {
    private String name;
    private List<Course> enrolledCourses;
    private List<String> transcripts;

public Student() {
    }
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<Course> getEnrolledCourses() {
        return enrolledCourses;
    }

    public void setEnrolledCourses(List<Course> enrolledCourses) {
        this.enrolledCourses = enrolledCourses;
    }

    public List<String> getTranscripts() {
        return transcripts;
    }

    public void setTranscripts(List<String> transcripts) {
        this.transcripts = transcripts;
    }

    /**
     * Receive transcripts for all enrolled courses.
     * @return A list of transcripts
     */
    public List<String> receiveTranscripts() {
        List<String> allTranscripts = new ArrayList<>();
        for (Course course : enrolledCourses) {
            allTranscripts.add(course.getName() + " - Grade: " + course.getGrade());
        }
        return allTranscripts;
    }
}
/*=== COMPILE LOG ===
2025-06-29 16:06:15
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R6_AcademicProgram_sample2\src\FJC.java:127: 错误: 找不到符号
            totalGrade += student.getGrade();
                                 ^
  符号:   方法 getGrade()
  位置: 类型为Student的变量 student
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R6_AcademicProgram_sample2\src\FJC.java:199: 错误: 找不到符号
            remainingQuota += course.getQuota() - course.getStudents().size();
                                    ^
  符号:   方法 getQuota()
  位置: 类型为Course的变量 course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R6_AcademicProgram_sample2\src\FJC.java:280: 错误: 找不到符号
            allTranscripts.add(course.getName() + " - Grade: " + course.getGrade());
                                                                       ^
  符号:   方法 getGrade()
  位置: 类型为Course的变量 course
3 个错误
=== END COMPILE LOG ===*/
