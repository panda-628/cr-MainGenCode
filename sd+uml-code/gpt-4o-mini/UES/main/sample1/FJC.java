import java.util.ArrayList;
import java.util.Date;
import java.util.List;

// Enum for Student Type
enum StudentType {
    PART_TIME,
    FULL_TIME
}

// Enum for Course Type
enum CourseType {
    RESEARCH_BASED,
    PROJECT_BASED
}

// Course Class
class Course {
    private String name;
    private CourseType type;

    public Course(String name, CourseType type) {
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

// Student Class
class Student {
    private String name;
    private String ID;
    private StudentType type;
    private List<Course> courses = new ArrayList<>();

    public Student(String name, String ID, StudentType type) {
        this.name = name;
        this.ID = ID;
        this.type = type;
    }

    public boolean enroll(Course course) {
        if (courses.size() < 5) {
            courses.add(course);
            return true;
        }
        return false;
    }

    public boolean drop(Course course, Date currentDate, Date openingDate) {
        long diff = currentDate.getTime() - openingDate.getTime();
        long daysDiff = diff / (1000 * 60 * 60 * 24);
        if (daysDiff <= 14) {
            courses.remove(course);
            return true;
        }
        return false;
    }

    public List<Course> getCourses() {
        return courses;
    }

    public StudentType getType() {
        return type;
    }
}

// University Class
class University {
    private List<Student> students = new ArrayList<>();
    private List<Course> courses = new ArrayList<>();
    private Date openingDate;

    public University(Date openingDate) {
        this.openingDate = openingDate;
    }

    public boolean addCourse(Course course) {
        for (Course existingCourse : courses) {
            if (existingCourse.getName().equals(course.getName())) {
                return false; // Course already exists
            }
        }
        courses.add(course);
        return true;
    }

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

// Pair Class for returning two integer values
class Pair<T, U> {
    private T first;
    private U second;

    public Pair(T first, U second) {
        this.first = first;
        this.second = second;
    }

    public T getFirst() {
        return first;
    }

    public U getSecond() {
        return second;
    }
}
/*=== COMPILE LOG ===
2025-06-30 16:57:40
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
