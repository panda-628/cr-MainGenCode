import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.HashMap;
import java.util.Date;
import java.util Calender;
import java.util.concurrent.ConcurrentHashMap;

 class University {
    private students: List<Student> = new ArrayList<>();
    private courses: List<Course> = new ArrayList<>();
    private openingDate: Date;
    private enrolledStudents: Map<Course, java.util.LinkedHashSet<Student>> = new ConcurrentHashMap<>();

    /**
     * Indicates the opening date of the university.
     */
    public Date getOpeningDate() {
        return openingDate;
    }

    /**
     * Adds a new course to the university.
     * @param course The course to add.
     * @return true if the course was successfully added.
     * @throws IllegalArgumentException if the course is null.
     */
    public boolean addCourse(Course course) {
        if (course == null) {
            throw new IllegalArgumentException("Course cannot be null");
        }
        if (courses.contains(course)) {
            throw new IllegalStateException("Course already exists");
        }
        courses.add(course);
        return true;
    }

    /**
     * Enrolls a student in a course.
     * @param course The course to enroll in.
     * @param currentDate The current date.
     * @return true if the enrollment was successful.
     * @throws IllegalArgumentException if the course is null or the student is invalid.
     */
    public boolean enroll(Student student, Course course, Date currentDate) {
        if (course == null) {
            throw new IllegalArgumentException("Course cannot be null");
        }
        if (!students.contains(student)) {
            throw new IllegalStateException("Student is not enrolled in any course");
        }
        if (currentDate > openingDate.add(Calendar.DAYS, 14)) {
            throw new IllegalStateException("Drop date is after allowed period");
        }
        students.add(student);
        enrolledStudents.computeIfAbsent(course, java.util.concurrent.ConcurrentHashMap::new).add(student);
        return true;
    }

    /**
     * Drops a course by a student only within the first two weeks after the opening date.
     * @param student The student.
     * @param course The course to drop.
     * @param currentDate The current date.
     * @return true if the drop was successful.
     * @throws IllegalArgumentException if the student is null or the course is invalid.
     */
    public boolean drop(Student student, Course course, Date currentDate) {
        if (student == null) {
            throw new IllegalArgumentException("Student cannot be null");
        }
        if (course == null) {
            throw new IllegalArgumentException("Course cannot be null");
        }
        if (!students.contains(student)) {
            throw new IllegalStateException("Student is not enrolled in any course");
        }
        if (currentDate > openingDate.add(Calendar.DAYS, 14)) {
            throw new IllegalStateException("Drop date is after allowed period");
        }
        students.remove(student);
        enrolledStudents.computeIfAbsent(course, java.util.concurrent.ConcurrentHashMap::new).remove(student);
        if (enrolledStudents.get(course) == null || enrolledStudents.get(course).size() == 0) {
            enrolledStudents.remove(course);
        }
        return true;
    }

    /**
     * Counts full-time and part-time students in a given course.
     * @param course The course to count students in.
     * @return a Pair of integers representing full-time and part-time students.
     */
    public java.util.Pair<Integer, Integer> countStudentsByType(Course course) {
        if (!enrolledStudents.containsKey(course)) {
            return new java.util.Pair<>(0, 0);
        }
        java.util.List<Student> students = enrolledStudents.get(course);
        int fullTime = 0;
        int partTime = 0;
        for (Student student : students) {
            if (student.getType() == University.STUDENT_TYPE_FULL_TIME) {
                fullTime++;
            } else if (student.getType() == University.STUDENT_TYPE_PART_TIME) {
                partTime++;
            }
        }
        return new java.util.Pair<>(fullTime, partTime);
    }

    /**
     * Counts the number of full-time and part-time students in the university.
     * @return a Pair of integers representing full-time and part-time students.
     */
    public java.util.Pair<Integer, Integer> countFullTimeAndPartTimeStudents() {
        int fullTime = 0;
        int partTime = 0;
        for (Student student : students) {
            if (student.getType() == University.STUDENT_TYPE_FULL_TIME) {
                fullTime++;
            } else if (student.getType() == University.STUDENT_TYPE_PART_TIME) {
                partTime++;
            }
        }
        return new java.util.Pair<>(fullTime, partTime);
    }

    /**
     * Counts the number of research-based and project-based courses in the university.
     * @return a Pair of integers representing research-based and project-based courses.
     */
    public java.util.Pair<Integer, Integer> countCoursesByType() {
        int research = 0;
        int projectBased = 0;
        for (Course course : courses) {
            if (course.getType() == CourseType.RESEARCH) {
                research++;
            } else if (course.getType() == CourseType.PROJECT) {
                projectBased++;
            }
        }
        return new java.util.Pair<>(research, projectBased);
    }

    /**
     * Initializes the university with an empty list of students and courses.
     * @param openingDate The opening date of the university.
     */
    public University(Date openingDate) {
        this openingDate = openingDate;
        students = new ArrayList<>();
        courses = new ArrayList<>();
        enrolledStudents = new ConcurrentHashMap<>();
    }
}

enum University.STUDENT_TYPE {
    FULL_TIME,
    PART_TIME
}

enum CourseType {
    RESEARCH,
    PROJECT
}
/*=== COMPILE LOG ===
2025-06-29 03:20:15
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\UES_sample2\src\FJC.java:6: 错误: 需要';'
import java.util Calender;
                ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\UES_sample2\src\FJC.java:10: 错误: 需要<标识符>
    private students: List<Student> = new ArrayList<>();
                    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\UES_sample2\src\FJC.java:10: 错误: 需要<标识符>
    private students: List<Student> = new ArrayList<>();
                                   ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\UES_sample2\src\FJC.java:11: 错误: 需要<标识符>
    private courses: List<Course> = new ArrayList<>();
                   ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\UES_sample2\src\FJC.java:11: 错误: 需要<标识符>
    private courses: List<Course> = new ArrayList<>();
                                 ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\UES_sample2\src\FJC.java:12: 错误: 需要<标识符>
    private openingDate: Date;
                       ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\UES_sample2\src\FJC.java:12: 错误: 需要<标识符>
    private openingDate: Date;
                             ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\UES_sample2\src\FJC.java:13: 错误: 需要<标识符>
    private enrolledStudents: Map<Course, java.util.LinkedHashSet<Student>> = new ConcurrentHashMap<>();
                            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\UES_sample2\src\FJC.java:13: 错误: 需要<标识符>
    private enrolledStudents: Map<Course, java.util.LinkedHashSet<Student>> = new ConcurrentHashMap<>();
                                                                           ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\UES_sample2\src\FJC.java:151: 错误: 不是语句
        this openingDate = openingDate;
        ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\UES_sample2\src\FJC.java:151: 错误: 需要';'
        this openingDate = openingDate;
            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\UES_sample2\src\FJC.java:158: 错误: 需要'{'
enum University.STUDENT_TYPE {
               ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\UES_sample2\src\FJC.java:159: 错误: 需要<标识符>
    FULL_TIME,
             ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\UES_sample2\src\FJC.java:160: 错误: 需要';'
    PART_TIME
             ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\UES_sample2\src\FJC.java:161: 错误: 需要',', '}'或';'
}
 ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\UES_sample2\src\FJC.java:166: 错误: 进行语法分析时已到达文件结尾
}
 ^
16 个错误
=== END COMPILE LOG ===*/
