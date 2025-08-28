import java.util.ArrayList;
import java.util.List;

/**
 * Represents a house that can contain multiple pets.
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
     * Add a pet to this house.
     * 
     * @param pet The pet to be added.
     * @return false if the pet already belongs to any house (including this one);
     *         true if added successfully.
     */
    public boolean addPet(Pet pet) {
        if (pet.getHouse() != null) {
            return false; // Pet already has a house
        }
        if (pet.getName() == null) {
            return false;
        }
        pets.add(pet);
        pet.setHouse(this); // Set back-reference to this house
        return true;
    }

    /**
     * Remove a specified pet from this house.
     * 
     * @param pet The pet to be removed.
     * @return false if the pet does not belong to this house; true if removed
     *         successfully.
     */
    public boolean removePet(Pet pet) {
        if (!pets.contains(pet)) {
            return false; // Pet not found in this house
        }
        pets.remove(pet);
        pet.setHouse(null); // Remove back-reference
        return true;
    }

    /**
     * Retrieve a list of pets of a specific type (dog or cat) that live in this
     * house.
     * 
     * @param type The type of pet to retrieve ("dog" or "cat").
     * @return A list of pets of the specified type or an empty list if none found.
     */
    public List<Pet> getPetsByType(String type) {
        List<Pet> result = new ArrayList<>();
        for (Pet pet : pets) {
            if (type.equalsIgnoreCase("dog") && pet instanceof Dog) {
                result.add(pet);
            } else if (type.equalsIgnoreCase("cat") && pet instanceof Cat) {
                result.add(pet);
            }
        }
        return result;
    }

    /**
     * Count the number of pets in this house.
     * 
     * @return The number of pets in this house, or 0 if there are none.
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
        this.house = null;
    }

    /**
     * Get the name of this pet.
     * 
     * @return The name of the pet.
     */
    public String getName() {
        return name;
    }

    /**
     * Set a new name for this pet.
     * 
     * @param newName The new name to be set.
     * @return true if the name is changed successfully.
     */
    public boolean setName(String newName) {
        this.name = newName;
        return true;
    }

    /**
     * Abstract method for making noise, to be implemented by subclasses.
     */
    public abstract void makeNoise();

    /**
     * Get the house this pet belongs to.
     * 
     * @return The house of the pet.
     */
    public House getHouse() {
        return house;
    }

    /**
     * Set the house for this pet.
     * 
     * @param house The house to be set for the pet.
     */
    protected void setHouse(House house) {
        this.house = house;
    }
}

/**
 * Class representing a Dog, which is a type of Pet.
 */
class Dog extends Pet {
    public Dog(String name) {
        super(name);
    }

    @Override
    public void makeNoise() {
        // A dog barks
    }
}

/**
 * Class representing a Cat, which is a type of Pet.
 */
class Cat extends Pet {
    public Cat(String name) {
        super(name);
    }

    @Override
    public void makeNoise() {
        // A cat meows
    }
}
/*
 * === COMPILE LOG ===
 * 2025-06-30 15:21:18
 * Compilation SUCCEEDED
 * === END COMPILE LOG ===
 */
