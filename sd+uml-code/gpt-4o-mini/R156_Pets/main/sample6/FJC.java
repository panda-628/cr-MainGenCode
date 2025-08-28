import java.util.ArrayList;
import java.util.List;

/**
 * Represents a house that can have multiple pets.
 */
class House {
    private List<Pet> pets;

    public House() {
        this.pets = new ArrayList<>();
    }

    /**
     * Retrieve a list of all pet names living in this house.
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
     * Add a pet to the house.
     * 
     * @param pet The pet to be added.
     * @return true if the pet is added successfully, false if it already belongs to
     *         any house.
     */
    public boolean addPet(Pet pet) {
        if (pet.getHouse() != null) {
            return false; // Pet already belongs to a house
        }
        if (pet.getName() == null) {
            return false;
        }
        pets.add(pet);
        pet.setHouse(this); // Set this house as the pet's house
        return true;
    }

    /**
     * Remove a specified pet from this house.
     * 
     * @param pet The pet to be removed.
     * @return true if the pet is removed successfully, false if it does not belong
     *         to this house.
     */
    public boolean removePet(Pet pet) {
        if (!pets.contains(pet)) {
            return false; // Pet does not belong to this house
        }
        pets.remove(pet);
        pet.setHouse(null); // Clear the pet's house reference
        return true;
    }

    /**
     * Retrieve a list of pets of a specific type that live in this house.
     * 
     * @param type The type of pet to retrieve ("Dog" or "Cat").
     * @return A list of pets of the specified type or an empty list if none exist.
     */
    public List<Pet> getPetsByType(String type) {
        List<Pet> filteredPets = new ArrayList<>();
        for (Pet pet : pets) {
            if ((type.equalsIgnoreCase("Dog") && pet instanceof Dog) ||
                    (type.equalsIgnoreCase("Cat") && pet instanceof Cat)) {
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
    }

    /**
     * Get the name of the pet.
     * 
     * @return The name of the pet.
     */
    public String getName() {
        return name;
    }

    /**
     * Set a new name for the pet.
     * 
     * @param newName The new name to set.
     * @return true if the name is changed successfully, false if the new name is
     *         the same.
     */
    public boolean setName(String newName) {
        if (this.name.equals(newName)) {
            return false; // Name is the same
        }
        this.name = newName;
        return true;
    }

    /**
     * Make noise specific to the pet type.
     * This method should be implemented by subclasses.
     */
    public abstract void makeNoise();

    /**
     * Get the house where the pet currently resides.
     * 
     * @return The house of the pet.
     */
    public House getHouse() {
        return house;
    }

    /**
     * Set the house of the pet.
     * 
     * @param house The house to set for the pet.
     */
    public void setHouse(House house) {
        this.house = house;
    }
}

/**
 * Represents a dog, which is a type of pet.
 */
class Dog extends Pet {

    public Dog(String name) {
        super(name);
    }

    /**
     * Make dog noise (bark).
     */
    @Override
    public void makeNoise() {
        // Dog makes barking sound
    }
}

/**
 * Represents a cat, which is a type of pet.
 */
class Cat extends Pet {

    public Cat(String name) {
        super(name);
    }

    /**
     * Make cat noise (meow).
     */
    @Override
    public void makeNoise() {
        // Cat makes meowing sound
    }
}
/*
 * === COMPILE LOG ===
 * 2025-06-30 15:21:49
 * Compilation SUCCEEDED
 * === END COMPILE LOG ===
 */
