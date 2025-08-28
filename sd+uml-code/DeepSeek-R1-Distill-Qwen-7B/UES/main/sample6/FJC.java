import java.util.ArrayList;
import java.util.List;
import java.util.Date;
import java.util Calendar;

 class University {
    private final List<Student> students;
    private final List<Course> courses;
    private final Date openingDate;

    public University(Date openingDate) {
        this openingsDate = openingDate;
        this.students = new ArrayList<>();
        this.courses = new ArrayList<>();
    }

    public void addCourse(Course course) {
        for (Course existing : courses) {
            if (existing.getName().equals(course.getName()) && existing.getType().equals(course.getType())) {
                return;
            }
        }
        courses.add(course);
        return true;
    }

    public int[] countStudentsByType(Course course) {
        int fullTime = 0;
        int partTime = 0;
        for (Student student : students) {
            if (student.courses.contains(course)) {
                if (student.type == StudentType.PART_TIME) {
                    partTime++;
                } else {
                    fullTime++;
                }
            }
        }
        return new int[]{fullTime, partTime};
    }

    public int[] countCoursesByType() {
        int research = 0;
        int project = 0;
        for (Course course : courses) {
            if (course.getType() == CourseType.RESEARCH_BASED) {
                research++;
            } else if (course.getType() == CourseType.PROJECT_BASED) {
                project++;
            }
        }
        return new int[]{research, project};
    }

    public void enroll(Student student, Course course, Date currentDate) {
        if (student.courses.size() >= 5) {
            return;
        }
        if (!course.isValid()) {
            return;
        }
        student.courses.add(course);
        return true;
    }

    public boolean drop(Student student, Course course, Date currentDate) {
        Date openingDate = university.getOpeningDate();
        if (!isValidDropDate(currentDate, openingDate)) {
            return false;
        }
        student.courses.remove(course);
        return true;
    }

    private boolean isValidDropDate(Date current, Date opening) {
        if (current == null || opening == null) {
            return false;
        }
        Calendar calendar = Calendar.getInstance();
        calendar.set(Calendar.DAY_OF_MONTH, 14);
        calendar.set(Calendar.MONTH, opening.get(Calendar.MONTH));
        calendar.set(Calendar.YEAR, opening.get(Calendar.YEAR));
        Date endDate = calendar.getTime();
        return current <= endDate;
    }
}

 enum StudentType {
    PART_TIME;
    FULL_TIME;
}

 class Student {
    private final List<Course> courses;

    public Student(final String name, final String ID, final StudentType type) {
        this.name = name;
        this.ID = ID;
        this.type = type;
        this.courses = new ArrayList<>();
    }

    public void enroll(Course course, Date currentDate) {
        if (students.size() >= 5) {
            return;
        }
        if (!course.isValid()) {
            return;
        }
        courses.add(course);
        return true;
    }

    public boolean drop(Course course, Date currentDate) {
        Date openingDate = university.getOpeningDate();
        if (!isValidDropDate(currentDate, openingDate)) {
            return false;
        }
        courses.remove(course);
        return true;
    }

    private boolean isValidDropDate(Date current, Date opening) {
        if (current == null || opening == null) {
            return false;
        }
        Calendar calendar = Calendar.getInstance();
        calendar.set(Calendar.DAY_OF_MONTH, 14);
        calendar.set(Calendar.MONTH, opening.get(Calendar.MONTH));
        calendar.set(Calendar.YEAR, opening.get(Calendar.YEAR));
        Date endDate = calendar.getTime();
        return current <= endDate;
    }
}

 enum CourseType {
    RESEARCH_BASED;
    PROJECT_BASED;
}

 class Course {
    private final String name;
    private final CourseType type;

    public Course(final String name, final CourseType type) {
        this.name = name;
        this.type = type;
    }

    public String getName() {
        return name;
    }

    public CourseType getType() {
        return type;
    }
}
/*=== COMPILE LOG ===
2025-06-29 03:19:56
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\UES_sample6\src\FJC.java:4: 错误: 需要';'
import java.util Calendar;
                ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\UES_sample6\src\FJC.java:12: 错误: 不是语句
        this openingsDate = openingDate;
        ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\UES_sample6\src\FJC.java:12: 错误: 需要';'
        this openingsDate = openingDate;
            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\UES_sample6\src\FJC.java:90: 错误: 此处不需要枚举常量
    FULL_TIME;
    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\UES_sample6\src\FJC.java:138: 错误: 此处不需要枚举常量
    PROJECT_BASED;
    ^
5 个错误
=== END COMPILE LOG ===*/
