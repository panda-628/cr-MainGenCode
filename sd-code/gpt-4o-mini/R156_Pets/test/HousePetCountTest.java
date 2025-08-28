import static org.junit.Assert.*;
import org.junit.Test;
import java.util.ArrayList;
import java.util.List;
public class HousePetCountTest {

    @Test
    public void testCountPetsInPopulatedHouse() {
        // Test Case 1: Count pets in populated house

        // SetUp
        House countHouse1 = new House();
        Dog dog1 = new Dog("Buster");
        Cat cat1 = new Cat("Princess");
        Dog dog2 = new Dog("Sam");
        countHouse1.addPet(dog1);
        countHouse1.addPet(cat1);
        countHouse1.addPet(dog2);

        // Action
        int petCount = countHouse1.getPetCount();

        // Assertion
        assertEquals("Pet count mismatch for populated house.", 3, petCount);
    }

    @Test
    public void testCountAfterAdditions() {
        // Test Case 2: Count after additions

        // SetUp
        House countHouse2 = new House();
        Cat cat1 = new Cat("Tiger");
        Dog dog1 = new Dog("Wolf");
        countHouse2.addPet(cat1);
        countHouse2.addPet(dog1);

        // Action
        int petCount = countHouse2.getPetCount();

        // Assertion
        assertEquals("Pet count mismatch after multiple additions.", 2, petCount);
    }

    @Test
    public void testCountAfterRemoval() {
        // Test Case 3: Count after removal

        // SetUp
        House countHouse3 = new House();
        Dog dog1 = new Dog("Chief");
        Cat cat1 = new Cat("Queen");
        countHouse3.addPet(dog1);
        countHouse3.addPet(cat1);
        countHouse3.removePet(dog1);

        // Action
        int petCount = countHouse3.getPetCount();

        // Assertion
        assertEquals("Pet count mismatch after removal.", 1, petCount);
    }

    @Test
    public void testCountEmptyHouse() {
        // Test Case 4: Count empty house

        // SetUp
        House countHouse4 = new House();

        // Action
        int petCount = countHouse4.getPetCount();

        // Assertion
        assertEquals("Pet count mismatch for empty house.", 0, petCount);
    }

    @Test
    public void testCountBoundary() {
        // Test Case 5: Count boundary (10+ pets)

        // SetUp
        House countHouse5 = new House();
        List<Cat> cats = new ArrayList<>();
        for (int i = 1; i <= 10; i++) {
            cats.add(new Cat("Cat" + i));
        }
        for (Cat cat : cats) {
            countHouse5.addPet(cat);
        }

        // Action
        int petCount = countHouse5.getPetCount();

        // Assertion
        assertEquals("Pet count mismatch for house with 10+ pets.", 10, petCount);
    }
}

/*
compile_result:



run_result:
JUnit version 4.13.2
.....
Time: 0.015

OK (5 tests)


*/