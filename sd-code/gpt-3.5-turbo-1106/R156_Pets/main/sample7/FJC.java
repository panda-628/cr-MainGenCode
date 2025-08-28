import java.util.ArrayList;
import java.util.List;

/**
 * Represents a pet living in a house.
 */
class Pet {
    private String name;
    private House house;

public Pet() {
    }
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public House getHouse() {
        return house;
    }

    public void setHouse(House house) {
        this.house = house;
    }

    /**
     * Make the pet noise.
     * 
     * @return A string representing the noise made by the pet.
     */
    public String makeNoise() {
        // Implementation of noise making by the pet
        return "Pet noise";
    }
}

/**
 * Represents a house where pets live.
 */
class House {
    private List<Pet> pets = new ArrayList<>();

public House() {
    }
    public List<String> getAllPetNames() {
        List<String> petNames = new ArrayList<>();
        for (Pet pet : pets) {
            petNames.add(pet.getName());
        }
        return petNames.isEmpty() ? null : petNames;
    }

    /**
     * Add a pet to the house.
     * 
     * @param pet The pet to be added.
     * @return true if the pet is added successfully, false if the pet already
     *         belongs to any house.
     */
    public boolean addPet(Pet pet) {
        if (pet.getHouse() != null) {
            return false;
        }
        if (pet.getName() == null) {
            return false;
        }
        pet.setHouse(this);
        pets.add(pet);
        return true;
    }

    /**
     * Remove a specified pet from its current house.
     * 
     * @param pet The pet to be removed.
     * @return true if the pet is removed successfully, false if the pet does not
     *         belong to the given current house.
     */
    public boolean removePet(Pet pet) {
        if (pets.contains(pet)) {
            pet.setHouse(null);
            pets.remove(pet);
            return true;
        }
        return false;
    }

    /**
     * Retrieve a list of pets of a specific type (dog or cat) that live in the
     * house.
     * 
     * @param type The type of pet (dog or cat).
     * @return A list of pets of the specified type that live in the house.
     */
    public List<Pet> getPetsByType(String type) {
        List<Pet> petsByType = new ArrayList<>();
        for (Pet pet : pets) {
            if (pet.getClass().getSimpleName().equalsIgnoreCase(type)) {
                petsByType.add(pet);
            }
        }
        return petsByType;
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
 * 2025-06-29 15:48:46
 * Compilation SUCCEEDED
 * === END COMPILE LOG ===
 */
