import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Represents a house that can contain multiple pets (dogs or cats).
 * Maintains bidirectional relationships with pets and provides
 * operations for managing pets according to computational requirements.
 */
class House {
    private List<Pet> pets = new ArrayList<>();

    /**
     * Retrieves a list of all pet names (dogs and cats) living in this house.
     * 
     * @return A list of all pet names. Returns null if there are no pets.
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
     * Adds a pet to the house. Maintains bidirectional relationship.
     * 
     * @param pet The pet to be added.
     * @return false if the pet already belongs to any house; true if added
     *         successfully.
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
     * Removes a specified pet from this house. Maintains bidirectional
     * relationship.
     * 
     * @param pet The pet to be removed.
     * @return false if the pet does not belong to this house; true if removed
     *         successfully.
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
     * Retrieves pets of a specific type (dog or cat) living in this house.
     * 
     * @param type The type of pet ("dog" or "cat", case-insensitive).
     * @return List of matching pets. Returns empty list if none found.
     */
    public List<Pet> getPetsByType(String type) {
        if (pets.isEmpty()) {
            return Collections.emptyList();
        }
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
     * Counts the number of pets in this house.
     * 
     * @return The number of pets (0 if empty).
     */
    public int countPets() {
        return pets.size();
    }

    /**
     * Gets an unmodifiable view of pets in this house.
     * 
     * @return Unmodifiable list of pets.
     */
    public List<Pet> getPets() {
        return Collections.unmodifiableList(pets);
    }

    /**
     * Sets the entire list of pets (for testing). Maintains bidirectional
     * relationships.
     * 
     * @param pets New list of pets (must all be homeless).
     * @throws IllegalArgumentException If any pet already has a house.
     */
    public void setPets(List<Pet> pets) {
        // Validate all new pets are homeless
        for (Pet pet : pets) {
            if (pet.getHouse() != null) {
                throw new IllegalArgumentException("Pet " + pet.getName() + " already has a house");
            }
        }

        // Clear existing pets
        for (Pet pet : new ArrayList<>(this.pets)) {
            removePet(pet);
        }

        // Add new pets
        for (Pet pet : pets) {
            this.pets.add(pet);
            pet.setHouse(this);
        }
    }
}

/**
 * Abstract base class for pets with common properties and behavior.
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
     * Makes species-specific noise.
     * 
     * @return String representation of the noise.
     */
    public abstract String makeNoise();

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public House getHouse() {
        return house;
    }

    public void setHouse(House house) {
        this.house = house;
    }
}

/**
 * Represents a dog pet.
 */
class Dog extends Pet {
public Dog() {
    }
    public Dog(String name) {
        super(name);
    }

    @Override
    public String makeNoise() {
        return "Woof";
    }
}

/**
 * Represents a cat pet.
 */
class Cat extends Pet {
public Cat() {
    }
    public Cat(String name) {
        super(name);
    }

    @Override
    public String makeNoise() {
        return "Meow";
    }
}
/*
 * === COMPILE LOG ===
 * 2025-07-01 17:37:41
 * Compilation SUCCEEDED
 * === END COMPILE LOG ===
 */
