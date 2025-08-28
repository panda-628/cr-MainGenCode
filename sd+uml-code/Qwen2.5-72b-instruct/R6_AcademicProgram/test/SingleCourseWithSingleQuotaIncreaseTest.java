
import static org.junit.Assert.*;
import java.util.ArrayList;
import java.util.Date;
import org.junit.Test;
public class SingleCourseWithSingleQuotaIncreaseTest {
    @Test
    public void tc1_SingleCourseWithSingleQuotaIncrease() {
        // Testing: Instructor's total remaining quota
        Instructor instructor = new Instructor("John", "Doe", "Professor", "Software Engineering");
        Course course = new Course("Software Engineering Fundamentals", "SE101", new Date(), new Date(),
                new String[] { "Monday" }, 20, 10);
        instructor.getCourses().add(course);

        course.increaseQuotaBy(5);

        int expectedRemainingQuota = 25;
        int actualRemainingQuota = instructor.getRemainingQuota();
        assertEquals("Remaining quota mismatch after single quota increase", expectedRemainingQuota,
                actualRemainingQuota);
    }

    @Test
    public void tc2_SingleCourseWithSingleQuotaDecrease() {
        // Testing: Instructor's total remaining quota
        Instructor instructor = new Instructor("John", "Doe", "Professor", "Software Engineering");
        Course course = new Course("Data Structures", "DS101", new Date(), new Date(), new String[] { "Wednesday" }, 30,
                10);
        instructor.getCourses().add(course);

        course.decreaseQuotaBy(8);

        int expectedRemainingQuota = 22;
        int actualRemainingQuota = instructor.getRemainingQuota();
        assertEquals("Remaining quota mismatch after single quota decrease", expectedRemainingQuota,
                actualRemainingQuota);
    }

    @Test
    public void tc3_MultipleCoursesWithNoQuotaChanges() {
        // Testing: Instructor's total remaining quotas
        Instructor instructor = new Instructor("John", "Doe", "Professor", "Software Engineering");
        Course course1 = new Course("Database Systems", "DB101", new Date(), new Date(), new String[] { "Tuesday" }, 15,
                10);
        Course course2 = new Course("Operating Systems", "OS101", new Date(), new Date(), new String[] { "Thursday" },
                25, 10);
        Course course3 = new Course("Computer Networks", "CN101", new Date(), new Date(), new String[] { "Friday" }, 35,
                10);

        instructor.getCourses().add(course1);
        instructor.getCourses().add(course2);
        instructor.getCourses().add(course3);

        int expectedRemainingQuota1 = 15;
        int expectedRemainingQuota2 = 25;
        int expectedRemainingQuota3 = 35;

        assertEquals("Remaining quota mismatch for course 1", expectedRemainingQuota1, course1.getQuota());
        assertEquals("Remaining quota mismatch for course 2", expectedRemainingQuota2, course2.getQuota());
        assertEquals("Remaining quota mismatch for course 3", expectedRemainingQuota3, course3.getQuota());
    }

    @Test
    public void tc4_MultipleCoursesWithQuotaIncreaseOnOneCourse() {
        // Testing: Instructor's total remaining quotas
        Instructor instructor = new Instructor("John", "Doe", "Professor", "Software Engineering");
        Course course1 = new Course("Software Engineering Principles", "SE201", new Date(), new Date(),
                new String[] { "Monday" }, 20, 10);
        Course course2 = new Course("Advanced Software Engineering", "SE202", new Date(), new Date(),
                new String[] { "Tuesday" }, 25, 10);

        instructor.getCourses().add(course1);
        instructor.getCourses().add(course2);

        course1.increaseQuotaBy(10);

        int expectedRemainingQuota1 = 30;
        int expectedRemainingQuota2 = 25;

        assertEquals("Remaining quota mismatch for course 1 after increase", expectedRemainingQuota1,
                course1.getQuota());
        assertEquals("Remaining quota mismatch for course 2", expectedRemainingQuota2, course2.getQuota());
    }

    @Test
    public void tc5_MultipleCoursesWithQuotaIncreaseAndDecrease() {
        // Testing: Instructor's total remaining quotas
        Instructor instructor = new Instructor("John", "Doe", "Professor", "Software Engineering");
        Course course1 = new Course("Introduction to Programming", "CS101", new Date(), new Date(),
                new String[] { "Monday" }, 18, 10);
        Course course2 = new Course("Data Structures", "CS102", new Date(), new Date(), new String[] { "Tuesday" }, 22,
                10);
        Course course3 = new Course("Algorithms", "CS103", new Date(), new Date(), new String[] { "Wednesday" }, 28,
                10);

        instructor.getCourses().add(course1);
        instructor.getCourses().add(course2);
        instructor.getCourses().add(course3);

        course2.increaseQuotaBy(6);
        course3.decreaseQuotaBy(4);

        int expectedRemainingQuota1 = 18;
        int expectedRemainingQuota2 = 28;
        int expectedRemainingQuota3 = 24;

        assertEquals("Remaining quota mismatch for course 1", expectedRemainingQuota1, course1.getQuota());
        assertEquals("Remaining quota mismatch for course 2 after increase", expectedRemainingQuota2,
                course2.getQuota());
        assertEquals("Remaining quota mismatch for course 3 after decrease", expectedRemainingQuota3,
                course3.getQuota());
    }
}

/*
 * compile_result:
 * 
 * 
 * 
 * run_result:
 * JUnit version 4.13.2
 * .....
 * Time: 0.01
 * 
 * OK (5 tests)
 * 
 * 
 */