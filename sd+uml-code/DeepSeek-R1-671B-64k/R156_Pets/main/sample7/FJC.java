import java.util.ArrayList;
import java.util.List;

class House {
    private List<Pet> pets = new ArrayList<>();

    /**
     * Retrieves names of all pets in the house.
     * 
     * @return List of pet names, or null if no pets exist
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
     * Adds a pet to the house while maintaining bidirectional integrity.
     * 
     * @param pet Pet to be added
     * @return true if added successfully, false if pet already has a home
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
     * Removes a pet from the house while maintaining bidirectional integrity.
     * 
     * @param pet Pet to be removed
     * @return true if removed successfully, false if pet doesn't belong here
     */
    public boolean removePet(Pet pet) {
        if (pet.getHouse() != this)
            return false;
        pets.remove(pet);
        pet.setHouse(null);
        return true;
    }

    /**
     * Filters pets by specified type (case-insensitive).
     * 
     * @param type "Dog" or "Cat" to filter by
     * @return List of matching pets, empty list if none found
     */
    public List<Pet> getPetsByType(String type) {
        List<Pet> result = new ArrayList<>();
        for (Pet pet : pets) {
            if (pet.getType().equalsIgnoreCase(type)) {
                result.add(pet);
            }
        }
        return result;
    }

    /**
     * Counts total pets in the house.
     * 
     * @return Number of pets, 0 if empty
     */
    public int getPetCount() {
        return pets.size();
    }

    // Generated accessors for testing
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
     * Retrieves the animal's characteristic sound.
     * 
     * @return Sound string representation
     */
    public abstract String makeNoise();

    /**
     * Gets the type of pet (implemented by subclasses).
     * 
     * @return Type identifier string
     */
    public abstract String getType();

    // Property accessors
    public String getName() {
        return name;
    }

    public boolean setName(String newName) {
        if (newName == null || newName.trim().isEmpty())
            return false;
        this.name = newName;
        return true;
    }

    public House getHouse() {
        return house;
    }

    public void setHouse(House house) {
        this.house = house;
    }
}

class Dog extends Pet {
    @Override
    public String makeNoise() {
        return "Woof!";
    }

    @Override
    public String getType() {
        return "Dog";
    }
}

class Cat extends Pet {
    @Override
    public String makeNoise() {
        return "Meow!";
    }

    @Override
    public String getType() {
        return "Cat";
    }
}
/*
 * === COMPILE LOG ===
 * 2025-06-27 13:30:42
 * Compilation SUCCEEDED
 * === END COMPILE LOG ===
 */
