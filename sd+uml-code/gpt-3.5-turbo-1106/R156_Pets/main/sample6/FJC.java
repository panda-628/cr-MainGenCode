import java.util.ArrayList;
import java.util.List;

class House {
    private List<Pet> pets;

    /**
     * Retrieve a list of all pet names (dogs and cats) living in a specified house.
     * Return null if there are no pets.
     * 
     * @return List of pet names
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
     * Return false if the pet already belongs to any house (including this one);
     * return true if the pet is added successfully.
     * 
     * @param pet The pet to be added
     * @return true if the pet is added, false if the pet already belongs to a house
     */
    public boolean addPet(Pet pet) {
        if (pet.getHouse() == null) {
            pets.add(pet);
            pet.setHouse(this);
            return true;
        }
        if (pet.getName() == null) {
            return false;
        }
        return false;
    }

    /**
     * Remove a specified pet from its current house.
     * Return false if the pet does not belong to the given current house;
     * return true if it is removed successfully.
     * 
     * @param pet The pet to be removed
     */
    public void removePet(Pet pet) {
        if (pets.contains(pet)) {
            pets.remove(pet);
            pet.setHouse(null);
        }
    }

    /**
     * Retrieve a list of pets of a specific type (dog or cat) that live in a
     * particular house.
     * Return an empty list if there are no pets of that type.
     * 
     * @param type The type of pet (dog or cat)
     * @return List of pets of the specified type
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
     * Return 0 if there are no pets.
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
        if (newName != null && !newName.isEmpty()) {
            name = newName;
            return true;
        }
        return false;
    }

    public void makeNoise() {
        // Implementation of making noise for a pet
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
 * 2025-06-29 05:09:29
 * Compilation SUCCEEDED
 * === END COMPILE LOG ===
 */
