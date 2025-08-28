import java.util.ArrayList;
import java.util.List;

class House {
    private List<Pet> pets = new ArrayList<>();

    /**
     * Retrieves names of all pets in the house.
     * 
     * @return List of pet names in insertion order, null if no pets exist
     */
    public List<String> retrievePetNames() {
        if (pets.isEmpty())
            return null;
        List<String> names = new ArrayList<>();
        for (Pet pet : pets) {
            names.add(pet.getName());
        }
        return names;
    }

    /**
     * Adds a pet to the house with bidirectional relationship management
     * 
     * @param pet Pet to be added
     * @return true if addition succeeded, false if pet already has a home
     */
    public boolean addPet(Pet pet) {
        if (pet.getHouse() != null)
            return false;
        if (pet.getName() == null) {
            return false;
        }
        pets.add(pet);
        pet.setHouse(this);
        return true;
    }

    /**
     * Removes a pet from the house and clears its home reference
     * 
     * @param pet Pet to be removed
     * @return true if removal succeeded, false if pet wasn't in this house
     */
    public boolean removePet(Pet pet) {
        if (pet.getHouse() != this)
            return false;
        pets.remove(pet);
        pet.setHouse(null);
        return true;
    }

    /**
     * Filters pets by specified type using class simple name matching
     * 
     * @param type Case-sensitive class name ("Dog" or "Cat")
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
     * Gets current pet population in the house
     * 
     * @return Number of pets in the house
     */
    public int getPetCount() {
        return pets.size();
    }
}

abstract class Pet {
    private String name;
    private House house;

    /**
     * Validates and sets pet name
     * 
     * @param newName Non-empty name string
     * @return true if name was valid and set
     */
    public boolean setName(String newName) {
        if (newName == null || newName.trim().isEmpty())
            return false;
        this.name = newName.trim();
        return true;
    }

    public String getName() {
        return name;
    }

    public House getHouse() {
        return house;
    }

    /**
     * Internal house reference setter for bidirectional management
     * 
     * @param house Associated house instance
     */
    public void setHouse(House house) {
        this.house = house;
    }

    /**
     * Species-specific noise generation
     * 
     * @return String representation of the pet's noise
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
 * 2025-06-27 13:30:16
 * Compilation SUCCEEDED
 * === END COMPILE LOG ===
 */
