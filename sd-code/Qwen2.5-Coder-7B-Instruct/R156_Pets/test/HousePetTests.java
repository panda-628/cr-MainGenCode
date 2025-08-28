import static org.junit.Assert.*;
import org.junit.Test;
import java.util.List;
public class HousePetTests {

    @Test
    public void tc1_RetrieveNamesFromHouseWithMultiplePets() {
        // Test logic for "Retrieve names from house with multiple pets"
        
        // Step 1: Create House "Home1"
        House home1 = new House();

        // Step 2: Add Dog named "Buddy" to Home1
        Pet buddy = new Dog("Buddy");
        boolean buddyAdded = home1.addPet(buddy);
        assertTrue("Failed to add Dog 'Buddy' to the house", buddyAdded);

        // Step 3: Add Cat named "Whiskers" to Home1
        Pet whiskers = new Cat("Whiskers");
        boolean whiskersAdded = home1.addPet(whiskers);
        assertTrue("Failed to add Cat 'Whiskers' to the house", whiskersAdded);

        // Action: Retrieve pet names from Home1
        List<String> petNames = home1.retrievePetNames();

        // Expected Output: List containing ["Buddy", "Whiskers"]
        assertEquals("Pet names mismatch", List.of("Buddy", "Whiskers"), petNames);
    }

    @Test
    public void tc2_RetrieveNamesFromHouseWithSinglePet() {
        // Test logic for "Retrieve names from house with single pet"
        
        // Step 1: Create House "Home2"
        House home2 = new House();

        // Step 2: Add Cat named "Mittens" to Home2
        Pet mittens = new Cat("Mittens");
        boolean mittensAdded = home2.addPet(mittens);
        assertTrue("Failed to add Cat 'Mittens' to the house", mittensAdded);

        // Action: Retrieve pet names from Home2
        List<String> petNames = home2.retrievePetNames();

        // Expected Output: List containing ["Mittens"]
        assertEquals("Pet names mismatch for single pet", List.of("Mittens"), petNames);
    }

    @Test
    public void tc3_RetrieveNamesFromEmptyHouse() {
        // Test logic for "Retrieve names from empty house"
        
        // Step 1: Create House "Home3" (no pets)
        House home3 = new House();

        // Action: Retrieve pet names from Home3
        List<String> petNames = home3.retrievePetNames();

        // Expected Output: Empty list
        assertTrue("Expected an empty list for pet names in an empty house", petNames.isEmpty());
    }

    @Test
    public void tc4_RetrieveNamesAfterPetRemoval() {
        // Test logic for "Retrieve names after pet removal"
        
        // Step 1: Create House "Home4"
        House home4 = new House();

        // Step 2: Add Dog "Max" and Cat "Luna"
        Pet max = new Dog("Max");
        Pet luna = new Cat("Luna");
        assertTrue("Failed to add Dog 'Max'", home4.addPet(max));
        assertTrue("Failed to add Cat 'Luna'", home4.addPet(luna));

        // Step 3: Remove "Max" from Home4
        boolean maxRemoved = home4.removePet(max);
        assertTrue("Failed to remove Dog 'Max'", maxRemoved);

        // Action: Retrieve pet names from Home4
        List<String> petNames = home4.retrievePetNames();

        // Expected Output: List containing ["Luna"]
        assertEquals("Pet names mismatch after pet removal", List.of("Luna"), petNames);
    }

    @Test
    public void tc5_RetrieveNamesFromHouseWithSameNamePets() {
        // Test logic for "Retrieve names from house with same-name pets"
        
        // Step 1: Create House "Home5"
        House home5 = new House();

        // Step 2: Add Dog "Spot" and Cat "Spot"
        Pet dogSpot = new Dog("Spot");
        Pet catSpot = new Cat("Spot");
        assertTrue("Failed to add Dog 'Spot'", home5.addPet(dogSpot));
        assertTrue("Failed to add Cat 'Spot'", home5.addPet(catSpot));

        // Action: Retrieve pet names from Home5
        List<String> petNames = home5.retrievePetNames();

        // Expected Output: List containing ["Spot", "Spot"]
        assertEquals("Pet names mismatch for pets with the same name", List.of("Spot", "Spot"), petNames);
    }
}

/*
compile_result:



run_result:
JUnit version 4.13.2
.....
Time: 0.009

OK (5 tests)


*/