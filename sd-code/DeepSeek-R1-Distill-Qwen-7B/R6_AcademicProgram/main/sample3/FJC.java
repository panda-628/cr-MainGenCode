import java.util.ArrayList;
import java.util.List;
import java.util.HashMap;
import java.util.Map;

 class AcademicProgram {
    private List<Course> courses;
    private List<Student> students;
    private List<ISTRUCTOR> instructors;
    
    public AcademicProgram() {
        this.courses = new ArrayList<>();
        this.students = new ArrayList<>();
        this.instructors = new ArrayList<>();
    }

    public void addCourse(Course course) {
        courses.add(course);
        // Ensure the course's instructors list is updated
        course.setInstructors(instructors);
    }

    public void removeCourse(Course course) {
        courses.remove(course);
        // Remove the course from all relevant lists
        instructors.forEach(instructor -> {
            if (instructor.getCourses().contains(course)) {
                instructor.removeCourse(course);
            }
        });
    }

    public void addStudent(Student student) {
        students.add(student);
    }

    public void removeStudent(Student student) {
        students.remove(student);
        // Remove the student from all relevant courses
        courses.forEach(course -> {
            if (course.getEnrolledStudents().contains(student)) {
                course.removeEnrolledStudent(student);
            }
        });
    }

    public void addInstructor(ISTRUCTOR instructor) {
        instructors.add(instructor);
        // Add the instructor to all relevant courses
        courses.forEach(course -> {
            if (!course.getInstructors().contains(instructor)) {
                course.addInstructor(instructor);
            }
        });
    }

    public void removeInstructor(ISTRUCTOR instructor) {
        instructors.remove(instructor);
        // Remove the instructor from all relevant courses
        courses.forEach(course -> {
            if (course.getInstructors().contains(instructor)) {
                course.removeInstructor(instructor);
            }
        });
    }

    public boolean isStudentEnrolledIn(Course course) {
        return course.getEnrolledStudents().contains(this.student);
    }

    public List<COURSE> getAvailableCourses() {
        return courses.stream()
                .filter(course -> course.getEnrolledStudents().size() > 0)
                .sorted((c1, c2) -> {
                    return Double.compare(c1.getCredits(), c2.getCredits());
                })
                .collect(Collectors.toList());
    }

    /**
     * Calculate the total capacity of all classrooms used in an Academic Program.
     * @return Total capacity
     */
    public int getTotalCapacity() {
        return rooms.stream().mapToInt(RemoteClassroom::getCapacity).sum();
    }

    /**
     * Determine the total number of students enrolled in all courses of a specific instructor.
     * @param instructor The instructor
     * @return Total number of students
     */
    public int numberOfStudentsInCourses(ISTRUCTOR instructor) {
        return instructor.getCourses().stream()
                .mapToInt(course -> course.getEnrolledStudents().size())
                .sum();
    }

    /**
     * Calculate the average grade of students enrolled in a course.
     * @param course The course
     * @return Average grade or 0 if no students
     */
    public double averageStudentGrade(Course course) {
        List<Student> students = course.getEnrolledStudents();
        if (students.isEmpty()) {
            return 0.0;
        }
        double totalGrade = 0;
        for (Student student : students) {
            totalGrade += student.getGrade();
        }
        return totalGrade / students.size();
    }

    /**
     * Find the number of courses taught on a specific day.
     * @param day The day
     * @return Number of courses
     */
    public int numberOfCoursesOnDay(String day) {
        return courses.stream()
                .filter(course -> containsDay(course, day))
                .count();
    }

    private boolean containsDay(Course course, String day) {
        String[] days = course.getDays().split(" ");
        return days.length > 0 && days[0].equals(day);
    }

    /**
     * Calculate the remaining quota in an instructor's courses.
     * @param instructor The instructor
     * @return Total remaining quota
     */
    public int getRemainingQuota(ISTRUCTOR instructor) {
        int remaining = 0;
        instructor.getCourses().forEach(course -> {
            Student[] enrolledStudents = course.getEnrolledStudents().toArray();
            int capacity = course.getCapacity();
            int current = 0;
            for (Student student : enrolledStudents) {
                current++;
                if (current >= capacity) {
                    break;
                }
            }
            remaining += capacity - current;
        });
        return remaining;
    }
}

class RemoteClassroom implements Iterable<Room> {
    private final Room room;

    public RemoteClassroom(Room room) {
        this.room = room;
    }

    @Override
    public Iterator<Room> iterator() {
        return Collections.singletonIterator(room);
    }

    @Override
    public void remove() {
        // Not applicable as it's a singleton
    }

    @Override
    public boolean contains(Room room) {
        return room == room; // Simplified check
    }

    @Remote
    public int getCapacity() {
        return room.getCapacity();
    }

    @Remote
    public int getFloor() {
        return room.getFloor();
    }

