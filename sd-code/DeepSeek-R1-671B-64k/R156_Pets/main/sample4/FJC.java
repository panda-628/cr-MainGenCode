import java.util.ArrayList;
import java.util.List;

/**
 * Represents a house that can contain multiple pets.
 */
class House {
    private List<Pet> pets = new ArrayList<>();

    /**
     * Retrieves a list of all pet names (dogs and cats) living in this house.
     * 
     * @return A list of pet names. Returns null if there are no pets.
     */
public House() {
    }
    public List<String> getPetNames() {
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
     * Adds a pet to this house. The pet must not belong to any existing house.
     * 
     * @param pet The pet to be added.
     * @return false if the pet already belongs to a house; true if added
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
     * Removes a specified pet from this house.
     * 
     * @param pet The pet to be removed.
     * @return false if the pet does not belong to this house; true if removed
     *         successfully.
     */
    public boolean removePet(Pet pet) {
        if (pet.getHouse() != this || !pets.contains(pet)) {
            return false;
        }
        pets.remove(pet);
        pet.setHouse(null);
        return true;
    }

    /**
     * Retrieves pets of a specific type (dog or cat) living in this house.
     * 
     * @param type The type of pet ("Dog" or "Cat").
     * @return A list of pets matching the type. Returns empty list if no matches
     *         found.
     */
    public List<Pet> getPetsOfType(String type) {
        List<Pet> result = new ArrayList<>();
        for (Pet pet : pets) {
            if (("Dog".equals(type) && pet instanceof Dog) ||
                    ("Cat".equals(type) && pet instanceof Cat)) {
                result.add(pet);
            }
        }
        return result;
    }

    /**
     * Counts the number of pets living in this house.
     * 
     * @return The number of pets in the house. Returns 0 if no pets exist.
     */
    public int countPets() {
        return pets.size();
    }

    // Getter and setter for pets
    public List<Pet> getPets() {
        return pets;
    }

    public void setPets(List<Pet> pets) {
        this.pets = pets;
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
     * Makes the pet produce its characteristic noise.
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
    public void makeNoise() {
        // Dog-specific noise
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
    public void makeNoise() {
        // Cat-specific noise
    }
}
/*
 * === COMPILE LOG ===
 * 2025-07-01 17:39:46
 * Compilation SUCCEEDED
 * === END COMPILE LOG ===
 */
