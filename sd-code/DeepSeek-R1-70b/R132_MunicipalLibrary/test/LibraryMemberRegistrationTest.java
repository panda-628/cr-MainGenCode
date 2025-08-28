
import static org.junit.Assert.*;
import org.junit.Test;
import java.util.*;
// Other required imports
public class LibraryMemberRegistrationTest {
    // Do not generate @Before public void setUp() {...}

    @Test
    public void tc1_UniqueFullName() {
        // Test logic
        Library library = new Library();
        boolean result = library.registerMember("Alice", "Brown");

        // Assertions
        assertTrue("Expected to successfully register a unique member.", result);
    }

    @Test
    public void tc2_ExactNameDuplicate() {
        // Test logic
        Library library = new Library();
        library.registerMember("Alice", "Brown");
        boolean result = library.registerMember("Alice", "Brown");

        // Assertions
        assertFalse("Expected registration to fail for an exact-name duplicate.", result);
    }

    @Test
    public void tc3_SameSurnameDifferentFirstName() {
        // Test logic
        Library library = new Library();
        library.registerMember("Alice", "Brown");
        boolean result = library.registerMember("Bob", "Brown");

        // Assertions
        assertTrue("Expected to successfully register a member with a different first name but same surname.", result);
    }

    @Test
    public void tc4_SameFirstNameDifferentSurname() {
        // Test logic
        Library library = new Library();
        library.registerMember("Alice", "Brown");
        boolean result = library.registerMember("Alice", "Green");

        // Assertions
        assertTrue("Expected to successfully register a member with the same first name but different surname.",
                result);
    }

    @Test
    public void tc5_NoFirstNameOrSurname() {
        // Test logic
        Library library = new Library();
        boolean resultFirstNameNull = library.registerMember("Alice", null);
        boolean resultSurnameNull = library.registerMember(null, "Brown");

        // Assertions
        assertFalse("Expected registration to fail when surname is null.", resultFirstNameNull);
        assertFalse("Expected registration to fail when first name is null.", resultSurnameNull);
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