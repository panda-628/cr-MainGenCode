import java.util.ArrayList;
import java.util.List;

class House {
    private List<Pet> pets = new ArrayList<>();

    /**
     * Retrieves a list of all pet names (both dogs and cats) living in this house.
     * 
     * @return A list of pet names sorted by insertion order, or null if no pets
     *         exist
     */
    public List<String> retrievePetNames() {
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
     * Adds a pet to this house while maintaining bidirectional relationship
     * integrity
     * 
     * @param pet The pet to be added
     * @return true if addition was successful, false if pet already belongs to any
     *         house
     */
    public boolean addPet(Pet pet) {
        if (pet == null || pet.getHouse() != null) {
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
     * Removes a pet from this house while maintaining bidirectional relationship
     * integrity
     * 
     * @param pet The pet to be removed
     * @return true if removal was successful, false if pet doesn't belong to this
     *         house
     */
    public boolean removePet(Pet pet) {
        if (pet == null || pet.getHouse() != this || !pets.contains(pet)) {
            return false;
        }
        pets.remove(pet);
        pet.setHouse(null);
        return true;
    }

    /**
     * Filters pets by specified type (case-sensitive)
     * 
     * @param type The class name to filter by ("Dog" or "Cat")
     * @return List of matching pets, empty list if none found
     */
    public List<Pet> getPetsByType(String type) {
        List<Pet> result = new ArrayList<>();
        for (Pet pet : pets) {
            if (pet.getClass().getSimpleName().equals(type)) {
                result.add(pet);
            }
        }
        return result;
    }

    /**
     * Counts total pets in this house
     * 
     * @return Number of pets currently residing in the house
     */
    public int getPetCount() {
        return pets.size();
    }
}

abstract class Pet {
    private String name;
    private House house;

    public String getName() {
        return name;
    }

    /**
     * Updates pet name with validation
     * 
     * @param newName The name to set
     * @return true if name was valid and updated, false otherwise
     */
    public boolean setName(String newName) {
        if (newName == null || newName.trim().isEmpty()) {
            return false;
        }
        this.name = newName.trim();
        return true;
    }

    /**
     * Abstract method for noise generation (implementation in subclasses)
     */
    public abstract void makeNoise();

    public House getHouse() {
        return house;
    }

    public void setHouse(House house) {
        this.house = house;
    }
}

class Dog extends Pet {
    /**
     * Generates dog-specific noise
     */
    @Override
    public void makeNoise() {
        // Actual noise implementation would go here
    }
}

class Cat extends Pet {
    /**
     * Generates cat-specific noise
     */
    @Override
    public void makeNoise() {
        // Actual noise implementation would go here
    }
}
/*
 * === COMPILE LOG ===
 * 2025-06-27 13:30:27
 * Compilation SUCCEEDED
 * === END COMPILE LOG ===
 */
