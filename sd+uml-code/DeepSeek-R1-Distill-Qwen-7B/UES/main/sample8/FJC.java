import java.util.Date;
import java.util.List;
import java.util.Pair;

 enum StudentType {
    FULL_TIME("FULL_TIME");
    PART_TIME("PART_TIME");
}

 class University {
    private List<Student> students;
    private List<Course> courses;
    private Date openingDate;

    public University() {
        this.students = new ArrayList<>();
        this.courses = new ArrayList<>();
        this.openingDate = null;
    }

    public void addCourse(Course course) {
        if (course == null) {
            return;
        }
        for (Course existing : courses) {
            if (existing.name.equals(course.name) && existing.type == course.type) {
                return;
            }
        }
        courses.add(course);
        return true;
    }

    public Pair<Integer, Integer> countStudentsByType(Course course) {
        int fullTime = 0;
        int partTime = 0;
        for (Student student : students) {
            if (student.courses.contains(course)) {
                if (student.type == StudentType.FULL_TIME) {
                    fullTime++;
                } else {
                    partTime++;
                }
            }
        }
        return new Pair<>(fullTime, partTime);
    }

    public Pair<Integer, Integer> countCoursesByType() {
        int research = 0;
        int project = 0;
        for (Course course : courses) {
            if (course.type == CourseType.RESEARCH_BASED) {
                research++;
            } else {
                project++;
            }
        }
        return new Pair<>(research, project);
    }

    public void addResearchBased(Course course) {
        if (course == null) {
            return;
        }
        if (!course.isValid()) {
            return;
        }
        if (findOrCreateResearchCourse(course.name)) {
            addCourse(course);
        }
    }

    public void addProjectBased(Course course) {
        if (course == null) {
            return;
        }
        if (!course.isValid()) {
            return;
        }
        if (findOrCreateProjectCourse(course.name)) {
            addCourse(course);
        }
    }

    private boolean findOrCreateResearchCourse(String name) {
        for (Course existing : courses) {
            if (existing.name.equals(name) && existing.type == CourseType.RESEARCH_BASED) {
                return true;
            }
        }
        Course newCourse = new Course(name, CourseType.RESEARCH_BASED);
        addCourse(newCourse);
        return false;
    }

    private boolean findOrCreateProjectCourse(String name) {
        for (Course existing : courses) {
            if (existing.name.equals(name) && existing.type == CourseType.PROJECT_BASED) {
                return true;
            }
        }
        Course newCourse = new Course(name, CourseType.PROJECT_BASED);
        addCourse(newCourse);
        return false;
    }

    public void setOpeningDate(Date openingDate) {
        this.openingDate = openingDate;
    }
}

 class Student {
    private String id;
    private String name;
    private StudentType type;
    private List<Course> courses;

    public Student(String id, String name, StudentType type) {
        this.id = id;
        this.name = name;
        this.type = type;
        this.courses = new ArrayList<>();
    }

    public boolean enroll(Course course, Date currentDate) {
        if (course == null || this.courses.size() >= 5) {
            return false;
        }
        if (!course.isValid()) {
            return false;
        }
        this.courses.add(course);
        return true;
    }

    public boolean drop(Course course, Date currentDate) {
        if (course == null) {
            return false;
        }
        Date openingDate = university.getOpeningDate();
        if (currentDate > openingDate + 14 * 24 * 60 * 60 * 1000) {
            return false;
        }
        for (Student student : university.students) {
            if (student.courses.contains(course)) {
                student.courses.remove(course);
                return true;
            }
        }
        return false;
    }
}
/*=== COMPILE LOG ===
2025-06-29 03:20:11
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\UES_sample8\src\FJC.java:7: 错误: 此处不需要枚举常量
    PART_TIME("PART_TIME");
    ^
1 个错误
=== END COMPILE LOG ===*/
