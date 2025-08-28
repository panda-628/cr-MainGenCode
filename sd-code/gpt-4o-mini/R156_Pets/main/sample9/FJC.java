import java.util.ArrayList;
import java.util.List;

/**
 * Represents a generic pet with a name.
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

    public void setName(String name) {
        this.name = name;
    }

    /**
     * Make noise specific to the type of pet.
     * 
     * @return Noise made by the pet.
     */
    public abstract String makeNoise();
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

    @Override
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
     * Retrieves a list of all pet names living in the house.
     * 
     * @return A list of pet names, or null if there are no pets.
     */
    public List<String> getAllPetNames() {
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
     * Adds a pet to the house.
     * 
     * @param pet The pet to add.
     * @return true if the pet is added successfully, false if the pet already
     *         belongs to any house.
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
     * Removes a specified pet from the house.
     * 
     * @param pet The pet to remove.
     * @return true if the pet is removed successfully, false if the pet does not
     *         belong to this house.
     */
    public boolean removePet(Pet pet) {
        if (pet == null || !pets.contains(pet)) {
            return false;
        }
        pets.remove(pet);
        return true;
    }

    /**
     * Retrieves a list of pets of a specific type.
     * 
     * @param type The type of pet (e.g., "Dog" or "Cat").
     * @return A list of pets of the specified type, or an empty list if there are
     *         none.
     */
    public List<Pet> getPetsByType(String type) {
        List<Pet> filteredPets = new ArrayList<>();
        for (Pet pet : pets) {
            if (type.equalsIgnoreCase("Dog") && pet instanceof Dog) {
                filteredPets.add(pet);
            } else if (type.equalsIgnoreCase("Cat") && pet instanceof Cat) {
                filteredPets.add(pet);
            }
        }
        return filteredPets;
    }

    /**
     * Counts the number of pets in the house.
     * 
     * @return The number of pets, or 0 if there are none.
     */
    public int countPets() {
        return pets.size();
    }
}
/*
 * === COMPILE LOG ===
 * 2025-06-30 10:29:47
 * Compilation SUCCEEDED
 * === END COMPILE LOG ===
 */
