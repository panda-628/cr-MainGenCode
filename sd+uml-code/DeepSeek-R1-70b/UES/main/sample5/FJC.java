import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

class Pair<K, V> {
    public K first;
    public V second;

    public Pair(K first, V second) {
        this.first = first;
        this.second = second;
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
}

enum CourseType {
    RESEARCH_BASED,
    PROJECT_BASED
}

class Student {
    private String name;
    private String ID;
    private StudentType type;
    private List<Course> courses;
    private University university;

    public Student(String name, String ID, StudentType type, University university) {
        this.name = name;
        this.ID = ID;
        this.type = type;
        this.courses = new ArrayList<>();
        this.university = university;
    }

    public boolean enroll(Course course, Date currentDate) {
        if (courses.size() >= 5) {
            return false;
        }
        if (!university.getCourses().contains(course)) {
            return false;
        }
        courses.add(course);
        return true;
    }

    public boolean drop(Course course, Date currentDate) {
        if (!courses.contains(course)) {
            return false;
        }
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(university.getOpenningDate());
        calendar.add(Calendar.DAY_OF_MONTH, 14);
        Date cutoffDate = calendar.getTime();
        if (currentDate.after(cutoffDate)) {
            return false;
        }
        courses.remove(course);
        return true;
    }

    public String getName() {
        return name;
    }

    public String getID() {
        return ID;
    }

    public StudentType getType() {
        return type;
    }

    public List<Course> getCourses() {
        return courses;
    }

    public University getUniversity() {
        return university;
    }
}

class University {
    private List<Student> students;
    private List<Course> courses;
    private Date openningDate;

    public University(Date openningDate) {
        this.students = new ArrayList<>();
        this.courses = new ArrayList<>();
        this.openningDate = openningDate;
    }

    public boolean addCourse(Course course) {
        if (courses.contains(course)) {
            return false;
        }
        courses.add(course);
        return true;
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

    public List<Student> getStudents() {
        return students;
    }

    public List<Course> getCourses() {
        return courses;
    }

    public Date getOpenningDate() {
        return openningDate;
    }

    public void addStudent(Student student) {
        this.students.add(student);
    }
}
/*=== COMPILE LOG ===
2025-06-28 18:25:17
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
