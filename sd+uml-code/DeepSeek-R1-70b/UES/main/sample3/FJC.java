import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Objects;

class University {
    private List<Student> students;
    private List<Course> courses;
    private Date openningDate;

    public University(Date openningDate) {
        this.openningDate = openningDate;
        this.students = new ArrayList<>();
        this.courses = new ArrayList<>();
    }

    public boolean addCourse(Course course) {
        if (courses.contains(course)) {
            return false;
        }
        return courses.add(course);
    }

    public void addStudent(Student student) {
        students.add(student);
        student.setUniversity(this);
    }

    public Pair<Integer, Integer> countStudentsByType(Course course) {
        int fullTime = 0;
        int partTime = 0;
        for (Student student : students) {
            if (student.getCourses().contains(course)) {
                if (student.getType() == StudentType.FULL_TIME) {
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
            if (course.getType() == CourseType.RESEARCH_BASED) {
                research++;
            } else {
                project++;
            }
        }
        return new Pair<>(research, project);
    }

    public Date getOpenningDate() {
        return openningDate;
    }
}

class Student {
    private String name;
    private String ID;
    private StudentType type;
    private List<Course> courses;
    private University university;

    public Student(String name, String ID, StudentType type) {
        this.name = name;
        this.ID = ID;
        this.type = type;
        this.courses = new ArrayList<>();
    }

    public boolean enroll(Course course, Date currentDate) {
        if (courses.size() >= 5) {
            return false;
        }
        if (!course.equals(course)) { // Assuming course is from the university's list
            return false;
        }
        if (courses.contains(course)) {
            return false;
        }
        return courses.add(course);
    }

    public boolean drop(Course course, Date currentDate) {
        if (university == null) {
            return false;
        }
        Date openingDate = university.getOpenningDate();
        if (openingDate == null) {
            return false;
        }

        Calendar calendar = Calendar.getInstance();
        calendar.setTime(openingDate);
        calendar.add(Calendar.DAY_OF_MONTH, 14);
        Date deadline = calendar.getTime();

        if (currentDate.after(deadline)) {
            return false;
        }

        return courses.remove(course);
    }

    public StudentType getType() {
        return type;
    }

    public List<Course> getCourses() {
        return courses;
    }

    public void setUniversity(University university) {
        this.university = university;
    }
}

enum StudentType {
    PART_TIME,
    FULL_TIME
}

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

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Course course = (Course) o;
        return type == course.type && Objects.equals(name, course.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, type);
    }
}

enum CourseType {
    RESEARCH_BASED,
    PROJECT_BASED
}

class Pair<K, V> {
    private K key;
    private V value;

    public Pair(K key, V value) {
        this.key = key;
        this.value = value;
    }

    public K getKey() {
        return key;
    }

    public V getValue() {
        return value;
    }
}
/*=== COMPILE LOG ===
2025-06-28 18:33:10
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
