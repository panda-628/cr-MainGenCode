import java.util.ArrayList;
import java.util.List;

class House {
    private List<Pet> pets;

    public House() {
        pets = new ArrayList<>();
    }

    /**
     * Retrieves names of all pets in this house.
     * 
     * @logic Iterates through all pets and collects their names
     * @return List of pet names, or null if no pets exist
     */
    public List<String> retrievePetNames() {
        if (pets.isEmpty())
            return null;
        List<String> names = new ArrayList<>();
        for (Pet pet : pets)
            names.add(pet.getName());
        return names;
    }

    /**
     * Adds a pet to this house maintaining bidirectional relationship
     * 
     * @param pet Pet to be added
     * @return true if addition succeeded, false if pet already has a house
     * @throws IllegalArgumentException if pet is null
     */
    public boolean addPet(Pet pet) {
        if (pet == null)
            throw new IllegalArgumentException("Pet cannot be null");
        if (pet.getHouse() != null)
            return false;
        if (pet.getName() == null) {
            return false;
        }
        if (pets.contains(pet))
            return false;

        pets.add(pet);
        pet.setHouse(this);
        return true;
    }

    /**
     * Removes a pet from this house and clears its house reference
     * 
     * @param pet Pet to be removed
     * @return true if removal succeeded, false if pet doesn't belong here
     * @throws IllegalArgumentException if pet is null
     */
    public boolean removePet(Pet pet) {
        if (pet == null)
            throw new IllegalArgumentException("Pet cannot be null");
        if (pet.getHouse() != this)
            return false;

        boolean removed = pets.remove(pet);
        if (removed)
            pet.setHouse(null);
        return removed;
    }

    /**
     * Filters pets by type using case-insensitive matching
     * 
     * @param type "Dog" or "Cat" (case insensitive)
     * @return List of matching pets, empty list if none found
     */
    public List<Pet> getPetsByType(String type) {
        List<Pet> result = new ArrayList<>();
        for (Pet pet : pets) {
            if (("Dog".equalsIgnoreCase(type) && pet instanceof Dog) ||
                    ("Cat".equalsIgnoreCase(type) && pet instanceof Cat)) {
                result.add(pet);
            }
        }
        return result;
    }

    /**
     * @return Current number of pets in the house
     */
    public int getPetCount() {
        return pets.size();
    }

    // Getters/setters for test instrumentation
    public List<Pet> getPets() {
        return pets;
    }

    public void setPets(List<Pet> pets) {
        this.pets = pets;
    }
}

abstract class Pet {
    private String name;
    private House house;

    /**
     * @return Name of the pet
     */
    public String getName() {
        return name;
    }

    /**
     * Sets pet name with validation
     * 
     * @param newName Non-empty name
     * @return true if name was updated
     */
    public boolean setName(String newName) {
        if (newName == null || newName.trim().isEmpty())
            return false;
        this.name = newName.trim();
        return true;
    }

    /**
     * @return Associated house or null
     */
    public House getHouse() {
        return house;
    }

    /**
     * Internal method for bidirectional relationship management
     * 
     * @param house House reference to set
     */
    void setHouse(House house) {
        this.house = house;
    }

    /**
     * Abstract noise generation method
     * 
     * @return Species-specific sound string
     */
    public abstract String makeNoise();
}

class Dog extends Pet {
    @Override
    public String makeNoise() {
        return "Woof!";
    }
}

class Cat extends Pet {
    @Override
    public String makeNoise() {
        return "Meow!";
    }
}
/*
 * === COMPILE LOG ===
 * 2025-06-27 16:24:49
 * Compilation SUCCEEDED
 * === END COMPILE LOG ===
 */
