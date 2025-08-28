import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

class House {
    private List<Pet> pets = new ArrayList<>();

    /**
     * Retrieves a list of all pet names (dogs and cats) living in this house.
     * 
     * @return A list of pet names, or null if there are no pets in the house
     */
    public List<String> retrievePetNames() {
        if (pets.isEmpty()) {
            return null;
        }
        List<String> names = new ArrayList<>();
        for (Pet pet : pets) {
            names.add(pet.getName());
        }
        return names;
    }

    /**
     * Adds a pet to this house. The pet must not already belong to any house
     * (including this one).
     * 
     * @param pet The pet to add
     * @return true if the pet was added successfully, false if the pet already
     *         belongs to a house
     * @throws IllegalArgumentException if the pet is null
     */
    public boolean addPet(Pet pet) {
        if (pet == null) {
            throw new IllegalArgumentException("Pet cannot be null");
        }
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
     * Removes a specified pet from this house.
     * 
     * @param pet The pet to remove
     * @return true if the pet was removed successfully, false if the pet does not
     *         belong to this house
     * @throws IllegalArgumentException if the pet is null
     */
    public boolean removePet(Pet pet) {
        if (pet == null) {
            throw new IllegalArgumentException("Pet cannot be null");
        }
        if (pet.getHouse() != this) {
            return false;
        }
        boolean removed = pets.remove(pet);
        if (removed) {
            pet.setHouse(null);
        }
        return removed;
    }

    /**
     * Retrieves all pets of a specific type (Dog or Cat) living in this house.
     * 
     * @param type The type of pet to retrieve, case-insensitive ("Dog" or "Cat")
     * @return A list of pets of the specified type, empty list if none found
     * @throws IllegalArgumentException if the type is not "Dog" or "Cat"
     */
    public List<Pet> getPetsByType(String type) {
        if (type == null || (!type.equalsIgnoreCase("Dog") && !type.equalsIgnoreCase("Cat"))) {
            throw new IllegalArgumentException("Type must be Dog or Cat");
        }
        List<Pet> result = new ArrayList<>();
        for (Pet pet : pets) {
            if (type.equalsIgnoreCase("Dog") && pet instanceof Dog) {
                result.add(pet);
            } else if (type.equalsIgnoreCase("Cat") && pet instanceof Cat) {
                result.add(pet);
            }
        }
        return Collections.unmodifiableList(result);
    }

    /**
     * Counts the number of pets in this house.
     * 
     * @return The number of pets
     */
    public int getPetCount() {
        return pets.size();
    }
}

abstract class Pet {
    private String name;
    private House house;

    /**
     * Gets the name of the pet.
     * 
     * @return The pet's name
     */
    public String getName() {
        return name;
    }

    /**
     * Sets the name of the pet.
     * 
     * @param newName The new name for the pet
     * @return true if the name was set successfully, false if the new name is null
     *         or empty
     */
    public boolean setName(String newName) {
        if (newName == null || newName.trim().isEmpty()) {
            return false;
        }
        this.name = newName;
        return true;
    }

    /**
     * Makes the noise specific to the pet.
     * 
     * @return A string representing the noise the pet makes
     */
    public abstract String makeNoise();

    /**
     * Gets the house where the pet lives.
     * 
     * @return The house instance, or null if the pet is not in a house
     */
    public House getHouse() {
        return house;
    }

    /**
     * Sets the house where the pet lives.
     * 
     * @param house The house instance
     */
    public void setHouse(House house) {
        this.house = house;
    }
}

class Dog extends Pet {
    @Override
    public String makeNoise() {
        return "Woof";
    }
}

class Cat extends Pet {
    @Override
    public String makeNoise() {
        return "Meow";
    }
}
/*
 * === COMPILE LOG ===
 * 2025-06-27 13:30:18
 * Compilation SUCCEEDED
 * === END COMPILE LOG ===
 */
