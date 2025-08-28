import static org.junit.Assert.*;
import org.junit.Test;
import java.util.*;
public class UniversityEnrollmentTest {

    private University university;
    private Student student;
    private Course course;

    @Test
    public void testEnrollInFirstCourseSuccessfully() {
        university = new University(new GregorianCalendar(2023, Calendar.SEPTEMBER, 1).getTime());
        course = new Course("C1", CourseType.RESEARCH_BASED);
        student = new Student("S1", "ID1", StudentType.FULL_TIME);

        university.addCourse(course);
        university.setStudents(Arrays.asList(student));

        boolean result = student.enroll(course, new Date());

        assertTrue("Enrollment should succeed for first course", result);
    }

    @Test
    public void testEnrollFailsWhenStudentHasFiveCourses() {
        university = new University(new GregorianCalendar(2023, Calendar.SEPTEMBER, 1).getTime());
        student = new Student("S1", "ID1", StudentType.FULL_TIME);
        List<Course> currentCourses = new ArrayList<>();
        for (int i = 1; i <= 5; i++) {
            Course c = new Course("C" + i, CourseType.RESEARCH_BASED);
            currentCourses.add(c);
            student.enroll(c, new Date());
        }

        university.setStudents(Arrays.asList(student));
        Course newCourse = new Course("C6", CourseType.PROJECT_BASED);
        university.addCourse(newCourse);

        boolean result = student.enroll(newCourse, new Date());

        assertFalse("Enrollment should fail for sixth course", result);
    }

    @Test
    public void testEnrollInMultipleCoursesSuccessfully() {
        university = new University(new GregorianCalendar(2023, Calendar.SEPTEMBER, 1).getTime());
        
        // Create Courses
        Course c1 = new Course("C1", CourseType.RESEARCH_BASED);
        Course c2 = new Course("C2", CourseType.RESEARCH_BASED);
        university.addCourse(c1);
        university.addCourse(c2);

        // Create Students
        Student s1 = new Student("S1", "ID1", StudentType.FULL_TIME);
        Student s2 = new Student("S2", "ID2", StudentType.PART_TIME);
        university.setStudents(Arrays.asList(s1, s2));

        // Enroll in Courses
        boolean resultS1C1 = s1.enroll(c1, new Date());
        boolean resultS2C1 = s2.enroll(c1, new Date());
        boolean resultS1C2 = s1.enroll(c2, new Date());
        boolean resultS2C2 = s2.enroll(c2, new Date());

        assertTrue("Enrollment should succeed for S1 in C1", resultS1C1);
        assertTrue("Enrollment should succeed for S2 in C1", resultS2C1);
        assertTrue("Enrollment should succeed for S1 in C2", resultS1C2);
        assertTrue("Enrollment should succeed for S2 in C2", resultS2C2);
    }

    @Test
    public void testEnrollInFifthCourseSuccessfully() {
        university = new University(new GregorianCalendar(2023, Calendar.SEPTEMBER, 1).getTime());
        student = new Student("S1", "ID1", StudentType.FULL_TIME);

        // Enrolling in first four courses
        for (int i = 1; i <= 4; i++) {
            Course course = new Course("C" + i, CourseType.RESEARCH_BASED);
            student.enroll(course, new Date());
        }

        university.setStudents(Arrays.asList(student));
        Course fifthCourse = new Course("C5", CourseType.RESEARCH_BASED);
        university.addCourse(fifthCourse);

        boolean result = student.enroll(fifthCourse, new Date());

        assertTrue("Enrollment should succeed for fifth course", result);
    }

    @Test
    public void testEnrollSameCourseTwiceFails() {
        university = new University(new GregorianCalendar(2023, Calendar.SEPTEMBER, 1).getTime());
        course = new Course("C1", CourseType.PROJECT_BASED);
        student = new Student("S1", "ID1", StudentType.PART_TIME);
        student.enroll(course, new Date());

        university.addCourse(course);
        university.setStudents(Arrays.asList(student));

        boolean result = student.enroll(course, new Date());

        assertFalse("Enrollment should fail when enrolling the same course twice", result);
    }
}

/*
compile_result:



run_result:
JUnit version 4.13.2
.....
Time: 0.041

OK (5 tests)


*/