import java.util.ArrayList;
import java.util.List;

/**
 * Represents a pet with a name and a reference to its house.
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

    public void setHouse(House house) {
        this.house = house;
    }

    public House getHouse() {
        return house;
    }

    public abstract String makeNoise();
}

/**
 * Represents a Dog, which is a type of Pet.
 */
class Dog extends Pet {
public Dog() {
    }
    public Dog(String name) {
        super(name);
    }

    @Override
    public String makeNoise() {
        return "Woof! Woof!";
    }
}

/**
 * Represents a Cat, which is a type of Pet.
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
    private List<Pet> pets = new ArrayList<>();

    /**
     * Adds a pet to the house.
     * 
     * @param pet The pet to be added.
     * @return true if the pet was added successfully, false if the pet already
     *         belongs to a house.
     */
public House() {
    }
    public boolean addPet(Pet pet) {
        if (pet.getHouse() != null) {
            return false; // Pet already belongs to another house
        }
        if (pet.getName() == null) {
            return false;
        }
        pets.add(pet);
        pet.setHouse(this);
        return true;
    }

    /**
     * Removes a specified pet from the house.
     * 
     * @param pet The pet to be removed.
     * @return true if the pet was removed successfully, false if the pet does not
     *         belong to this house.
     */
    public boolean removePet(Pet pet) {
        if (!pets.contains(pet)) {
            return false; // Pet does not belong to this house
        }
        pets.remove(pet);
        pet.setHouse(null);
        return true;
    }

    /**
     * Retrieves a list of all pet names living in the house.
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
     * Retrieves a list of pets of a specific type that live in the house.
     * 
     * @param petType The class type of the pet (Dog.class or Cat.class).
     * @return A list of pets of the specified type, or an empty list if none exist.
     */
    public <T extends Pet> List<T> getPetsByType(Class<T> petType) {
        List<T> filteredPets = new ArrayList<>();
        for (Pet pet : pets) {
            if (petType.isInstance(pet)) {
                filteredPets.add(petType.cast(pet));
            }
        }
        return filteredPets;
    }

    /**
     * Counts the number of pets in the house.
     * 
     * @return The number of pets in the house, or 0 if there are none.
     */
    public int countPets() {
        return pets.size();
    }
}
/*
 * === COMPILE LOG ===
 * 2025-06-30 10:34:15
 * Compilation SUCCEEDED
 * === END COMPILE LOG ===
 */
