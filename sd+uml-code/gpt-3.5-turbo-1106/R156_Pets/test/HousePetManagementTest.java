import static org.junit.Assert.*;
import org.junit.Test;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
public class HousePetManagementTest {

    @Test
    public void testAddNewPetToEmptyHouse() {
        // Test Case 1: "Add new pet to empty house"

        // Setup
        House homeA = new House();
        Dog rex = new Dog("Rex"); // No house assigned

        // Action
        boolean result = homeA.addPet(rex);

        // Assertions
        assertTrue("Adding new pet to empty house should return true", result);
        assertFalse("House should not be empty after adding a pet", homeA.getPets().isEmpty()); // Modified to ensure
                                                                                                // not empty
        assertTrue("House should contain the pet after adding", homeA.getPets().contains(rex));
    }

    @Test
    public void testAddPetAlreadyInAnotherHouse() {
        // Test Case 2: "Add pet already in another house"

        // Setup
        House homeB = new House();
        House homeC = new House();
        Cat oliver = new Cat("Oliver");

        // Pre-condition
        homeB.addPet(oliver);

        // Action
        boolean result = homeC.addPet(oliver);

        // Assertions
        assertFalse("Adding pet already in another house should return false", result);
        assertTrue("The original house should still contain the pet", homeB.getPets().contains(oliver));
        assertTrue("The original house should not be empty", !homeB.getPets().isEmpty()); // Ensure not empty
        assertTrue("The new house should be empty after failed addition", homeC.getPets().isEmpty()); // Modified to
                                                                                                      // verify empty
    }

    @Test
    public void testAddSamePetTwiceToSameHouse() {
        // Test Case 3: "Add same pet twice to same house"

        // Setup
        House homeD = new House();
        Dog rocky = new Dog("Rocky");

        // Action
        boolean firstAddResult = homeD.addPet(rocky);
        boolean secondAddResult = homeD.addPet(rocky);

        // Assertions
        assertTrue("First addition of pet to house should succeed", firstAddResult);
        assertFalse("Attempting to add the same pet again should fail", secondAddResult);
        assertEquals("House should contain only one instance of the pet", 1, homeD.getPetCount());
        assertFalse("House should not be empty", homeD.getPets().isEmpty()); // Modified to ensure not empty
    }

    @Test
    public void testAddMultipleUniquePets() {
        // Test Case 4: "Add multiple unique pets"

        // Setup
        House homeE = new House();
        Dog bella = new Dog("Bella");
        Cat lucy = new Cat("Lucy");

        // Action
        boolean addBellaResult = homeE.addPet(bella);
        boolean addLucyResult = homeE.addPet(lucy);

        // Assertions
        assertTrue("Adding Bella to the house should succeed", addBellaResult);
        assertTrue("Adding Lucy to the house should succeed", addLucyResult);
        assertEquals("House should contain two pets after additions", 2, homeE.getPetCount());
        assertFalse("House should not be empty", homeE.getPets().isEmpty()); // Modified to ensure not empty
        assertTrue("House should contain Bella after addition", homeE.getPets().contains(bella));
        assertTrue("House should contain Lucy after addition", homeE.getPets().contains(lucy));
    }

    @Test
    public void testAddPetWithNullName() {
        // Test Case 5: "Add pet with null name"

        // Setup
        House homeF = new House();
        Dog nullNameDog = new Dog(null);

        // Action
        boolean result = homeF.addPet(nullNameDog);

        // Assertions
        assertFalse("Adding pet with null name should not succeed", result);
        assertFalse("House should contain the null-named pet", homeF.getPets().contains(nullNameDog));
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
 * Time: 0.011
 * 
 * OK (5 tests)
 * 
 * 
 */