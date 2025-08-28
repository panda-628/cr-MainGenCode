import java.util.ArrayList;
import java.util.List;

class House {
    private List<Pet> pets;

    /**
     * Retrieve a list of all pet names (dogs and cats) living in a specified house.
     * 
     * @return List of pet names living in the house
     */
    public List<String> retrievePetNames() {
        List<String> petNames = new ArrayList<>();
        for (Pet pet : pets) {
            petNames.add(pet.getName());
        }
        return petNames;
    }

    /**
     * Add a pet to the house.
     * 
     * @param pet The pet to be added to the house
     * @return True if the pet is added successfully, false if the pet already
     *         belongs to any house
     */
    public boolean addPet(Pet pet) {
        if (pet.getHouse() != null) {
            return false; // Pet already belongs to a house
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
     * @param pet The pet to be removed from the house
     */
    public void removePet(Pet pet) {
        if (pets.contains(pet)) {
            pet.setHouse(null);
            pets.remove(pet);
        }
    }

    /**
     * Retrieve a list of pets of a specific type (dog or cat) that live in a
     * particular house.
     * 
     * @param type The type of pet (dog or cat)
     * @return List of pets of the specified type living in the house
     */
    public List<Pet> getPetsByType(String type) {
        List<Pet> specificPets = new ArrayList<>();
        for (Pet pet : pets) {
            if (pet.getClass().getSimpleName().equalsIgnoreCase(type)) {
                specificPets.add(pet);
            }
        }
        return specificPets;
    }

    /**
     * Count the number of pets in a particular house.
     * 
     * @return The number of pets in the house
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

    public boolean setName(String newName) {
        this.name = newName;
        return true;
    }

    /**
     * Make the pet noise.
     */
    public void makeNoise() {
        // Implementation of pet making noise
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
 * 2025-06-29 05:10:13
 * Compilation SUCCEEDED
 * === END COMPILE LOG ===
 */
