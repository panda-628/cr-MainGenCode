import java.util.*;

 class AcademicProgram {
    private Set<Course> courses;
    private Map<Instructor, List<Course> instructorCourses;

public AcademicProgram() {
    }
    public Set<Course> getCourses() {
        return courses;
    }

    public void addCourse(Course course) {
        courses.add(course);
    }

    public Map<Instructor, List<Course> getInstructorCourses() {
        return instructorCourses;
    }

    public void setInstructorCourses(Map<Instructor, List<Course> instructorCourses) {
        this.instructorCourses = instructorCourses;
    }

    public void removeCourse(Course course) {
        courses.remove(course);
    }

    public void addCourseToInstructor(Course course, Instructor instructor) {
        if (instructorCourses.containsKey(instructor)) {
            List<Course> existingCourses = instructorCourses.get(instructor);
            existingCourses.add(course);
            courses.add(course);
        } else {
            List<Course> newCourses = new ArrayList<>();
            newCourses.add(course);
            instructorCourses.put(instructor, newCourses);
            courses.add(course);
        }
    }

    public void removeCourseFromInstructor(Course course, Instructor instructor) {
        if (instructorCourses.containsKey(instructor)) {
            List<Course> existingCourses = instructorCourses.get(instructor);
            existingCourses.remove(course);
            if (existingCourses.isEmpty()) {
                courses.remove(course);
            }
        }
    }

    public int getTotalClassroomCapacity() {
        int sum = 0;
        for (Classroom c : classrooms) {
            sum += c.capacity;
        }
        return sum;
    }

    public int countStudentsForInstructor(Instructor instructor) {
        List<Course> courses = getInstructorCourses().get(instructor);
        int count = 0;
        for (Course course : courses) {
            count += course.getEnrolledStudentCount();
        }
        return count;
    }

    public double averageGradeOfCourse(Course course) {
        List<Grade> allGrades = new ArrayList<>();
        for (Student student : course.getEnrolledStudents()) {
            allGrades.addAll(student.getGrades());
        }
        if (allGrades.isEmpty()) {
            return 0.0;
        }
        return allGrades.stream().mapToInt(grade -> grade.value).average().orElse(0.0);
    }

    public int countCoursesOnDay(String day) {
        int count = 0;
        for (Course course : getCourses()) {
            if (course.days.contains(day)) {
                count++;
            }
        }
        return count;
    }

    public int calculateRemainingQuota(Instructor instructor) {
        int remaining = 0;
        List<Course> courses = getInstructorCourses().get(instructor);
        for (Course course : courses) {
            remaining += course.quota - course.getEnrolledStudentCount();
        }
        return remaining;
    }
}

 class Course {
    private String name;
    private String code;
    private Date start;
    private Date end;
    private List<String> days;
    private Classroom classroom;
    private List<Instructor> instructors;
    private List<Student> enrolledStudents;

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

    public Date getStartDate() {
        return start;
    }

    public void setStartDate(Date start) {
        this.start = start;
    }

    public Date endDate() {
        return end;
    }

    public void setEndDate(Date end) {
        this.end = end;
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

    public void getClassroom(Classroom classroom) {
        this.classroom = classroom;
    }

    public List<Instructor> getInstructors() {
        return instructors;
    }

    public void setInstructors(List<Instructor> instructors) {
        this.instructors = instructors;
    }

    public List<Student> getEnrolledStudents() {
        return enrolledStudents;
    }

    public void addStudent(Student student) {
        enrolledStudents.add(student);
    }

    public int getEnrolledStudentCount() {
        return enrolledStudents.size();
    }
}

 class Instructor {
    private String name;
    private String surname;
    private String title;
    private String specialty;
    private List<Course> taughtCourses;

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

    public List<Course> getTaughtCourses() {
        return taughtCourses;
    }

    public void setTaughtCourses(List<Course> taughtCourses) {
        this.teachedCourses = taughtCourses;
    }
}

 class Student {
    private String name;
    private String id;
    private Transcript transcript;

public Student() {
    }
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public Transcript getTranscript() {
        return transcript;
    }

    public void setTranscript(Transcript transcript) {
        this.transcript = transcript;
    }
}

 class Classroom {
    private String id;
    private int capacity;
    private int floor;
    private int block;

public Classroom() {
    }
    public String getId() {
        return id;
    }

    public void setId(String id) {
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

    public int getBlock() {
        return block;
    }

    public void setBlock(int block) {
        this.block = block;
    }
}

 interface Grade {
    public int getValue();
}

 interface Transcript {
    public List<Grade> getGrades();
}
/*=== COMPILE LOG ===
2025-06-29 18:06:25
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R6_AcademicProgram_sample9\src\FJC.java:5: 错误: 需要>或','
    private Map<Instructor, List<Course> instructorCourses;
                                         ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R6_AcademicProgram_sample9\src\FJC.java:15: 错误: 需要>或','
    public Map<Instructor, List<Course> getInstructorCourses() {
                                        ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R6_AcademicProgram_sample9\src\FJC.java:19: 错误: 需要>或','
    public void setInstructorCourses(Map<Instructor, List<Course> instructorCourses) {
                                                                  ^
3 个错误
=== END COMPILE LOG ===*/
