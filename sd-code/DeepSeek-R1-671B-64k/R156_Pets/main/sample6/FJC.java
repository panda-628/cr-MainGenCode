import java.util.ArrayList;
import java.util.List;

/**
 * Represents a pet with a name and a house association.
 */
abstract class Pet {
    private String name;
    private House house;

    /**
     * Constructs a new Pet with the given name.
     * 
     * @param name The name of the pet
     */
public Pet() {
    }
    public Pet(String name) {
        this.name = name;
    }

    /**
     * Makes the animal-specific noise (implementation in subclasses).
     */
    public abstract void makeNoise();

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
     * Sets the house for this pet. For internal use only - use House.addPet()
     * instead.
     * 
     * @param house The house to associate with this pet
     */
    public void setHouse(House house) {
        this.house = house;
    }
}

/**
 * Represents a Dog type of pet.
 */
class Dog extends Pet {
    /**
     * Constructs a new Dog with the given name.
     * 
     * @param name The name of the dog
     */
public Dog() {
    }
    public Dog(String name) {
        super(name);
    }

    @Override
    public void makeNoise() {
        // Dog noise implementation
    }
}

/**
 * Represents a Cat type of pet.
 */
class Cat extends Pet {
    /**
     * Constructs a new Cat with the given name.
     * 
     * @param name The name of the cat
     */
public Cat() {
    }
    public Cat(String name) {
        super(name);
    }

    @Override
    public void makeNoise() {
        // Cat noise implementation
    }
}

/**
 * Represents a house that can contain multiple pets.
 */
class House {
    private List<Pet> pets = new ArrayList<>();

    /**
     * Retrieves a list of all pet names (both dogs and cats) in this house.
     * 
     * @return List of pet names, or null if no pets exist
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
     * @param pet The pet to add
     * @return false if pet already belongs to a house, true on successful addition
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
     * Removes a pet from this house.
     * 
     * @param pet The pet to remove
     * @return false if pet doesn't belong to this house, true on successful removal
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
     * Retrieves all pets of a specific type in this house.
     * 
     * @param type The class type to filter by (Dog.class or Cat.class)
     * @return List of pets matching the type, empty list if none found
     */
    public <T extends Pet> List<T> getPetsByType(Class<T> type) {
        List<T> result = new ArrayList<>();
        for (Pet pet : pets) {
            if (type.isInstance(pet)) {
                result.add(type.cast(pet));
            }
        }
        return result;
    }

    /**
     * Counts the number of pets in this house.
     * 
     * @return The number of pets, 0 if none exist
     */
    public int countPets() {
        return pets.size();
    }

    // Getters and setters for private properties (required for testing)
    public List<Pet> getPets() {
        return pets;
    }

    public void setPets(List<Pet> pets) {
        this.pets = pets;
    }
}
/*
 * === COMPILE LOG ===
 * 2025-07-01 17:38:16
 * Compilation SUCCEEDED
 * === END COMPILE LOG ===
 */
