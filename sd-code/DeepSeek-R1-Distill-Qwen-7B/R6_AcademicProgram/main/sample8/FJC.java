// AcademicProgram.java
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.time.LocalDate;
import java.time.DateTimeFormatter;
import java.util.Date;

 class AcademicProgram {
    private final String id;
    private final String name;
    private final List<Course> courses;
    private final List<Instructor> instructors;

public AcademicProgram() {
        this.courses = new ArrayList<>();
        this.instructors = new ArrayList<>();
    }
    public AcademicProgram(String id, String name) {
        this.id = id;
        this.name = name;
        this.courses = new ArrayList<>();
        this.instructors = new ArrayList<>();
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
     * Calculate the total classroom capacity of all classrooms used in this academic program.
     * @return The total capacity
     */
    public int getTotalClassroomCapacity() {
        int total = 0;
        for (Course course : courses) {
            total += course"classroom".getCapacity();
        }
        return total;
    }

    /**
     * Get the number of students enrolled in all courses of a specific instructor.
     * @param instructor The instructor whose courses to query
     * @return The total number of students
     */
    public int getStudentCount(Instructor instructor) {
        int count = 0;
        for (Course course : instructor.getCourses()) {
            count += course.getEnrolledStudentCount();
        }
        return count;
    }

    /**
     * Calculate the average student grade in a course of an academic program.
     * @param course The course to query
     * @param academicProgram The academic program containing the course
     * @return The average grade
     */
    public double calculateAverageGrade(Course course, AcademicProgram academicProgram) {
        List<Course> enrolledStudents = academicProgram.getCourses().stream()
                .filter(c -> c.getInstructors().contains(course.getInstructor()))
                .collect(Collectors.toList());
        if (enrolledStudents.isEmpty()) {
            return 0.0;
        }
        double sum = 0;
        for (Course enrolledCourse : enrolledStudents) {
            for (Grade grade : enrolledCourse.getGrades().values()) {
                sum += grade.getValue();
            }
        }
        return sum / enrolledStudents.size();
    }

    /**
     * Count the number of courses taught on a specific day.
     * @param day The day to check
     * @return The number of courses on that day
     */
    public int countCoursesOnDay(LocalDate day) {
        int count = 0;
        for (Course course : courses) {
            if (course.days.contains(day)) {
                count++;
            }
        }
        return count;
    }

    /**
     * Calculate the remaining quota for all courses of a specific instructor.
     * @param instructor The instructor whose courses to query
     * @return The total remaining quota
     */
    public int calculateInstructorQuota(Instructor instructor) {
        int quota = 0;
        for (Course course : instructor.getCourses()) {
            if (course.getEnrolledStudentCount() > course.getCapacity()) {
                quota += course.getCapacity() - course.getEnrolledStudentCount();
            }
        }
        return quota;
    }
}

// Course.java
import java.util.List;
import java.util.Set;

 class Course {
    private final String id;
    private final String name;
    private final String code;
    private DateTimeFormatter start;
    private DateTimeFormatter end;
    private Set<Date> days;
    private Classroom classroom;
    private List<Instructor> instructors;

public Course() {
    }
    public Course(String id, String name, String code, DateTimeFormatter start, DateTimeFormatter end, Set<Date> days, Classroom classroom, List<Instructor> instructors) {
        this.id = id;
        this.name = name;
        this.code = code;
        this.start = start;
        this.end = end;
        this.days = days;
        this.classroom = classroom;
        this.instructors = instructors;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getCode() {
        return code;
    }

    public DateTimeFormatter getStartDate() {
        return start;
    }

    public DateTimeFormatter getEndDate() {
        return end;
    }

    public Set<Date> getDays() {
        return days;
    }

    public Classroom getClassroom() {
        return classroom;
    }

    public void setClassroom(Classroom classroom) {
        this.classroom = classroom;
    }

    public void setStart(DateTime date) {
        this.start = DateTimeFormatter.isLocal().format(date);
    }

    public void setEnd(DateTime date) {
        this.end = DateTimeFormatter.isLocal().format(date);
    }

    public void setDays(Set<Date> days) {
        this.days = days;
    }

    public void setInstructors(List<Instructor> instructors) {
        this.instructors = instructors;
    }

    public String getName() {
        return name;
    }

    /**
     * Get the number of enrolled students in this course.
     * @return The number of students
     */
    public int getEnrolledStudentCount() {
        return this.instructors.stream()
                .filter(instructor -> {
                    return this.getEnrolledStudentCountPerInstructor() > 0;
                }).count();
    }

    private int getEnrolledStudentCountPerInstructor() {
        return this.instructors.stream()
                .filter(i -> i.getStudents().size() > 0)
                .count();
    }
}

// Instructor.java
import java.util.List;
import java.util.Set;

 class Instructor {
    private final String id;
    private final String name;
    private final String surname;
    private final String title;
    private Set<String> specialty;

public Instructor() {
    }
    public Instructor(String id, String name, String surname, String title, Set<String> specialty) {
        this.id = id;
        this.name = name;
        this.surname = surname;
        this.title = title;
        this.specialty = specialty;
    }

    public String getId() {
        return id;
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

    public Set<String> getSpecialty() {
        return specialty;
    }

    public void setSpecialty(Set<String> specialty) {
        this.specialty = specialty;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setSurname(String surname) {
        this.surname = surname;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getId() {
        return id;
    }
}

// Student.java
import java.util.List;
import java.util.Map;

 class Student {
    private final String id;
    private final String name;
    private final Set<Course> enrolledCourses;
    private Map<Course, Grade> grades;
    private String transcript;
    private List<Document> documents;

public Student() {
    }
    public Student(String id, String name, Set<Course> enrolledCourses, Map<Course, Grade> grades, String transcript, List<Document> documents) {
        this.id = id;
        this.name = name;
        this.enrolledCourses = enrolledCourses;
        this.grades = grades;
        this.transcript = transcript;
        this.documents = documents;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setEnrolledCourses(Set<Course> enrolledCourses) {
        this.enrolledCourses = enrolledCourses;
    }

    public void setGrades(Map<Course, Grade> grades) {
        this.grades = grades;
    }

    public void setTranscript(String transcript) {
        this.transcript = transcript;
    }

    public void setDocuments(List<Document> documents) {
        this.documents = documents;
    }

    public String getName() {
        return name;
    }
}

// AcademicProgramTest.java
import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

 class AcademicProgramTest {
    @BeforeEach
public AcademicProgramTest() {
    }
    void setUp() {
        // Initialize test fixtures
        AcademicProgram academicProgram = new AcademicProgram("1", "Software Engineering");
        academicProgram.setCourses(new ArrayList<>());
        academicProgram.setInstructors(new ArrayList<>());
        // Add mock courses and instructors here
    }

    @Test
    void testAcademicProgramTotalCapacity() {
        // Add courses with classrooms and capacities
        // Verify total capacity is sum of all classrooms
    }
}

// CourseTest.java
import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

 class CourseTest {
    @Test
public CourseTest() {
    }
    void testCourseEnrolledStudents() {
        // Add course with students
        // Verify number of enrolled students is correct
    }
}

// InstructorTest.java
import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

 class InstructorTest {
    @Test
public InstructorTest() {
    }
    void testInstructorQuota() {
        // Add courses with students exceeding capacity
        // Verify remaining quota is correctly calculated
    }
}
/*=== COMPILE LOG ===
2025-06-29 18:05:57
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R6_AcademicProgram_sample8\src\FJC.java:61: 错误: 需要';'
            total += course"classroom".getCapacity();
                           ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R6_AcademicProgram_sample8\src\FJC.java:133: 错误: 需要 class、interface、enum 或 record
import java.util.List;
^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R6_AcademicProgram_sample8\src\FJC.java:134: 错误: 需要 class、interface、enum 或 record
import java.util.Set;
^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R6_AcademicProgram_sample8\src\FJC.java:228: 错误: 需要 class、interface、enum 或 record
import java.util.List;
^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R6_AcademicProgram_sample8\src\FJC.java:229: 错误: 需要 class、interface、enum 或 record
import java.util.Set;
^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R6_AcademicProgram_sample8\src\FJC.java:288: 错误: 需要 class、interface、enum 或 record
import java.util.List;
^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R6_AcademicProgram_sample8\src\FJC.java:289: 错误: 需要 class、interface、enum 或 record
import java.util.Map;
^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R6_AcademicProgram_sample8\src\FJC.java:338: 错误: 需要 class、interface、enum 或 record
import static org.junit.jupiter.api.Assertions.assertEquals;
^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R6_AcademicProgram_sample8\src\FJC.java:339: 错误: 需要 class、interface、enum 或 record
import org.junit.jupiter.api.BeforeEach;
^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R6_AcademicProgram_sample8\src\FJC.java:340: 错误: 需要 class、interface、enum 或 record
import org.junit.jupiter.api.Test;
^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R6_AcademicProgram_sample8\src\FJC.java:360: 错误: 需要 class、interface、enum 或 record
import static org.junit.jupiter.api.Assertions.assertEquals;
^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R6_AcademicProgram_sample8\src\FJC.java:361: 错误: 需要 class、interface、enum 或 record
import org.junit.jupiter.api.Test;
^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R6_AcademicProgram_sample8\src\FJC.java:372: 错误: 需要 class、interface、enum 或 record
import static org.junit.jupiter.api.Assertions.assertEquals;
^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R6_AcademicProgram_sample8\src\FJC.java:373: 错误: 需要 class、interface、enum 或 record
import org.junit.jupiter.api.Test;
^
14 个错误
=== END COMPILE LOG ===*/
