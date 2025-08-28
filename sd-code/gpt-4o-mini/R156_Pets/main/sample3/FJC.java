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

    public House getHouse() {
        return house;
    }

    public void setHouse(House house) {
        this.house = house;
    }

    /**
     * Make the pet make noise.
     * 
     * @return A string representation of the pet's noise.
     */
    public abstract String makeNoise();
}

/**
 * Represents a dog that can make noise.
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
 * Represents a cat that can make noise.
 */
class Cat extends Pet {
public Cat() {
    }
    public Cat(String name) {
        super(name);
    }

    @Override
    public String makeNoise() {
        return "Meow! Meow!";
    }
}

/**
 * Represents a house which can have pets living in it.
 */
class House {
    private List<Pet> pets = new ArrayList<>();

    /**
     * Retrieve a list of all pet names living in the house.
     * 
     * @return A list of pet names, or null if there are no pets.
     */
public House() {
    }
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
     * Add a pet to the house.
     * 
     * @param pet The pet to add.
     * @return true if the pet was added successfully, false if it already belongs
     *         to a house.
     */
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
     * Remove a specified pet from the house.
     * 
     * @param pet The pet to remove.
     * @return true if the pet was removed successfully, false if it does not belong
     *         to this house.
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
     * Retrieve a list of pets of a specific type living in the house.
     * 
     * @param type The type of pet to retrieve (Dog.class or Cat.class).
     * @return A list of pets of the specified type, or an empty list if none found.
     */
    public List<Pet> getPetsByType(Class<? extends Pet> type) {
        List<Pet> filteredPets = new ArrayList<>();
        for (Pet pet : pets) {
            if (type.isInstance(pet)) {
                filteredPets.add(pet);
            }
        }
        return filteredPets;
    }

    /**
     * Count the number of pets in the house.
     * 
     * @return The number of pets in the house.
     */
    public int countPets() {
        return pets.size();
    }
}
/*
 * === COMPILE LOG ===
 * 2025-06-30 10:29:02
 * Compilation SUCCEEDED
 * === END COMPILE LOG ===
 */