    @Remote
    public String getBlock() {
        return room.getBlock();
    }
}

interface ISTRUCTOR {
    void addCourse(Course course);
    void removeCourse(Course course);
    void getCourses() -> List<Course>;
}

interface Course {
    void addInstructor(ISTRUCTOR instructor);
    void removeInstructor(ISTRUCTOR instructor);
    void getInstructors() -> List<ISTRUCTOR>;
    void addStudent(Student student);
    void removeStudent(Student student);
    void getEnrolledStudents() -> List<Student>;
    void setInstructors(List<ISTRUCTOR> instructors);
}

interface RemoteClassroom {
    int getCapacity() @Remote;
    int getFloor() @Remote;
    String getBlock() @Remote;
}

interface Student {
    void addEnrollment(Course course);
    void removeEnrollment(Course course);
    void getEnrolledCourses() -> List<Course>;
}

interface Course {
    void addInstructor(ISTRUCTOR instructor);
    void removeInstructor(ISTRUCTOR instructor);
    void getInstructors() -> List<ISTRUCTOR>;
    void addStudent(Student student);
    void removeStudent(Student student);
    void getEnrolledStudents() -> List<Student>;
}

interface AcademicProgram {
    void addCourse(Course course);
    void removeCourse(Course course);
    void getCourses() -> List<Course>;
    void addStudent(Student student);
    void removeStudent(Student student);
    void getStudents() -> List<Student>;
    void addInstructor(ISTRUCTOR instructor);
    void removeInstructor(ISTRUCTOR instructor);
    void getInstructors() -> List<ISTRUCTOR>;
}
/*=== COMPILE LOG ===
2025-06-29 18:05:54
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R6_AcademicProgram_sample3\src\FJC.java:196: 错误: 需要';'
    void getCourses() -> List<Course>;
                     ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R6_AcademicProgram_sample3\src\FJC.java:196: 错误: 非法的类型开始
    void getCourses() -> List<Course>;
                                     ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R6_AcademicProgram_sample3\src\FJC.java:202: 错误: 需要';'
    void getInstructors() -> List<ISTRUCTOR>;
                         ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R6_AcademicProgram_sample3\src\FJC.java:202: 错误: 非法的类型开始
    void getInstructors() -> List<ISTRUCTOR>;
                                            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R6_AcademicProgram_sample3\src\FJC.java:205: 错误: 需要';'
    void getEnrolledStudents() -> List<Student>;
                              ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R6_AcademicProgram_sample3\src\FJC.java:205: 错误: 非法的类型开始
    void getEnrolledStudents() -> List<Student>;
                                               ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R6_AcademicProgram_sample3\src\FJC.java:210: 错误: 非法的类型开始
    int getCapacity() @Remote;
                      ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R6_AcademicProgram_sample3\src\FJC.java:211: 错误: 非法的类型开始
    int getFloor() @Remote;
                   ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R6_AcademicProgram_sample3\src\FJC.java:212: 错误: 非法的类型开始
    String getBlock() @Remote;
                      ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R6_AcademicProgram_sample3\src\FJC.java:218: 错误: 需要';'
    void getEnrolledCourses() -> List<Course>;
                             ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R6_AcademicProgram_sample3\src\FJC.java:218: 错误: 非法的类型开始
    void getEnrolledCourses() -> List<Course>;
                                             ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R6_AcademicProgram_sample3\src\FJC.java:224: 错误: 需要';'
    void getInstructors() -> List<ISTRUCTOR>;
                         ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R6_AcademicProgram_sample3\src\FJC.java:224: 错误: 非法的类型开始
    void getInstructors() -> List<ISTRUCTOR>;
                                            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R6_AcademicProgram_sample3\src\FJC.java:227: 错误: 需要';'
    void getEnrolledStudents() -> List<Student>;
                              ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R6_AcademicProgram_sample3\src\FJC.java:227: 错误: 非法的类型开始
    void getEnrolledStudents() -> List<Student>;
                                               ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R6_AcademicProgram_sample3\src\FJC.java:233: 错误: 需要';'
    void getCourses() -> List<Course>;
                     ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R6_AcademicProgram_sample3\src\FJC.java:233: 错误: 非法的类型开始
    void getCourses() -> List<Course>;
                                     ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R6_AcademicProgram_sample3\src\FJC.java:236: 错误: 需要';'
    void getStudents() -> List<Student>;
                      ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R6_AcademicProgram_sample3\src\FJC.java:236: 错误: 非法的类型开始
    void getStudents() -> List<Student>;
                                       ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R6_AcademicProgram_sample3\src\FJC.java:239: 错误: 需要';'
    void getInstructors() -> List<ISTRUCTOR>;
                         ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R6_AcademicProgram_sample3\src\FJC.java:239: 错误: 非法的类型开始
    void getInstructors() -> List<ISTRUCTOR>;
                                            ^
21 个错误
=== END COMPILE LOG ===*/
