import java.util.ArrayList;
import java.util.List;

class House {
    private List<Pet> pets = new ArrayList<>();

    /**
     * Retrieve a list of all pet names (dogs and cats) living in a specified house.
     * 
     * @return List of pet names, or null if there are no pets.
     */
    public List<String> retrievePetNames() {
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
     * @return True if the pet is added successfully, false if the pet already
     *         belongs to any house.
     */
    public boolean addPet(Pet pet) {
        if (pet.getHouse() != null || pet.getName() == null) {
            return false; // Pet already belongs to a house
        } else {
            pet.setHouse(this);
            pets.add(pet);
            return true;
        }
    }

    /**
     * Remove a specified pet from its current house.
     * 
     * @param pet The pet to be removed.
     * @return True if the pet is removed successfully, false if the pet does not
     *         belong to the current house.
     */
    public boolean removePet(Pet pet) {
        if (pets.contains(pet)) {
            pet.setHouse(null);
            pets.remove(pet);
            return true;
        } else {
            return false; // Pet does not belong to the current house
        }
    }

    /**
     * Retrieve a list of pets of a specific type (dog or cat) that live in a
     * particular house.
     * 
     * @param type The type of pet (dog or cat).
     * @return List of pets of the specified type, or an empty list if there are no
     *         pets of that type.
     */
    public List<Pet> getPetsByType(String type) {
        List<Pet> filteredPets = new ArrayList<>();
        for (Pet pet : pets) {
            if (pet.getClass().getSimpleName().equalsIgnoreCase(type)) {
                filteredPets.add(pet);
            }
        }
        return filteredPets;
    }

    /**
     * Count the number of pets in a particular house.
     * 
     * @return The number of pets in the house, or 0 if there are no pets.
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
     * Set the name of the pet.
     * 
     * @param newName The new name for the pet.
     * @return True if the name is set successfully, false otherwise.
     */
    public boolean setName(String newName) {
        if (newName != null && !newName.isEmpty()) {
            name = newName;
            return true;
        } else {
            return false;
        }
    }

    /**
     * Make the pet noise.
     */
    public void makeNoise() {
        // Implementation for making noise
    }

    public House getHouse() {
        return house;
    }

    public void setHouse(House house) {
        this.house = house;
    }
}

class Dog extends Pet {
    // Additional properties and methods specific to Dog
}

class Cat extends Pet {
    // Additional properties and methods specific to Cat
}
/*
 * === COMPILE LOG ===
 * 2025-06-29 05:05:19
 * Compilation SUCCEEDED
 * === END COMPILE LOG ===
 */
