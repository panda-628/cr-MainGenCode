import static org.junit.Assert.*;
import org.junit.Test;
import java.util.*;

// Other required imports
public class StudentCourseDropTest {

    private University university;
    private Student student;
    private Course course;

    @Test
    public void dropWithinFirstTwoWeeksSucceeds() {
        university = new University(new GregorianCalendar(2023, Calendar.SEPTEMBER, 1).getTime());
        student = new Student("S1", "001", StudentType.FULL_TIME);
        course = new Course("C1", CourseType.RESEARCH_BASED);

        student.enroll(course, new Date());
        university.setStudents(Arrays.asList(student));
        university.addCourse(course);

        Date dropDate = new GregorianCalendar(2023, Calendar.SEPTEMBER, 10).getTime();
        boolean result = student.drop(course, dropDate, university);

        assertTrue("Drop within first two weeks should succeed", result);
    }

    @Test
    public void dropAfterTwoWeeksFails() {
        university = new University(new GregorianCalendar(2023, Calendar.SEPTEMBER, 1).getTime());
        student = new Student("S1", "002", StudentType.PART_TIME);
        course = new Course("C1", CourseType.PROJECT_BASED);

        student.enroll(course, new Date());
        university.setStudents(Arrays.asList(student));
        university.addCourse(course);

        Date dropDate = new GregorianCalendar(2023, Calendar.SEPTEMBER, 16).getTime();
        boolean result = student.drop(course, dropDate, university);

        assertFalse("Drop after two weeks should fail", result);
    }

    @Test
    public void dropNonEnrolledCourseFails() {
        university = new University(new GregorianCalendar(2023, Calendar.SEPTEMBER, 1).getTime());
        student = new Student("S1", "003", StudentType.FULL_TIME);
        Course c1 = new Course("C1", CourseType.RESEARCH_BASED);
        Course c2 = new Course("C2", CourseType.RESEARCH_BASED);

        student.enroll(c1, new Date());

        university.setStudents(Arrays.asList(student));
        university.addCourse(c1);
        university.addCourse(c2);

        Date dropDate = new GregorianCalendar(2023, Calendar.SEPTEMBER, 5).getTime();
        boolean result = student.drop(c2, dropDate, university);

        assertFalse("Drop non-enrolled course should fail", result);
    }

    @Test
    public void dropOnExactly14thDaySucceeds() {
        university = new University(new GregorianCalendar(2023, Calendar.SEPTEMBER, 1).getTime());
        student = new Student("S1", "004", StudentType.PART_TIME);
        course = new Course("C1", CourseType.PROJECT_BASED);

        student.enroll(course, new Date());
        university.setStudents(Arrays.asList(student));
        university.addCourse(course);

        Date dropDate = new GregorianCalendar(2023, Calendar.SEPTEMBER, 14).getTime();
        boolean result = student.drop(course, dropDate, university);

        assertTrue("Drop on exactly 14th day should succeed", result);
    }

    @Test
    public void dropOn15thDayFails() {
        university = new University(new GregorianCalendar(2023, Calendar.SEPTEMBER, 1).getTime());
        student = new Student("S1", "005", StudentType.FULL_TIME);
        course = new Course("C1", CourseType.RESEARCH_BASED);

        student.enroll(course, new Date());
        university.setStudents(Arrays.asList(student));
        university.addCourse(course);

        Date dropDate = new GregorianCalendar(2023, Calendar.SEPTEMBER, 15).getTime();
        boolean result = student.drop(course, dropDate, university);

        assertFalse("Drop on 15th day should fail", result);
    }
}

/*
compile_result:



run_result:
JUnit version 4.13.2
.....
Time: 0.028

OK (5 tests)


*/