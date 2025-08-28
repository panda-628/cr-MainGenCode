import static org.junit.Assert.*;
import org.junit.Test;
import java.util.Date;
public class UniversityTest {

    // Test Case 1: "Add new research course succeeds"
    @Test
    public void tc1_AddNewResearchCourseSucceeds() {
        // Setup
        University university = new University(new Date());
        Course courseC1 = new Course("C1", CourseType.RESEARCH_BASED);

        // Act
        boolean result = university.addCourse(courseC1);

        // Assert
        assertTrue("The course should be successfully added", result);
    }

    // Test Case 2: "Add duplicate course fails"
    @Test
    public void tc2_AddDuplicateCourseFails() {
        // Setup
        University university = new University(new Date());
        Course courseC1 = new Course("C1", CourseType.PROJECT_BASED);
        university.addCourse(courseC1);

        // Act
        boolean result = university.addCourse(courseC1);

        // Assert
        assertFalse("Adding a duplicate course should fail", result);
    }

    // Test Case 3: "Add second unique course succeeds"
    @Test
    public void tc3_AddSecondUniqueCourseSucceeds() {
        // Setup
        University university = new University(new Date());
        Course courseC1 = new Course("C1", CourseType.RESEARCH_BASED);
        Course courseC2 = new Course("C2", CourseType.PROJECT_BASED);
        university.addCourse(courseC1);

        // Act
        boolean result = university.addCourse(courseC2);

        // Assert
        assertTrue("Adding a second unique course should succeed", result);
    }

    // Test Case 4: "Add to empty course list succeeds"
    @Test
    public void tc4_AddToEmptyCourseListSucceeds() {
        // Setup
        University university = new University(new Date());
        Course courseC1 = new Course("C1", CourseType.RESEARCH_BASED);

        // Act
        boolean result = university.addCourse(courseC1);

        // Assert
        assertTrue("Adding to an empty course list should succeed", result);
    }

    // Test Case 5: "Add 10th course succeeds"
    @Test
    public void tc5_Add10thCourseSucceeds() {
        // Setup
        University university = new University(new Date());
        for (int i = 1; i <= 9; i++) {
            university.addCourse(new Course("C" + i, CourseType.RESEARCH_BASED));
        }
        Course courseC10 = new Course("C10", CourseType.PROJECT_BASED);

        // Act
        boolean result = university.addCourse(courseC10);

        // Assert
        assertTrue("Adding the 10th course should succeed", result);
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
 * Time: 0.022
 * 
 * OK (5 tests)
 * 
 * 
 */