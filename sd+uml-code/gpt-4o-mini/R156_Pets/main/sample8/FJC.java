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
     * Retrieve a list of all pet names (dogs and cats) living in the house.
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
     *         belongs to any house.
     */
    public boolean addPet(Pet pet) {
        if (pet.getHouse() != null) {
            return false; // Pet already belongs to another house
        }
        if (pet.getName() == null) {
            return false;
        }
        pets.add(pet);
        pet.setHouse(this); // Set the house for the pet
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
        pet.setHouse(null); // Remove the house reference from the pet
        return true;
    }

    /**
     * Retrieve a list of pets of a specific type (dog or cat) that live in this
     * house.
     * 
     * @param type The type of pets to retrieve ("Dog" or "Cat").
     * @return A list of pets of the specified type or an empty list if there are
     *         none.
     */
    public List<Pet> getPetsByType(String type) {
        List<Pet> result = new ArrayList<>();
        for (Pet pet : pets) {
            if (type.equalsIgnoreCase("Dog") && pet instanceof Dog) {
                result.add(pet);
            } else if (type.equalsIgnoreCase("Cat") && pet instanceof Cat) {
                result.add(pet);
            }
        }
        return result;
    }

    /**
     * Count the number of pets in the house.
     * 
     * @return The number of pets in the house; returns 0 if there are no pets.
     */
    public int getPetCount() {
        return pets.size();
    }
}

/**
 * Abstract class representing a pet with a name and a house.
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
     * @return The pet's name.
     */
    public String getName() {
        return name;
    }

    /**
     * Set a new name for the pet.
     * 
     * @param newName The new name for the pet.
     * @return true if the name is successfully changed; false if the new name is
     *         null or empty.
     */
    public boolean setName(String newName) {
        if (newName == null || newName.isEmpty()) {
            return false;
        }
        this.name = newName;
        return true;
    }

    /**
     * Make noise according to the type of pet.
     * This method needs to be implemented by subclasses.
     */
    public abstract void makeNoise();

    /**
     * Get the house the pet belongs to.
     * 
     * @return The house the pet lives in.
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
 * Represents a dog, which is a type of pet.
 */
class Dog extends Pet {
    public Dog(String name) {
        super(name);
    }

    @Override
    public void makeNoise() {
        // Implementation for dog noise
        System.out.println("Bark!");
    }
}

/**
 * Represents a cat, which is a type of pet.
 */
class Cat extends Pet {
    public Cat(String name) {
        super(name);
    }

    @Override
    public void makeNoise() {
        // Implementation for cat noise
        System.out.println("Meow!");
    }
}
/*
 * === COMPILE LOG ===
 * 2025-06-30 15:22:41
 * Compilation SUCCEEDED
 * === END COMPILE LOG ===
 */
