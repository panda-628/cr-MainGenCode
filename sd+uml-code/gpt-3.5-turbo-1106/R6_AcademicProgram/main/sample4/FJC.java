import java.util.ArrayList;
import java.util.Date;
import java.util.List;

 class AcademicProgram {
    private List<Course> courses;

    public int getTotalClassroomCapacity() {
        int totalCapacity = 0;
        for (Course course : courses) {
            totalCapacity += course.getClassroom().getCapacity();
        }
        return totalCapacity;
    }

    public double getAverageGradeInCourse(String courseCode) {
        int totalEnrolledStudents = 0;
        double totalGrade = 0.0;
        for (Course course : courses) {
            if (course.getCode().equals(courseCode)) {
                for (Enrollment enrollment : course.getEnrollments()) {
                    totalGrade += enrollment.getGrade();
                    totalEnrolledStudents++;
                }
                break;
            }
        }
        return totalEnrolledStudents > 0 ? totalGrade / totalEnrolledStudents : 0.0;
    }

    public int getCourseCountOnDay(String day) {
        int count = 0;
        for (Course course : courses) {
            if (course.getCourseDays().contains(day)) {
                count++;
            }
        }
        return count;
    }
}

class Course {
    private String name;
    private String code;
    private Date startTime;
    private Date endTime;
    private List<String> courseDays;
    private int quota;
    private int weeklyHours;
    private Classroom classroom;
    private List<Instructor> instructors;
    private List<Enrollment> enrollments;

    public void increaseQuotaBy(int amount) {
        quota += amount;
    }

    public void decreaseQuotaBy(int amount) {
        quota -= amount;
    }

    public void changeWeeklyHours(int newHours) {
        weeklyHours = newHours;
    }

    public void changeCourseDays(String[] newDays) {
        courseDays.clear();
        for (String day : newDays) {
            courseDays.add(day);
        }
    }

    public Classroom getClassroom() {
        return classroom;
    }

    public List<Enrollment> getEnrollments() {
        return enrollments;
    }

    public String getCode() {
        return code;
    }

    public List<String> getCourseDays() {
        return courseDays;
    }
}

class Classroom {
    private String id;
    private int capacity;
    private String floor;
    private String block;
}

class Instructor {
    private String name;
    private String surname;
    private String title;
    private String specialty;
    private List<Course> courses;

    public int getTotalEnrolledStudents() {
        int totalStudents = 0;
        for (Course course : courses) {
            totalStudents += course.getEnrollments().size();
        }
        return totalStudents;
    }

    public int getRemainingQuota() {
        int remainingQuota = 0;
        for (Course course : courses) {
            remainingQuota += course.getQuota() - course.getEnrollments().size();
        }
        return remainingQuota;
    }
}

class Student {
    public void enrollInCourse(Course course) {
        // Method implementation
    }

    public void dropCourse(Course course) {
        // Method implementation
    }
}

class Enrollment {
    private double grade;
    private Student student;
    private Course course;

    // Getter and setter methods for private properties

    // Other methods related to Enrollment
}
/*=== COMPILE LOG ===
2025-06-29 05:20:09
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_032227_gpt-3.5-turbo-1106\R6_AcademicProgram_sample4\src\FJC.java:11: 错误: 找不到符号
            totalCapacity += course.getClassroom().getCapacity();
                                                  ^
  符号:   方法 getCapacity()
  位置: 类 Classroom
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_032227_gpt-3.5-turbo-1106\R6_AcademicProgram_sample4\src\FJC.java:22: 错误: 找不到符号
                    totalGrade += enrollment.getGrade();
                                            ^
  符号:   方法 getGrade()
  位置: 类型为Enrollment的变量 enrollment
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_032227_gpt-3.5-turbo-1106\R6_AcademicProgram_sample4\src\FJC.java:115: 错误: 找不到符号
            remainingQuota += course.getQuota() - course.getEnrollments().size();
                                    ^
  符号:   方法 getQuota()
  位置: 类型为Course的变量 course
3 个错误
=== END COMPILE LOG ===*/
