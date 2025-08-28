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
     * Retrieve a list of all pet names living in this house.
     * 
     * @return A list of pet names, or null if there are no pets.
     */
    public List<String> retrievePetNames() {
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
     * @param pet The pet to be added.
     * @return True if the pet was added successfully, false if the pet already
     *         belongs to a house.
     */
    public boolean addPet(Pet pet) {
        if (pet.getHouse() != null) {
            return false; // Pet already belongs to a house
        }
        if (pet.getName() == null) {
            return false;
        }
        pets.add(pet);
        pet.setHouse(this); // Set the pet's house
        return true;
    }

    /**
     * Remove a specified pet from this house.
     * 
     * @param pet The pet to be removed.
     * @return True if the pet was removed successfully, false if the pet does not
     *         belong to this house.
     */
    public boolean removePet(Pet pet) {
        if (!pets.contains(pet)) {
            return false; // Pet does not belong to this house
        }
        pets.remove(pet);
        pet.setHouse(null); // Remove the pet's house reference
        return true;
    }

    /**
     * Retrieve a list of pets of a specific type (dog or cat) that live in this
     * house.
     * 
     * @param type The type of pet to retrieve ("Dog" or "Cat").
     * @return A list of pets of the specified type, or an empty list if there are
     *         none.
     */
    public List<Pet> getPetsByType(String type) {
        List<Pet> result = new ArrayList<>();
        for (Pet pet : pets) {
            if ((type.equalsIgnoreCase("Dog") && pet instanceof Dog) ||
                    (type.equalsIgnoreCase("Cat") && pet instanceof Cat)) {
                result.add(pet);
            }
        }
        return result;
    }

    /**
     * Count the number of pets in this house.
     * 
     * @return The number of pets, or 0 if there are none.
     */
    public int getPetCount() {
        return pets.size();
    }
}

/**
 * Abstract class representing a pet.
 */
abstract class Pet {
    private String name;
    private House house;

    public Pet(String name) {
        this.name = name;
        this.house = null; // Initially, the pet has no house
    }

    public String getName() {
        return name;
    }

    public boolean setName(String newName) {
        this.name = newName;
        return true; // Assuming name change is always successful
    }

    public abstract void makeNoise(); // Abstract method for making noise

    public House getHouse() {
        return house;
    }

    protected void setHouse(House house) {
        this.house = house; // Set the house reference
    }
}

/**
 * Represents a dog, which is a specific type of pet.
 */
class Dog extends Pet {
    public Dog(String name) {
        super(name);
    }

    @Override
    public void makeNoise() {
        // Implementation for dog's noise
        System.out.println("Bark");
    }
}

/**
 * Represents a cat, which is a specific type of pet.
 */
class Cat extends Pet {
    public Cat(String name) {
        super(name);
    }

    @Override
    public void makeNoise() {
        // Implementation for cat's noise
        System.out.println("Meow");
    }
}
/*
 * === COMPILE LOG ===
 * 2025-06-30 15:22:42
 * Compilation SUCCEEDED
 * === END COMPILE LOG ===
 */
