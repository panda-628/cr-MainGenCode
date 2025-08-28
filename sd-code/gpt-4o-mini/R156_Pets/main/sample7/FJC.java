import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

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
     * Make the pet make noise.
     * 
     * @return A string representing the sound the pet makes.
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
     * Retrieve a list of all pet names living in this house.
     * 
     * @return A list of pet names, or null if no pets exist.
     */
    public List<String> getAllPetNames() {
        if (pets.isEmpty()) {
            return null;
        }
        return pets.stream().map(Pet::getName).collect(Collectors.toList());
    }

    /**
     * Add a pet to the house.
     * 
     * @param pet The pet to be added.
     * @return True if the pet is added successfully, false if it already belongs to
     *         a house.
     */
    public boolean addPet(Pet pet) {
        if (pets.contains(pet)) {
            return false; // Pet already belongs to this house.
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
     * @return True if the pet is removed successfully, false if it does not belong
     *         to this house.
     */
    public boolean removePet(Pet pet) {
        if (!pets.contains(pet)) {
            return false; // Pet not found in this house.
        }
        pets.remove(pet);
        return true;
    }

    /**
     * Retrieve a list of pets of a specific type that live in this house.
     * 
     * @param petType The class type of the pet (Dog.class or Cat.class).
     * @return A list of pets of the specified type, or an empty list if none exist.
     */
    public List<Pet> getPetsByType(Class<? extends Pet> petType) {
        return pets.stream()
                .filter(petType::isInstance)
                .collect(Collectors.toList());
    }

    /**
     * Count the number of pets in this house.
     * 
     * @return The number of pets, or 0 if there are none.
     */
    public int countPets() {
        return pets.size();
    }
}
/*
 * === COMPILE LOG ===
 * 2025-06-30 10:29:00
 * Compilation SUCCEEDED
 * === END COMPILE LOG ===
 */
