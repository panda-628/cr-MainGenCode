import java.util.ArrayList;
import java.util.List;

/**
 * Represents a pet with a name and a reference to its owner (House).
 */
abstract class Pet {
    private String name;
    private House house;

public Pet() {
    }
    public Pet(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public House getHouse() {
        return house;
    }

    public void setHouse(House house) {
        this.house = house;
    }

    /**
     * Makes a noise (abstract method to be implemented by Dog and Cat).
     * 
     * @return A string representing the noise.
     */
    public abstract String makeNoise();
}

/**
 * Represents a dog that is a type of pet.
 */
class Dog extends Pet {
public Dog() {
    }
    public Dog(String name) {
        super(name);
    }

    @Override
    public String makeNoise() {
        return "Woof!";
    }
}

/**
 * Represents a cat that is a type of pet.
 */
class Cat extends Pet {
public Cat() {
    }
    public Cat(String name) {
        super(name);
    }

    @Override
    public String makeNoise() {
        return "Meow!";
    }
}

/**
 * Represents a house that can contain pets.
 */
class House {
    private List<Pet> pets;

    public House() {
        this.pets = new ArrayList<>();
    }

    /**
     * Adds a pet to the house.
     * 
     * @param pet The pet to be added.
     * @return true if the pet is added successfully, false if it already belongs to
     *         any house.
     */
    public boolean addPet(Pet pet) {
        if (pet.getHouse() != null || pet.getName() == null) {
            return false;
        }
        pet.setHouse(this);
        pets.add(pet);
        return true;
    }

    /**
     * Removes a pet from the house.
     * 
     * @param pet The pet to be removed.
     * @return true if the pet is removed successfully, false if it does not belong
     *         to the given current house.
     */
    public boolean removePet(Pet pet) {
        if (pet.getHouse() != this) {
            return false;
        }
        pet.setHouse(null);
        pets.remove(pet);
        return true;
    }

    /**
     * Retrieves a list of all pet names.
     * 
     * @return A list of pet names, or null if there are no pets.
     */
    public List<String> getPetNames() {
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
     * Retrieves a list of pets of a specific type.
     * 
     * @param type The type of pet to retrieve (either "dog" or "cat").
     * @return A list of pets of the specified type.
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
     * Counts the number of pets in the house.
     * 
     * @return The number of pets in the house.
     */
    public int getPetCount() {
        return pets.size();
    }
}
/*
 * === COMPILE LOG ===
 * 2025-06-30 00:42:30
 * Compilation SUCCEEDED
 * === END COMPILE LOG ===
 */
