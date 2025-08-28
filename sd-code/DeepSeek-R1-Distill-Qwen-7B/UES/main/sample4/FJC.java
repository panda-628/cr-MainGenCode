import java.time.LocalDate;
import java.timePeriods;
import java.util.ArrayList;
import java.util.List;
import java.utilenum;
import java.util.Date;

interface Student<T> {
    T getId();
    String getName();
    boolean isFullTime();
    LocalDate getOpenDate();
}

interface Course<T> {
    String getName();
    String getType();
    LocalDate getValidDate();
    LocalDate getOpenDate();
}

interface EnrolledStudent<T> {
    T courseId();
    T studentId();
}

class Student<T> implements Student<T> {
    private T id;
    private String name;
    private boolean isFullTime;
    private LocalDate openDate;

    public Student(T id, String name, boolean isFullTime, LocalDate openDate) {
        this.id = id;
        this.name = name;
        this.isFullTime = isFullTime;
        this.openDate = openDate;
    }

    public T getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public boolean isFullTime() {
        return isFullTime;
    }

    public LocalDate getOpenDate() {
        return openDate;
    }

    public void setId(T id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setIsFullTime(boolean isFullTime) {
        this.isFullTime = isFullTime;
    }

    public void setOpenDate(LocalDate openDate) {
        this.openDate = openDate;
    }
}

enum StudentType {
    FULL_TIME("FULL_TIME");
    PART_TIME("PART_TIME");

    private String name() {
        return name;
    }
}

class Course<T> implements Course<T> {
    private String name;
    private String type;
    private LocalDate validDate;
    private LocalDate openDate;
    private List<EnrolledStudent<T>> enrolledStudents;

    public Course(String name, String type, LocalDate validDate, LocalDate openDate) {
        this.name = name;
        this.type = type;
        this.validDate = validDate;
        this.openDate = openDate;
        this.enrolledStudents = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public String getType() {
        return type;
    }

    public LocalDate getValidDate() {
        return validDate;
    }

    public LocalDate getOpenDate() {
        return openDate;
    }

    public List<EnrolledStudent<T>> getEnrolledStudents() {
        return enrolledStudents;
    }

    public void setEnrolledStudents(List<EnrolledStudent<T>> enrolledStudents) {
        this.enrolledStudents = enrolledStudents;
    }

    public boolean isFullTime() {
        return true;
    }

    public boolean isPartTime() {
        return false;
    }
}

class EnrolledStudent<T> {
    private T courseId;
    private T studentId;

    public EnrolledStudent(T courseId, T studentId) {
        this.qId = courseId;
        this.studentId = studentId;
    }

    public T getQId() {
        return qId;
    }

    public T getStudentId() {
        return studentId;
    }

    public void setQId(T courseId) {
        this.qId = courseId;
    }

    public void setStudentId(T studentId) {
        this.studentId = studentId;
    }
}

 interface ComputationalMethods {
    boolean enrollStudent(Course<T> course);
    boolean dropCourse(Course<T> course);
    boolean addCourse(Course<T> course);
    void countStudentsByType();
    void countCoursesByType();
}

 class University {
    private List<Course<T>> courses;
    private List<Student<T>> students;

    public University() {
        this.courses = new ArrayList<>();
        this.students = new ArrayList<>();
    }

    public void enrollStudent(Course<T> course) {
        if (!course.isValid()) {
            return false;
        }

        int enrolledCount = 0;
        for (Student<T> student : students) {
            for (EnrolledStudent<T> enrollment : student.getEnrolledCourses()) {
                if (enrollment.getCourse().getQId().equals(course.getQId())) {
                    enrolledCount++;
                    break;
                }
            }
        }

        if (enrolledCount < 5) {
            Course<T> existingCourse = findCourseByQId(course.getQId());
            if (existingCourse != null) {
                existingCourse.enrollStudents.add(new EnrolledStudent<>(course.getQId(), student.getId()));
                return true;
            }
        }

        return false;
    }

    public boolean dropCourse(Course<T> course) {
        if (!course.isValid()) {
            return false;
        }

        LocalDate today = LocalDate.now();
        if (!course.isWithinTwoWeeks(today)) {
            return false;
        }

        for (Student<T> student : students) {
            if (student.isFullTime() || student.isPartTime()) {
                EnrolledStudent<T> enrollment = findEnrollmentForStudent(student.getId(), course.getQId());
                if (enrollment != null) {
                    enrollment.setCourse(null);
                    return true;
                }
            }
        }

        return false;
    }

    public boolean addCourse(Course<T> course) {
        if (!course.isUnique()) {
            return false;
        }

        courses.add(course);
        return true;
    }

    public void countStudentsByType() {
        int fullTimeCount = 0;
        int partTimeCount = 0;
        for (Course<T> course : courses) {
            for (Student<T> student : course.getEnrolledStudents()) {
                if (student.isFullTime()) {
                    fullTimeCount++;
                } else if (student.isPartTime()) {
                    partTimeCount++;
                }
            }
        }
        System.out.println("Full-time students: " + fullTimeCount);
        System.out.println("Part-time students: " + partTimeCount);
    }

    public void countCoursesByType() {
        int researchCount = 0;
        int projectCount = 0;
        for (Course<T> course : courses) {
            if (course.getType().equals("RESEARCH")) {
                researchCount++;
            } else if (course.getType().equals("PROJECT")) {
                projectCount++;
            }
        }
        System.out.println("Research-based courses: " + researchCount);
        System.out.println("Project-based courses: " + projectCount);
    }

    private boolean courseIsWithinTwoWeeks(LocalDate today, LocalDate courseOpenDate) {
        LocalDate twoWeeks = courseOpenDate.addPeriod(LocalDate.SECOND_OF_DAY, java.timeDuration.Weeks, java.timeDuration.Days, 14);
        return today <= twoWeeks;
    }

    private Course<T> findCourseByQId(T qId) {
        for (Course<T> course : courses) {
            if (course.getQId().equals(qId)) {
                return course;
            }
        }
        return null;
    }

    private EnrolledStudent<T> findEnrollmentForStudent(T studentId, T courseId) {
        for (Student<T> student : students) {
            if (student.getId().equals(studentId)) {
                for (EnrolledStudent<T> enrollment : student.getEnrolledCourses()) {
                    if (enrollment.getQId().equals(qId)) {
                        return enrollment;
                    }
                }
            }
        }
        return null;
    }
}
/*=== COMPILE LOG ===
2025-06-29 18:09:53
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\UES_sample4\src\FJC.java:75: 错误: 此处不需要枚举常量
    PART_TIME("PART_TIME");
    ^
1 个错误
=== END COMPILE LOG ===*/
