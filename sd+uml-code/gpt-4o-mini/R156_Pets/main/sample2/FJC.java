import java.util.ArrayList;
import java.util.List;

/**
 * The House class represents a house that can have multiple pets (Dogs and
 * Cats).
 */
class House {
    private List<Pet> pets;

    public House() {
        this.pets = new ArrayList<>();
    }

    /**
     * Retrieve a list of all pet names (dogs and cats) living in this house.
     * 
     * @return A list of pet names or null if there are no pets.
     */
    public List<String> retrievePetNames() {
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
     * Add a pet to this house.
     * 
     * @param pet The pet to be added.
     * @return true if the pet is added successfully, false if the pet already
     *         belongs to a house.
     */
    public boolean addPet(Pet pet) {
        if (pet.getHouse() != null) {
            return false; // Pet already belongs to a house
        }
        if (pet.getName() == null) {
            return false;
        }
        pets.add(pet);
        pet.setHouse(this); // Set back-reference
        return true;
    }

    /**
     * Remove a specified pet from this house.
     * 
     * @param pet The pet to be removed.
     * @return true if the pet is removed successfully, false if the pet does not
     *         belong to this house.
     */
    public boolean removePet(Pet pet) {
        if (!pets.contains(pet)) {
            return false; // Pet does not belong to this house
        }
        pets.remove(pet);
        pet.setHouse(null); // Clear back-reference
        return true;
    }

    /**
     * Get a list of pets of a specific type (dog or cat) that live in this house.
     * 
     * @param type The type of pet to retrieve ("dog" or "cat").
     * @return A list of pets of the specified type or an empty list if none found.
     */
    public List<Pet> getPetsByType(String type) {
        List<Pet> filteredPets = new ArrayList<>();
        for (Pet pet : pets) {
            if ((type.equalsIgnoreCase("dog") && pet instanceof Dog) ||
                    (type.equalsIgnoreCase("cat") && pet instanceof Cat)) {
                filteredPets.add(pet);
            }
        }
        return filteredPets;
    }

    /**
     * Count the number of pets in this house.
     * 
     * @return The number of pets, or 0 if there are no pets.
     */
    public int getPetCount() {
        return pets.size();
    }
}

/**
 * The abstract Pet class represents a generic pet with a name and a house.
 */
abstract class Pet {
    private String name;
    private House house;

    public Pet(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public boolean setName(String newName) {
        this.name = newName;
        return true;
    }

    public abstract void makeNoise();

    public House getHouse() {
        return house;
    }

    public void setHouse(House house) {
        this.house = house;
    }
}

/**
 * The Dog class represents a dog pet.
 */
class Dog extends Pet {
    public Dog(String name) {
        super(name);
    }

    @Override
    public void makeNoise() {
        // Implementation for dog's noise
    }
}

/**
 * The Cat class represents a cat pet.
 */
class Cat extends Pet {
    public Cat(String name) {
        super(name);
    }

    @Override
    public void makeNoise() {
        // Implementation for cat's noise
    }
}
/*
 * === COMPILE LOG ===
 * 2025-06-30 15:21:34
 * Compilation SUCCEEDED
 * === END COMPILE LOG ===
 */
