import static org.junit.Assert.*;
import org.junit.Test;
import java.util.List;
public class HousePetTypeTest {

    // Instance variables for test cases
    private House testHouse;

    @Test
    public void tc1_retrieveOnlyDogsFromMixedHouse() {
        // Test Case 1: "Retrieve only dogs from mixed house"

        // SetUp
        testHouse = new House();
        Pet rusty = new Dog("Rusty");
        Pet snowball = new Cat("Snowball");
        Pet zeus = new Dog("Zeus");

        // Adding pets to PetHome1
        assertTrue("Failed to add Rusty to house", testHouse.addPet(rusty));
        assertTrue("Failed to add Snowball to house", testHouse.addPet(snowball));
        assertTrue("Failed to add Zeus to house", testHouse.addPet(zeus));

        // Action: Retrieve pets of type "dog"
        List<Pet> retrievedPets = testHouse.getPetsByType("dog");

        // Assertions
        assertEquals("Unexpected number of dogs retrieved", 2, retrievedPets.size());
        assertTrue("Dog name mismatch at index 0", retrievedPets.get(0).getName().equals("Rusty"));
        assertTrue("Dog name mismatch at index 1", retrievedPets.get(1).getName().equals("Zeus"));
    }

    @Test
    public void tc2_retrieveCatsFromCatOnlyHouse() {
        // Test Case 2: "Retrieve cats from cat-only house"

        // SetUp
        testHouse = new House();
        Pet misty = new Cat("Misty");
        Pet smokey = new Cat("Smokey");

        // Adding pets to PetHome2
        assertTrue("Failed to add Misty to house", testHouse.addPet(misty));
        assertTrue("Failed to add Smokey to house", testHouse.addPet(smokey));

        // Action: Retrieve pets of type "cat"
        List<Pet> retrievedPets = testHouse.getPetsByType("cat");

        // Assertions
        assertEquals("Unexpected number of cats retrieved", 2, retrievedPets.size());
        assertTrue("Cat name mismatch at index 0", retrievedPets.get(0).getName().equals("Misty"));
        assertTrue("Cat name mismatch at index 1", retrievedPets.get(1).getName().equals("Smokey"));
    }

    @Test
    public void tc3_retrieveTypeWithNoMatches() {
        // Test Case 3: "Retrieve type with no matches"

        // SetUp
        testHouse = new House();
        Pet ace = new Dog("Ace");
        Pet king = new Dog("King");

        // Adding pets to PetHome3
        assertTrue("Failed to add Ace to house", testHouse.addPet(ace));
        assertTrue("Failed to add King to house", testHouse.addPet(king));

        // Action: Retrieve pets of type "cat"
        List<Pet> retrievedPets = testHouse.getPetsByType("cat");

        // Assertions
        assertTrue("Expected no cats in the house", retrievedPets.isEmpty());
    }

    @Test
    public void tc4_retrieveFromEmptyHouse() {
        // Test Case 4: "Retrieve from empty house"

        // SetUp
        testHouse = new House();

        // Action: Retrieve pets of type "dog"
        List<Pet> retrievedPets = testHouse.getPetsByType("dog");

        // Assertions
        assertTrue("Expected no dogs in an empty house", retrievedPets.isEmpty());
    }

    @Test
    public void tc5_caseSensitiveTypeRetrieval() {
        // Test Case 5: "Case-sensitive type retrieval"

        // SetUp
        testHouse = new House();
        Pet rover = new Dog("Rover");

        // Adding pets to PetHome5
        assertTrue("Failed to add Rover to house", testHouse.addPet(rover));

        // Action: Retrieve pets of type "DOG" (uppercase)
        List<Pet> retrievedPets = testHouse.getPetsByType("DOG");

        // Assertions
        assertEquals("Unexpected number of matches for case-sensitive type", 1, retrievedPets.size());
        assertTrue("Dog name mismatch for case-insensitive type retrieval", retrievedPets.get(0).getName().equals("Rover"));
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