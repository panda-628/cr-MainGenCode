import java.util.ArrayList;
import java.util.List;

/**
 * Represents a house where pets can live.
 */
class House {
    private List<Pet> pets = new ArrayList<>();

    /**
     * Retrieves a list of all pet names live in the house.
     * 
     * @return List of pet names, or null if no pets.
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
     * Adds a pet to the house. Returns false if the pet already belongs to another
     * house.
     * 
     * @param pet The pet to add.
     * @return true if the pet is added successfully, false otherwise.
     */
    public boolean addPet(Pet pet) {
        if (pet.getHouse() != null) {
            return false;
        }
        if (pet.getName() == null) {
            return false;
        }
        pets.add(pet);
        pet.setHouse(this);
        return true;
    }

    /**
     * Removes a specified pet from its current house. Returns false if the pet does
     * not belong to the given house.
     * 
     * @param pet The pet to remove.
     * @return true if the pet is removed successfully, false otherwise.
     */
    public boolean removePet(Pet pet) {
        if (pet.getHouse() != this) {
            return false;
        }
        pets.remove(pet);
        pet.setHouse(null);
        return true;
    }

    /**
     * Retrieves a list of pets of a specific type that live in a particular house.
     * 
     * @param type The type of pet (e.g., "dog", "cat").
     * @return List of pets of the specified type, or an empty list if no pets of
     *         that type.
     */
    public List<Pet> getPetsByType(String type) {
        List<Pet> petsByType = new ArrayList<>();
        for (Pet pet : pets) {
            if (pet.getClass().getSimpleName().equalsIgnoreCase(type)) {
                petsByType.add(pet);
            }
        }
        return petsByType;
    }

    /**
     * Counts the number of pets in a particular house.
     * 
     * @return The count of pets.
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

    /**
     * Retrieves the name of the pet.
     * 
     * @return The name of the pet.
     */
    public String getName() {
        return name;
    }

    /**
     * Sets the new name of the pet.
     * 
     * @param newName The new name to set.
     * @return true if the name is set successfully, false if the new name is null.
     */
    public boolean setName(String newName) {
        if (newName == null) {
            return false;
        }
        this.name = newName;
        return true;
    }

    /**
     * Makes a noise based on the pet's type.
     */
    public abstract void makeNoise();

    /**
     * Retrieves the house to which the pet belongs.
     * 
     * @return The house to which the pet belongs.
     */
    public House getHouse() {
        return house;
    }

    /**
     * Sets the house to which the pet belongs.
     * 
     * @param house The house to set.
     */
    public void setHouse(House house) {
        this.house = house;
    }
}

/**
 * Represents a dog, a type of pet.
 */
class Dog extends Pet {
    /**
     * Makes a noise by barking.
     */
    @Override
    public void makeNoise() {
        System.out.println("Bark");
    }
}

/**
 * Represents a cat, a type of pet.
 */
class Cat extends Pet {
    /**
     * Makes a noise by meowing.
     */
    @Override
    public void makeNoise() {
        System.out.println("Meow");
    }
}
/*
 * === COMPILE LOG ===
 * 2025-06-28 22:05:27
 * Compilation SUCCEEDED
 * === END COMPILE LOG ===
 */
