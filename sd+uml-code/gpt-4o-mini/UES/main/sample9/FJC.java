import java.util.ArrayList;
import java.util.Date;
import java.util.List;

// Enumeration for Student Types
enum StudentType {
    PART_TIME,
    FULL_TIME
}

// Enumeration for Course Types
enum CourseType {
    RESEARCH_BASED,
    PROJECT_BASED
}

// Class representing a Course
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

    public void setName(String name) {
        this.name = name;
    }

    public void setType(CourseType type) {
        this.type = type;
    }
}

// Class representing a Student
class Student {
    private String name;
    private String ID;
    private StudentType type;
    private List<Course> courses;

    public Student(String name, String ID, StudentType type) {
        this.name = name;
        this.ID = ID;
        this.type = type;
        this.courses = new ArrayList<>();
    }

    public boolean enroll(Course course, Date currentDate) {
        if (courses.size() < 5 && !courses.contains(course)) {
            courses.add(course);
            return true;
        }
        return false;
    }

    public boolean drop(Course course, Date currentDate) {
        if (courses.contains(course)) {
            // Assuming openingDate is stored somewhere in the context
            // For demonstration, let's say it's a fixed date
            Date openingDate = new Date(); // This should be the actual opening date of the semester
            long diffInMillies = currentDate.getTime() - openingDate.getTime();
            long diff = diffInMillies / (1000 * 60 * 60 * 24); // Difference in days
            
            if (diff <= 14) {
                courses.remove(course);
                return true;
            }
        }
        return false;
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
}

// Class representing a University
class University {
    private List<Student> students;
    private List<Course> courses;
    private Date openingDate;

    public University(Date openingDate) {
        this.students = new ArrayList<>();
        this.courses = new ArrayList<>();
        this.openingDate = openingDate;
    }

    public boolean addCourse(Course course) {
        if (!courses.contains(course)) {
            courses.add(course);
            return true;
        }
        return false;
    }

    public Pair<Integer, Integer> countStudentsByType(Course course) {
        int fullTimeCount = 0;
        int partTimeCount = 0;

        if (courses.contains(course)) {
            for (Student student : students) {
                if (student.getCourses().contains(course)) {
                    if (student.getType() == StudentType.FULL_TIME) {
                        fullTimeCount++;
                    } else {
                        partTimeCount++;
                    }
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

    public List<Student> getStudents() {
        return students;
    }

    public List<Course> getCourses() {
        return courses;
    }
}

// Helper class for returning pairs of integers
class Pair<F, S> {
    private F first;
    private S second;

    public Pair(F first, S second) {
        this.first = first;
        this.second = second;
    }

    public F getFirst() {
        return first;
    }

    public S getSecond() {
        return second;
    }
}
/*=== COMPILE LOG ===
2025-06-30 16:57:27
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
