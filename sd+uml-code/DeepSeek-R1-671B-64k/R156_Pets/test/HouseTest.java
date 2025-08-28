import static org.junit.Assert.*;
import org.junit.Test;
import java.util.*;

// Test class for the given scenario
public class HouseTest {

    // Test case 1: Remove existing pet
    @Test
    public void testRemoveExistingPet() {
        // Set up
        House houseX = new House();
        Cat shadow = new Cat("Shadow");
        boolean addPetSuccess = houseX.addPet(shadow);
        assertTrue("Failed to add Shadow to HouseX", addPetSuccess);

        // Action
        boolean removeSuccess = houseX.removePet(shadow);

        // Assertions
        assertTrue("Shadow should have been removed from HouseX", removeSuccess);
        assertEquals("HouseX should have no pets after removing Shadow", 0, houseX.getPetCount());
        // Modified assertion to check for empty pets list after removal.
        assertTrue("HouseX pets list should be empty after removing Shadow", houseX.getPets().isEmpty());
    }

    // Test case 2: Remove non-existent pet
    @Test
    public void testRemoveNonExistentPet() {
        // Set up
        House houseY = new House();
        Dog cooper = new Dog("Cooper");
        Cat mocha = new Cat("Mocha");
        boolean addPetSuccess = houseY.addPet(cooper);
        assertTrue("Failed to add Cooper to HouseY", addPetSuccess);

        // Action
        boolean removeSuccess = houseY.removePet(mocha);

        // Assertions
        assertFalse("Should not be able to remove Mocha from HouseY", removeSuccess);
        assertEquals("HouseY should still have 1 pet (Cooper)", 1, houseY.getPetCount());
        List<String> petNames = houseY.retrievePetNames();
        assertTrue("HouseY should contain Cooper only", petNames.contains("Cooper"));
        // Modified assertion to ensure pets list contains Cooper
        assertFalse("HouseY pets list should not be empty", houseY.getPets().isEmpty());
        assertEquals("HouseY pets list size should be 1", 1, houseY.getPets().size());
    }

    // Test case 3: Remove pet from wrong house
    @Test
    public void testRemovePetFromWrongHouse() {
        // Set up
        House houseZ = new House();
        House houseW = new House();
        Dog bear = new Dog("Bear");
        boolean addBearToHouseZ = houseZ.addPet(bear);
        assertTrue("Failed to add Bear to HouseZ", addBearToHouseZ);

        // Action
        boolean removeSuccess = houseW.removePet(bear);

        // Assertions
        assertFalse("Should not be able to remove Bear from HouseW", removeSuccess);
        assertEquals("HouseW should have no pets", 0, houseW.getPetCount());
        // Modified assertion for empty pets list
        assertTrue("HouseW pets list should be empty", houseW.getPets().isEmpty());
        assertEquals("HouseZ should still contain Bear", 1, houseZ.getPetCount());
        // Modified assertion for non-empty pets list in HouseZ
        assertFalse("HouseZ pets list should not be empty", houseZ.getPets().isEmpty());
        assertEquals("HouseZ pets list size should be 1", 1, houseZ.getPets().size());
    }

    // Test case 4: Remove from empty house
    @Test
    public void testRemoveFromEmptyHouse() {
        // Set up
        House houseV = new House();
        Dog duke = new Dog("Duke");

        // Action
        boolean removeSuccess = houseV.removePet(duke);

        // Assertions
        assertFalse("Should not be able to remove Duke from an empty house", removeSuccess);
        assertEquals("HouseV should still have no pets", 0, houseV.getPetCount());
        // Modified assertion for empty pets list
        assertTrue("HouseV pets list should be empty", houseV.getPets().isEmpty());
    }

    // Test case 5: Remove last pet from house
    @Test
    public void testRemoveLastPetFromHouse() {
        // Set up
        House houseU = new House();
        Cat cleo = new Cat("Cleo");
        boolean addCleoToHouseU = houseU.addPet(cleo);
        assertTrue("Failed to add Cleo to HouseU", addCleoToHouseU);

        // Action
        boolean removeSuccess = houseU.removePet(cleo);

        // Assertions
        assertTrue("Cleo should have been removed from HouseU", removeSuccess);
        assertEquals("HouseU should have no pets after removing the last pet", 0, houseU.getPetCount());
        // Modified assertion for empty pets list after removal
        assertTrue("HouseU pets list should be empty after removing Cleo", houseU.getPets().isEmpty());
    }
}

/*
compile_result:



run_result:
JUnit version 4.13.2
.....
Time: 0.008

OK (5 tests)


*/