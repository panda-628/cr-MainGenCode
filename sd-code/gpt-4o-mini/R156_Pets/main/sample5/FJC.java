import java.util.ArrayList;
import java.util.List;

/**
 * Represents a house that can contain pets.
 */
class House {
    private List<Pet> pets;

    public House() {
        this.pets = new ArrayList<>();
    }

    /**
     * Retrieve a list of all pet names (dogs and cats) living in this house.
     * 
     * @return A list of pet names or null if there are no pets.
     */
    public List<String> getAllPetNames() {
        if (pets.isEmpty()) {
            return null;
        }
        List<String> petNames = new ArrayList<>();
        for (Pet pet : pets) {
            petNames.add(pet.getName());
        }
        return petNames;
    }

    /**
     * Add a pet to the house.
     * 
     * @param pet The pet to add.
     * @return false if the pet already belongs to any house (including this one);
     *         true if added successfully.
     */
    public boolean addPet(Pet pet) {
        if (pet.getHouse() != null) {
            return false; // Pet already belongs to a house
        }
        if (pet.getName() == null) {
            return false;
        }
        pets.add(pet);
        pet.setHouse(this); // Set the house for the pet
        return true;
    }

    /**
     * Remove a specified pet from its current house.
     * 
     * @param pet The pet to remove.
     * @return false if the pet does not belong to this house; true if removed
     *         successfully.
     */
    public boolean removePet(Pet pet) {
        if (!pets.contains(pet)) {
            return false; // Pet does not belong to this house
        }
        pets.remove(pet);
        pet.setHouse(null); // Remove the reference to the house from the pet
        return true;
    }

    /**
     * Retrieve a list of pets of a specific type (dog or cat) that live in this
     * house.
     * 
     * @param type The type of pet to retrieve; can be "dog" or "cat".
     * @return A list of pets of the specified type or an empty list if none found.
     */
    public List<Pet> getPetsByType(String type) {
        List<Pet> filteredPets = new ArrayList<>();
        for (Pet pet : pets) {
            if ((type.equalsIgnoreCase("dog") && pet instanceof Dog) ||
                    (type.equalsIgnoreCase("cat") && pet instanceof Cat)) {
                filteredPets.add(pet);
            }
        }
        return filteredPets;
    }

    /**
     * Count the number of pets in this house.
     * 
     * @return The number of pets, or 0 if there are no pets.
     */
    public int countPets() {
        return pets.size();
    }
}

/**
 * Abstract base class for pets.
 */
abstract class Pet {
    private String name;
    private House house;

public Pet() {
        this.house = null;
    }
    public Pet(String name) {
        this.name = name;
        this.house = null;
    }

    public String getName() {
        return name;
    }

    public House getHouse() {
        return house;
    }

    public void setHouse(House house) {
        this.house = house;
    }

    /**
     * Make noise specific to the pet type.
     * 
     * @return A string representing the noise made by the pet.
     */
    public abstract String makeNoise();
}

/**
 * Represents a dog that can live in a house.
 */
class Dog extends Pet {
public Dog() {
    }
    public Dog(String name) {
        super(name);
    }

    @Override
    public String makeNoise() {
        return "Woof!";
    }
}

/**
 * Represents a cat that can live in a house.
 */
class Cat extends Pet {
public Cat() {
    }
    public Cat(String name) {
        super(name);
    }

    @Override
    public String makeNoise() {
        return "Meow!";
    }
}
/*
 * === COMPILE LOG ===
 * 2025-06-30 10:37:13
 * Compilation SUCCEEDED
 * === END COMPILE LOG ===
 */
