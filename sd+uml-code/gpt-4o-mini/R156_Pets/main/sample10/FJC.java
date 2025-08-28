import java.util.ArrayList;
import java.util.List;

/**
 * Represents a house that can have multiple pets (dogs and cats).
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
     * Add a pet to the house.
     * 
     * @param pet The pet to be added.
     * @return true if the pet is added successfully; false if the pet already
     *         belongs to another house.
     */
    public boolean addPet(Pet pet) {
        if (pet.getHouse() != null) {
            return false; // Pet already has a house
        }
        if (pet.getName() == null) {
            return false;
        }
        pets.add(pet);
        pet.setHouse(this); // Set back reference
        return true;
    }

    /**
     * Remove a specified pet from the current house.
     * 
     * @param pet The pet to be removed.
     * @return true if the pet is removed successfully; false if the pet does not
     *         belong to this house.
     */
    public boolean removePet(Pet pet) {
        if (!pets.contains(pet)) {
            return false; // Pet does not belong to this house
        }
        pets.remove(pet);
        pet.setHouse(null); // Clear back reference
        return true;
    }

    /**
     * Retrieve a list of pets of a specific type (dog or cat).
     * 
     * @param type The type of pets to retrieve ("dog" or "cat").
     * @return A list of pets of the specified type or an empty list if there are
     *         none.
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
     * Count the number of pets in the house.
     * 
     * @return The number of pets; returns 0 if there are no pets.
     */
    public int getPetCount() {
        return pets.size();
    }
}

/**
 * Abstract class representing a pet with a name.
 */
abstract class Pet {
    private String name;
    private House house;

    public Pet(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public boolean setName(String newName) {
        this.name = newName;
        return true;
    }

    public abstract void makeNoise();

    public House getHouse() {
        return house;
    }

    protected void setHouse(House house) {
        this.house = house;
    }
}

/**
 * Class representing a dog, a type of pet.
 */
class Dog extends Pet {
    public Dog(String name) {
        super(name);
    }

    @Override
    public void makeNoise() {
        // Dog makes a barking noise
    }
}

/**
 * Class representing a cat, a type of pet.
 */
class Cat extends Pet {
    public Cat(String name) {
        super(name);
    }

    @Override
    public void makeNoise() {
        // Cat makes a meowing noise
    }
}
/*
 * === COMPILE LOG ===
 * 2025-06-30 15:22:42
 * Compilation SUCCEEDED
 * === END COMPILE LOG ===
 */
