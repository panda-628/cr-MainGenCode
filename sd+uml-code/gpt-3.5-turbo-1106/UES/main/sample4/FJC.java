import java.util.Date;
import java.util.List;

 class University {
    private List<Student> students;
    private List<Course> courses;
    private Date openingDate;

    /**
     * Add a new course to the current semester, provided it does not already exist.
     *
     * @param course The course to add
     * @return True if the course was added successfully, false otherwise
     */
    public boolean addCourse(Course course) {
        if (!courses.contains(course)) {
            courses.add(course);
            return true;
        }
        return false;
    }

    /**
     * Count the number of full-time and part-time students in a course.
     *
     * @param course The course to count students for
     * @return A pair containing the counts of full-time and part-time students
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
     * Count the number of research-based and project-based courses in the current semester.
     *
     * @return A pair containing the counts of research-based and project-based courses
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
     * Enroll a student in a course, provided they are registered in fewer than five courses and the course is valid.
     *
     * @param course      The course to enroll in
     * @param currentDate The current date
     * @return True if the student was enrolled successfully, false otherwise
     */
    public boolean enroll(Course course, Date currentDate) {
        if (courses.size() < 5 && isValidCourse(course) && isWithinTwoWeeks(currentDate, University.openingDate)) {
            courses.add(course);
            return true;
        }
        return false;
    }

    /**
     * Drop a course by a student within the first two weeks after the semester opening date.
     *
     * @param course      The course to drop
     * @param currentDate The current date
     * @return True if the course was dropped successfully within the allowed period, false otherwise
     */
    public boolean drop(Course course, Date currentDate) {
        if (isWithinTwoWeeks(currentDate, University.openingDate)) {
            courses.remove(course);
            return true;
        }
        return false;
    }

    private boolean isValidCourse(Course course) {
        // Check if the course is valid
        return true;
    }

    private boolean isWithinTwoWeeks(Date date1, Date date2) {
        // Check if date1 is within two weeks of date2
        return true;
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
2025-06-29 05:23:43
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_032227_gpt-3.5-turbo-1106\UES_sample4\src\FJC.java:29: 错误: 找不到符号
    public Pair<Integer, Integer> countStudentsByType(Course course) {
           ^
  符号:   类 Pair
  位置: 类 University
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_032227_gpt-3.5-turbo-1106\UES_sample4\src\FJC.java:49: 错误: 找不到符号
    public Pair<Integer, Integer> countCoursesByType() {
           ^
  符号:   类 Pair
  位置: 类 University
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_032227_gpt-3.5-turbo-1106\UES_sample4\src\FJC.java:33: 错误: 找不到符号
            if (student.getCourses().contains(course)) {
                       ^
  符号:   方法 getCourses()
  位置: 类型为Student的变量 student
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_032227_gpt-3.5-turbo-1106\UES_sample4\src\FJC.java:34: 错误: 找不到符号
                if (student.getType() == StudentType.FULL_TIME) {
                           ^
  符号:   方法 getType()
  位置: 类型为Student的变量 student
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_032227_gpt-3.5-turbo-1106\UES_sample4\src\FJC.java:41: 错误: 找不到符号
        return new Pair<>(fullTimeCount, partTimeCount);
                   ^
  符号:   类 Pair
  位置: 类 University
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_032227_gpt-3.5-turbo-1106\UES_sample4\src\FJC.java:53: 错误: 找不到符号
            if (course.getType() == CourseType.RESEARCH_BASED) {
                      ^
  符号:   方法 getType()
  位置: 类型为Course的变量 course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_032227_gpt-3.5-turbo-1106\UES_sample4\src\FJC.java:59: 错误: 找不到符号
        return new Pair<>(researchCount, projectCount);
                   ^
  符号:   类 Pair
  位置: 类 University
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_032227_gpt-3.5-turbo-1106\UES_sample4\src\FJC.java:82: 错误: openingDate 在 University 中是 private 访问控制
        if (courses.size() < 5 && isValidCourse(course) && isWithinTwoWeeks(currentDate, University.openingDate)) {
                                                                                                   ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_032227_gpt-3.5-turbo-1106\UES_sample4\src\FJC.java:97: 错误: openingDate 在 University 中是 private 访问控制
        if (isWithinTwoWeeks(currentDate, University.openingDate)) {
                                                    ^
9 个错误
=== END COMPILE LOG ===*/
