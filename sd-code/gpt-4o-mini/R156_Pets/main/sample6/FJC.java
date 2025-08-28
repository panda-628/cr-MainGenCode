import java.util.ArrayList;
import java.util.List;

/**
 * Represents a generic Pet with a name.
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
     * Make the pet make its noise.
     * 
     * @return The sound the pet makes.
     */
    public abstract String makeNoise();
}

/**
 * Represents a Dog that extends Pet.
 */
class Dog extends Pet {

public Dog() {
    }
    public Dog(String name) {
        super(name);
    }

    @Override
    public String makeNoise() {
        return "Bark";
    }
}

/**
 * Represents a Cat that extends Pet.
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

/**
 * Represents a House that can contain pets.
 */
class House {
    private List<Pet> pets;

    public House() {
        pets = new ArrayList<>();
    }

    /**
     * Retrieve a list of all pet names living in the house.
     * 
     * @return A list of pet names, or null if no pets exist.
     */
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
     * Add a pet to the house.
     * 
     * @param pet The pet to be added.
     * @return True if the pet is added successfully, false if the pet already
     *         belongs to any house.
     */
    public boolean addPet(Pet pet) {
        for (Pet existingPet : pets) {
            if (existingPet.getName().equals(pet.getName())) {
                return false; // Pet already exists in this or another house.
            }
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
     * @return True if the pet is removed successfully, false if the pet does not
     *         belong to this house.
     */
    public boolean removePet(Pet pet) {
        if (pets.contains(pet)) {
            pets.remove(pet);
            return true;
        }
        return false; // Pet does not belong to this house.
    }

    /**
     * Retrieve a list of pets of a specific type living in the house.
     * 
     * @param type The type of pet (Dog or Cat).
     * @return A list of pets of the specified type, or an empty list if none exist.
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
     * @return The number of pets in the house, or 0 if there are none.
     */
    public int countPets() {
        return pets.size();
    }
}
/*
 * === COMPILE LOG ===
 * 2025-06-30 10:32:24
 * Compilation SUCCEEDED
 * === END COMPILE LOG ===
 */
