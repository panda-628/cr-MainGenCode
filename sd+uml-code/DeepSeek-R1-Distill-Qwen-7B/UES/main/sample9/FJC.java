package university management;

import java.util.ArrayList;
import java.util.List;

/**
 * Manages the student body and courses at a university.
 */
 class University {
    /**
     * List of students enrolled in the university.
     */
    private List<Student> students;

    /**
     * List of courses offered in the university.
     */
    private List<Course> courses;

    /**
     * The opening date of the university's academic term.
     */
    private Date openingDate;

    /**
     * Getters and setters for the students list.
     */
    public List<Student> getStudents() {
        return students;
    }

    public void setStudents(List<Student> students) {
        this.students = students;
    }

    /**
     * Getters and setters for the courses list.
     */
    public List<Course> getCourses() {
        return courses;
    }

    public void setCourses(List<Course> courses) {
        this.courses = courses;
    }

    /**
     * Getters and setters for the opening date.
     */
    public Date getOpeningDate() {
        return openingDate;
    }

    public void setOpeningDate(Date openingDate) {
        this.openingDate = openingDate;
    }

    /**
     * Enrolls a student in a course if possible.
     * @param student The student to enroll.
     * @param course The course to enroll in.
     * @return true if enrollment was successful, false otherwise.
     */
    public boolean enroll(Student student, Course course) {
        // Check if student is already enrolled in 5 courses
        if (student.getCourses().size() >= 5) {
            return false;
        }
        // Check if course exists
        if (!isCourseValid(course)) {
            return false;
        }
        // Add the course to the student's list
        student.getCourses().add(course);
        return true;
    }

    /**
     * Drops a course from a student's list if within the first two weeks.
     * @param student The student whose course to drop.
     * @param course The course to drop.
     * @param currentDate The current date.
     * @return true if the drop was allowed, false otherwise.
     */
    public boolean drop(Course course, Date currentDate) {
        // Check if the course is in the student's list
        if (!course.isInStudentList(student)) {
            return false;
        }
        // Check if the drop date is within the first two weeks
        if (!isDropDateWithinTwoWeeks(currentDate)) {
            return false;
        }
        // Remove the course from the student's list
        student.getCourses().remove(course);
        return true;
    }

    /**
     * Adds a new course to the university.
     * @param course The new course to add.
     * @return true if the course was successfully added, false otherwise.
     */
    public boolean addCourse(Course course) {
        // Check if the course already exists
        if (isCourseAlreadyExists(course)) {
            return false;
        }
        // Add the course to the university's list
        courses.add(course);
        return true;
    }

    /**
     * Counts full-time and part-time students in a course.
     * @param course The course to count students in.
     * @return A pair containing the count of full-time and part-time students.
     */
    public java.util.AbstractMap.SimpleIntegers countStudentsByType(Course course) {
        int fullTime = 0;
        int partTime = 0;
        // Iterate through each student in the course
        for (Student student : course.getStudents()) {
            if (student.getType() == StudentType.FULL_TIME) {
                fullTime++;
            } else if (student.getType() == StudentType.PART_TIME) {
                partTime++;
            }
        }
        return new java.util.AbstractMap.SimpleIntegers(fullTime, partTime);
    }

    /**
     * Counts the number of research-based and project-based courses.
     * @param university The university to count courses for.
     * @return A pair containing the count of research-based and project-based courses.
     */
    public java.util.AbstractMap.SimpleIntegers countCoursesByType() {
        int research = 0;
        int project = 0;
        // Iterate through all courses in the university
        for (Course course : courses) {
            if (course.getType() == CourseType.RESEARCH_BASED) {
                research++;
            } else if (course.getType() == CourseType.PROJECT_BASED) {
                project++;
            }
        }
        return new java.util.AbstractMap.SimpleIntegers(research, project);
    }

    /**
     * Checks if a course is valid (exists in the university).
     */
    private boolean isCourseValid(Course course) {
        return courses.contains(course);
    }

    /**
     * Checks if a course exists in a student's list.
     */
    private boolean isInStudentList(Student student, Course course) {
        return student.getCourses().contains(course);
    }

    /**
     * Checks if the current date is within the first two weeks after the opening date.
     */
    private boolean isDropDateWithinTwoWeeks(Date currentDate) {
        Date openingDateCopy = openingDate.clone();
        openingDateCopy.add(Calendar.DAYS, 14);
        return currentDate <= openingDateCopy;
    }
}

/**
 * Represents a student enrolled in the university.
 */
 class Student {
    private String name;
    private String ID;
    private StudentType type;
    private List<Course> courses;

    public Student(String name, String ID, StudentType type, List<Course> courses) {
        this.name = name;
        this.ID = ID;
        this.type = type;
        this.courses = courses;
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

    public void setName(String name) {
        this.name = name;
    }

    public void setId(String ID) {
        this.ID = ID;
    }

    public void setType(StudentType type) {
        this.type = type;
    }

    public void setCourses(List<Course> courses) {
        this.courses = courses;
    }
}

/**
 * Represents a course.
 */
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

/**
 * Represents a student type.
 */
enum StudentType {
    FULL_TIME,
    PART_TIME
}

/**
 * Represents a course type.
 */
enum CourseType {
    RESEARCH_BASED,
    PROJECT_BASED
}
/*=== COMPILE LOG ===
2025-06-29 03:19:16
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\UES_sample9\src\FJC.java:1: 错误: 需要';'
package university management;
                  ^
1 个错误
=== END COMPILE LOG ===*/
