import java.util.ArrayList;
import java.util.Date;
import java.util.List;

 class University {
    private List<Student> students;
    private List<Course> courses;
    private Date openingDate;

    /**
     * Add a new course to the current semester, provided it does not already exist.
     * @param course The course to add
     * @return true if the course is added successfully, otherwise false
     */
    public boolean addCourse(Course course) {
        if (!courses.contains(course)) {
            courses.add(course);
            return true;
        }
        return false;
    }

    /**
     * Count full-time and part-time students in a course.
     * @param course The course to count students for
     * @return A pair containing the count of full-time and part-time students
     */
    public Pair<Integer, Integer> countStudentsByType(Course course) {
        int fullTimeCount = 0;
        int partTimeCount = 0;
        for (Student student : students) {
            if (student.getCourses().contains(course)) {
                if (student.getType() == StudentType.FULL_TIME) {
                    fullTimeCount++;
                } else {
                    partTimeCount++;
                }
            }
        }
        return new Pair<>(fullTimeCount, partTimeCount);
    }

    /**
     * Count current-semester courses by type.
     * @return A pair containing the count of research-based and project-based courses
     */
    public Pair<Integer, Integer> countCoursesByType() {
        int researchCount = 0;
        int projectCount = 0;
        for (Course course : courses) {
            if (course.getType() == CourseType.RESEARCH_BASED) {
                researchCount++;
            } else {
                projectCount++;
            }
        }
        return new Pair<>(researchCount, projectCount);
    }
}

enum StudentType {
    PART_TIME,
    FULL_TIME
}

class Student {
    private String name;
    private String ID;
    private StudentType type;
    private List<Course> courses;

    /**
     * Enroll a student in a course.
     * @param course The course to enroll in
     * @param currentDate The current date
     * @return true if enrollment is successful, otherwise false
     */
    public boolean enroll(Course course, Date currentDate) {
        if (courses.size() < 5 && !courses.contains(course) && currentDate.before(University.getOpeningDate())) {
            courses.add(course);
            return true;
        }
        return false;
    }

    /**
     * Drop a course by a student within the first two weeks after the semester opening date.
     * @param course The course to drop
     * @param currentDate The current date
     * @return true if the drop date is within the allowed period, otherwise false
     */
    public boolean drop(Course course, Date currentDate) {
        if (currentDate.before(University.getOpeningDate())) {
            courses.remove(course);
            return true;
        }
        return false;
    }
}

enum CourseType {
    RESEARCH_BASED,
    PROJECT_BASED
}

class Course {
    private String name;
    private CourseType type;
}
/*=== COMPILE LOG ===
2025-06-29 05:23:42
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_032227_gpt-3.5-turbo-1106\UES_sample8\src\FJC.java:28: 错误: 找不到符号
    public Pair<Integer, Integer> countStudentsByType(Course course) {
           ^
  符号:   类 Pair
  位置: 类 University
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_032227_gpt-3.5-turbo-1106\UES_sample8\src\FJC.java:47: 错误: 找不到符号
    public Pair<Integer, Integer> countCoursesByType() {
           ^
  符号:   类 Pair
  位置: 类 University
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_032227_gpt-3.5-turbo-1106\UES_sample8\src\FJC.java:32: 错误: 找不到符号
            if (student.getCourses().contains(course)) {
                       ^
  符号:   方法 getCourses()
  位置: 类型为Student的变量 student
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_032227_gpt-3.5-turbo-1106\UES_sample8\src\FJC.java:33: 错误: 找不到符号
                if (student.getType() == StudentType.FULL_TIME) {
                           ^
  符号:   方法 getType()
  位置: 类型为Student的变量 student
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_032227_gpt-3.5-turbo-1106\UES_sample8\src\FJC.java:40: 错误: 找不到符号
        return new Pair<>(fullTimeCount, partTimeCount);
                   ^
  符号:   类 Pair
  位置: 类 University
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_032227_gpt-3.5-turbo-1106\UES_sample8\src\FJC.java:51: 错误: 找不到符号
            if (course.getType() == CourseType.RESEARCH_BASED) {
                      ^
  符号:   方法 getType()
  位置: 类型为Course的变量 course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_032227_gpt-3.5-turbo-1106\UES_sample8\src\FJC.java:57: 错误: 找不到符号
        return new Pair<>(researchCount, projectCount);
                   ^
  符号:   类 Pair
  位置: 类 University
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_032227_gpt-3.5-turbo-1106\UES_sample8\src\FJC.java:79: 错误: 找不到符号
        if (courses.size() < 5 && !courses.contains(course) && currentDate.before(University.getOpeningDate())) {
                                                                                            ^
  符号:   方法 getOpeningDate()
  位置: 类 University
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_032227_gpt-3.5-turbo-1106\UES_sample8\src\FJC.java:93: 错误: 找不到符号
        if (currentDate.before(University.getOpeningDate())) {
                                         ^
  符号:   方法 getOpeningDate()
  位置: 类 University
9 个错误
=== END COMPILE LOG ===*/
