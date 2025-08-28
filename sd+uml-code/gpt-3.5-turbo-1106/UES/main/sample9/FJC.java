import java.util.ArrayList;
import java.util.Date;
import java.util.List;

 class University {
    private List<Student> students;
    private List<Course> courses;
    private Date openingDate;

    /**
     * Add a new course to the current semester, provided it does not already exist.
     *
     * @param course The course to be added
     * @return true if the course is added successfully, false otherwise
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
     *
     * @param course The course for which to count students
     * @return Pair of counts of full-time and part-time students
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
     *
     * @return Pair of counts of research-based and project-based courses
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
     *
     * @param course      The course in which the student wants to enroll
     * @param currentDate The current date for checking enrollment period
     * @return true if enrollment is successful, false otherwise
     */
    public boolean enroll(Course course, Date currentDate) {
        if (courses.size() < 5 && currentDate.before(//semester opening date + 14 days)) {
            courses.add(course);
            return true;
        }
        return false;
    }

    /**
     * Drop a course by a student.
     *
     * @param course      The course to be dropped
     * @param currentDate The current date for checking drop period
     * @return true if drop is within allowed period, false otherwise
     */
    public boolean drop(Course course, Date currentDate) {
        if (currentDate.before(//semester opening date + 14 days)) {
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
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_032227_gpt-3.5-turbo-1106\UES_sample9\src\FJC.java:84: 错误: 需要')'或','
            courses.add(course);
                               ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_032227_gpt-3.5-turbo-1106\UES_sample9\src\FJC.java:87: 错误: 非法的类型开始
        return false;
        ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_032227_gpt-3.5-turbo-1106\UES_sample9\src\FJC.java:97: 错误: 隐式声明的类 是预览功能，默认情况下禁用。
    public boolean drop(Course course, Date currentDate) {
           ^
  （请使用 --enable-preview 以启用 隐式声明的类）
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_032227_gpt-3.5-turbo-1106\UES_sample9\src\FJC.java:99: 错误: 需要')'或','
            courses.remove(course);
                                  ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_032227_gpt-3.5-turbo-1106\UES_sample9\src\FJC.java:102: 错误: 需要 class、interface、enum 或 record
        return false;
        ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_032227_gpt-3.5-turbo-1106\UES_sample9\src\FJC.java:103: 错误: 需要 class、interface、enum 或 record
    }
    ^
6 个错误
=== END COMPILE LOG ===*/
