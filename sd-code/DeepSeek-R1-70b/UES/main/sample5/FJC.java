package university;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

 enum StudentType {
    FULL_TIME,
    PART_TIME
}

class Student {
    private String name;
    private String id;
    private StudentType type;
    private List<Course> courses;

public Student() {
        this.courses = new ArrayList<>();
    }
    public Student(String name, String id, StudentType type) {
        this.name = name;
        this.id = id;
        this.type = type;
        this.courses = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public StudentType getType() {
        return type;
    }

    public void setType(StudentType type) {
        this.type = type;
    }

    public List<Course> getCourses() {
        return courses;
    }

    public void setCourses(List<Course> courses) {
        this.courses = courses;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Student student = (Student) obj;
        return this.id.equals(student.id);
    }

    @Override
    public int hashCode() {
        return this.id.hashCode();
    }
}

class Course {
    private String id;
    private String type;
    private List<Student> students;

public Course() {
        this.students = new ArrayList<>();
    }
    public Course(String id, String type) {
        this.id = id;
        this.type = type;
        this.students = new ArrayList<>();
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public List<Student> getStudents() {
        return students;
    }

    public void setStudents(List<Student> students) {
        this.students = students;
    }

    public boolean addStudent(Student student) {
        if (!this.students.contains(student)) {
            this.students.add(student);
            return true;
        }
        return false;
    }

    public boolean removeStudent(Student student) {
        return this.students.remove(student);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Course course = (Course) obj;
        return this.id.equals(course.id);
    }

    @Override
    public int hashCode() {
        return this.id.hashCode();
    }
}

class Semester {
    private LocalDate openingDate;
    private List<Course> courses;

public Semester() {
        this.courses = new ArrayList<>();
    }
    public Semester(LocalDate openingDate) {
        this.openingDate = openingDate;
        this.courses = new ArrayList<>();
    }

    public boolean addCourse(Course course) {
        if (!courses.contains(course)) {
            courses.add(course);
            return true;
        }
        return false;
    }

    public LocalDate getOpeningDate() {
        return openingDate;
    }

    public void setOpeningDate(LocalDate openingDate) {
        this.openingDate = openingDate;
    }

    public List<Course> getCourses() {
        return courses;
    }

    public void setCourses(List<Course> courses) {
        this.courses = courses;
    }
}

 class University {
    private List<Student> students;
    private Semester currentSemester;

public University() {
        this.students = new ArrayList<>();
    }
    public University(Semester currentSemester) {
        this.currentSemester = currentSemester;
        this.students = new ArrayList<>();
    }

    public List<Student> getStudents() {
        return students;
    }

    public void setStudents(List<Student> students) {
        this.students = students;
    }

    public Semester getCurrentSemester() {
        return currentSemester;
    }

    public void setCurrentSemester(Semester currentSemester) {
        this.currentSemester = currentSemester;
    }

    /**
     * Enroll a student in a course.
     * @param student The student to enroll.
     * @param course The course to enroll in.
     * @return true if enrollment is successful, false otherwise.
     * @logic The method checks if the student is not already enrolled in five courses,
     * and if the course is valid (part of the current semester).
     * The student is added to the course's student list, and the course is added
     * to the student's course list.
     */
    public boolean enrollStudent(Student student, Course course) {
        // Check if course is part of current semester
        if (!currentSemester.getCourses().contains(course)) {
            return false;
        }
        // Check if student is already taking 5 courses
        if (student.getCourses().size() >= 5) {
            return false;
        }
        // Check if student is already enrolled
        if (course.getStudents().contains(student)) {
            return false;
        }
        // Enroll the student
        course.addStudent(student);
        student.getCourses().add(course);
        return true;
    }

    /**
     * Drop a course by a student.
     * @param student The student dropping the course.
     * @param course The course to drop.
     * @param dropDate The date when the drop occurs.
     * @return true if the drop is allowed and successful, false otherwise.
     */
    public boolean dropCourse(Student student, Course course, LocalDate dropDate) {
        LocalDate openingDate = currentSemester.getOpeningDate();
        LocalDate twoWeeksLater = openingDate.plusDays(14);
        
        if (dropDate.isBefore(openingDate) || dropDate.isAfter(twoWeeksLater)) {
            return false;
        }
        if (!course.getStudents().contains(student)) {
            return false;
        }
        course.removeStudent(student);
        student.getCourses().remove(course);
        return true;
    }

    /**
     * Add a new course to the current semester.
     * @param course The course to add.
     * @return true if the course was added successfully, false if it already exists.
     */
    public boolean addCourse(Course course) {
        return currentSemester.addCourse(course);
    }

    /**
     * Count full-time and part-time students in a course.
     * @param course The course to count students in.
     * @return An array where the first element is the number of full-time students,
     * and the second is the number of part-time students.
     */
    public int[] countStudentsInCourse(Course course) {
        int fullTime = 0;
        int partTime = 0;
        for (Student student : course.getStudents()) {
            if (student.getType() == StudentType.FULL_TIME) {
                fullTime++;
            } else {
                partTime++;
            }
        }
        return new int[]{fullTime, partTime};
    }

    /**
     * Count the number of research-based and project-based courses in the current semester.
     * @return An array where the first element is the number of research courses,
     * and the second is the number of project courses.
     */
    public int[] countCoursesByType() {
        int research = 0;
        int project = 0;
        for (Course course : currentSemester.getCourses()) {
            if (course.getType().equals("research")) {
                research++;
            } else if (course.getType().equals("project")) {
                project++;
            }
        }
        return new int[]{research, project};
    }
}
/*=== COMPILE LOG ===
2025-06-29 22:32:23
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
