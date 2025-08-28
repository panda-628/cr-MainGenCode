import java.util.*;

/**
 * Represents a house that can contain multiple pets (dogs and cats).
 */
class House {
    private Set<Pet> pets = new HashSet<>();

    /**
     * Retrieves a list of all pet names (dogs and cats) living in this house.
     * 
     * @return A list of pet names. Returns null if there are no pets in the house.
     */
public House() {
    }
    public List<String> getAllPetNames() {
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
     * Adds a pet to this house.
     * 
     * @param pet The pet to be added to the house.
     * @return false if the pet already belongs to any house (including this one);
     *         true if the pet is added successfully.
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
     * Removes a specified pet from this house.
     * 
     * @param pet The pet to be removed from the house.
     * @return false if the pet does not belong to this house;
     *         true if it is removed successfully.
     */
    public boolean removePet(Pet pet) {
        if (!pets.contains(pet) || pet.getHouse() != this) {
            return false;
        }
        pets.remove(pet);
        pet.setHouse(null);
        return true;
    }

    /**
     * Retrieves a list of pets of a specific type (dog or cat) that live in this
     * house.
     * 
     * @param type The type of pet to retrieve ("dog" or "cat", case-insensitive).
     * @return A list of pets of the specified type. Returns an empty list if there
     *         are
     *         no pets of that type or if the type is invalid.
     */
    public List<Pet> getPetsOfType(String type) {
        List<Pet> result = new ArrayList<>();
        if (type == null)
            return result;

        String normalizedType = type.toLowerCase();
        for (Pet pet : pets) {
            if ("dog".equals(normalizedType) && pet instanceof Dog) {
                result.add(pet);
            } else if ("cat".equals(normalizedType) && pet instanceof Cat) {
                result.add(pet);
            }
        }
        return result;
    }

    /**
     * Counts the number of pets in this house.
     * 
     * @return The number of pets in the house. Returns 0 if there are no pets.
     */
    public int countPets() {
        return pets.size();
    }

    // Getter and setter for pets property (required for testing)
    public Set<Pet> getPets() {
        return new HashSet<>(pets);
    }

    public void setPets(Set<Pet> pets) {
        // Clear current pets
        for (Pet pet : new HashSet<>(this.pets)) {
            removePet(pet);
        }
        // Add new pets
        for (Pet pet : pets) {
            addPet(pet);
        }
    }
}

/**
 * Abstract base class representing a pet.
 */
abstract class Pet {
    private String name;
    private House house;

public Pet() {
    }
    public Pet(String name) {
        this.name = name;
    }

    /**
     * Instructs the pet to make its characteristic noise.
     */
    public abstract void makeNoise();

    // Getters and setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public House getHouse() {
        return house;
    }

    /**
     * Sets the house for this pet. This method is used internally to maintain
     * the bidirectional relationship between House and Pet.
     * 
     * @param house The house to associate with this pet.
     */
    void setHouse(House house) {
        this.house = house;
    }
}

/**
 * Represents a dog, a type of pet.
 */
class Dog extends Pet {
public Dog() {
    }
    public Dog(String name) {
        super(name);
    }

    @Override
    public void makeNoise() {
        // Dog makes noise (implementation not specified)
    }
}

/**
 * Represents a cat, a type of pet.
 */
class Cat extends Pet {
public Cat() {
    }
    public Cat(String name) {
        super(name);
    }

    @Override
    public void makeNoise() {
        // Cat makes noise (implementation not specified)
    }
}
/*
 * === COMPILE LOG ===
 * 2025-07-01 17:44:06
 * Compilation SUCCEEDED
 * === END COMPILE LOG ===
 */
