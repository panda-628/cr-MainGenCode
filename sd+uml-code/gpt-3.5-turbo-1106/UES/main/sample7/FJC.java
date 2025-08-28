import java.util.*;

 class University {
    private List<Student> students;
    private List<Course> courses;
    private Date openningDate;

    /**
     * Add a new course to the current semester, provided it does not already exist.
     * @param course The course to be added
     * @return true on success, false if the course already exists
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
     * @param course The course for which students count is required
     * @return Pair of counts for full-time and part-time students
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
     * @return Pair of counts for research-based and project-based courses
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
     * @param course The course in which the student wants to enroll
     * @param currentDate The current date for checking enrollment criteria
     * @return true on success, false if the enrollment criteria is not met
     */
    public boolean enroll(Course course, Date currentDate) {
        if (courses.size() < 5 && !courses.contains(course)) {
            courses.add(course);
            return true;
        }
        return false;
    }

    /**
     * Drop a course by a student within the first two weeks after the semester opening date.
     * @param course The course to be dropped
     * @param currentDate The current date for checking drop criteria
     * @return true if the drop date is within the allowed period, otherwise false
     */
    public boolean drop(Course course, Date currentDate) {
        long diffInMillies = Math.abs(currentDate.getTime() - openningDate.getTime());
        long diffInDays = TimeUnit.DAYS.convert(diffInMillies, TimeUnit.MILLISECONDS);
        if (diffInDays <= 14 && courses.contains(course)) {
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
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_032227_gpt-3.5-turbo-1106\UES_sample7\src\FJC.java:26: 错误: 找不到符号
    public Pair<Integer, Integer> countStudentsByType(Course course) {
           ^
  符号:   类 Pair
  位置: 类 University
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_032227_gpt-3.5-turbo-1106\UES_sample7\src\FJC.java:45: 错误: 找不到符号
    public Pair<Integer, Integer> countCoursesByType() {
           ^
  符号:   类 Pair
  位置: 类 University
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_032227_gpt-3.5-turbo-1106\UES_sample7\src\FJC.java:30: 错误: 找不到符号
            if (student.getCourses().contains(course)) {
                       ^
  符号:   方法 getCourses()
  位置: 类型为Student的变量 student
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_032227_gpt-3.5-turbo-1106\UES_sample7\src\FJC.java:31: 错误: 找不到符号
                if (student.getType() == StudentType.FULL_TIME) {
                           ^
  符号:   方法 getType()
  位置: 类型为Student的变量 student
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_032227_gpt-3.5-turbo-1106\UES_sample7\src\FJC.java:38: 错误: 找不到符号
        return new Pair<>(fullTimeCount, partTimeCount);
                   ^
  符号:   类 Pair
  位置: 类 University
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_032227_gpt-3.5-turbo-1106\UES_sample7\src\FJC.java:49: 错误: 找不到符号
            if (course.getType() == CourseType.RESEARCH_BASED) {
                      ^
  符号:   方法 getType()
  位置: 类型为Course的变量 course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_032227_gpt-3.5-turbo-1106\UES_sample7\src\FJC.java:55: 错误: 找不到符号
        return new Pair<>(researchCount, projectCount);
                   ^
  符号:   类 Pair
  位置: 类 University
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_032227_gpt-3.5-turbo-1106\UES_sample7\src\FJC.java:91: 错误: 找不到符号
        long diffInMillies = Math.abs(currentDate.getTime() - openningDate.getTime());
                                                              ^
  符号:   变量 openningDate
  位置: 类 Student
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_032227_gpt-3.5-turbo-1106\UES_sample7\src\FJC.java:92: 错误: 找不到符号
        long diffInDays = TimeUnit.DAYS.convert(diffInMillies, TimeUnit.MILLISECONDS);
                                                               ^
  符号:   变量 TimeUnit
  位置: 类 Student
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_032227_gpt-3.5-turbo-1106\UES_sample7\src\FJC.java:92: 错误: 程序包TimeUnit不存在
        long diffInDays = TimeUnit.DAYS.convert(diffInMillies, TimeUnit.MILLISECONDS);
                                  ^
10 个错误
=== END COMPILE LOG ===*/
