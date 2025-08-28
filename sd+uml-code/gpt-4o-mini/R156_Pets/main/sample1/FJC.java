import java.util.ArrayList;
import java.util.List;

/**
 * The House class represents a house that can contain pets.
 */
class House {
    private List<Pet> pets = new ArrayList<>();

    /**
     * Retrieve a list of all pet names (dogs and cats) living in this house.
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
     * @return false if the pet already belongs to any house (including this one);
     *         true if the pet is added successfully.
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
     * @param pet The pet to be removed.
     * @return false if the pet does not belong to this house; true if it is removed
     *         successfully.
     */
    public boolean removePet(Pet pet) {
        if (!pets.contains(pet)) {
            return false; // Pet is not in this house
        }
        pets.remove(pet);
        pet.setHouse(null); // Clear the house reference from the pet
        return true;
    }

    /**
     * Retrieve a list of pets of a specific type (dog or cat) that live in this
     * house.
     * 
     * @param type The type of pet ("Dog" or "Cat").
     * @return A list of pets of the specified type, or an empty list if there are
     *         no pets of that type.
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
 * The Pet class represents an abstract pet with a name and a house.
 */
abstract class Pet {
    private String name;
    private House house;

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
     * @param newName The new name for the pet.
     * @return true if the name is successfully updated.
     */
    public boolean setName(String newName) {
        this.name = newName;
        return true;
    }

    /**
     * Make noise according to the type of pet.
     * This method is abstract and should be implemented by subclasses.
     */
    public abstract void makeNoise();

    /**
     * Get the house of the pet.
     * 
     * @return The house of the pet.
     */
    public House getHouse() {
        return house;
    }

    /**
     * Set the house for the pet.
     * 
     * @param house The house to be set for the pet.
     */
    protected void setHouse(House house) {
        this.house = house;
    }
}

/**
 * The Dog class represents a dog, which is a type of pet.
 */
class Dog extends Pet {
    @Override
    public void makeNoise() {
        // Logic for dog noise
        System.out.println("Woof!");
    }
}

/**
 * The Cat class represents a cat, which is a type of pet.
 */
class Cat extends Pet {
    @Override
    public void makeNoise() {
        // Logic for cat noise
        System.out.println("Meow!");
    }
}
/*
 * === COMPILE LOG ===
 * 2025-06-30 15:23:28
 * Compilation SUCCEEDED
 * === END COMPILE LOG ===
 */
