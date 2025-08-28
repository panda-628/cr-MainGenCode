import java.util.ArrayList;
import java.util.List;

/**
 * Represents a pet which can be a dog or a cat.
 */
abstract class Pet {
    private String name;

public Pet() {
    }
    public Pet(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }
}

/**
 * Represents a dog, which is a type of pet.
 */
class Dog extends Pet {
public Dog() {
    }
    public Dog(String name) {
        super(name);
    }

    public String makeNoise() {
        return "Woof!";
    }
}

/**
 * Represents a cat, which is a type of pet.
 */
class Cat extends Pet {
public Cat() {
    }
    public Cat(String name) {
        super(name);
    }

    public String makeNoise() {
        return "Meow!";
    }
}

/**
 * Represents a house that can have multiple pets (dogs and cats).
 */
class House {
    private List<Pet> pets;

    public House() {
        this.pets = new ArrayList<>();
    }

    /**
     * Retrieve a list of all pet names living in this house.
     * 
     * @return A list of pet names or null if there are no pets.
     */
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
     * Add a pet to the house.
     * 
     * @param pet The pet to be added.
     * @return false if the pet already belongs to any house; true if added
     *         successfully.
     */
    public boolean addPet(Pet pet) {
        if (pet == null || pets.contains(pet)) {
            return false;
        }
        if (pet.getName() == null) {
            return false;
        }
        pets.add(pet);
        return true;
    }

    /**
     * Remove a specified pet from the house.
     * 
     * @param pet The pet to be removed.
     * @return false if the pet does not belong to this house; true if removed
     *         successfully.
     */
    public boolean removePet(Pet pet) {
        if (!pets.contains(pet)) {
            return false;
        }
        pets.remove(pet);
        return true;
    }

    /**
     * Retrieve a list of pets of a specific type (dog or cat) living in this house.
     * 
     * @param petType The class type of the pet (Dog.class or Cat.class).
     * @return A list of pets of the specified type or an empty list if none found.
     */
    public List<Pet> getPetsByType(Class<? extends Pet> petType) {
        List<Pet> filteredPets = new ArrayList<>();
        for (Pet pet : pets) {
            if (petType.isInstance(pet)) {
                filteredPets.add(pet);
            }
        }
        return filteredPets;
    }

    /**
     * Count the number of pets in this house.
     * 
     * @return The number of pets or 0 if there are no pets.
     */
    public int countPets() {
        return pets.size();
    }
}
/*
 * === COMPILE LOG ===
 * 2025-06-30 10:32:22
 * Compilation SUCCEEDED
 * === END COMPILE LOG ===
 */
