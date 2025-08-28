import java.util.ArrayList;
import java.util.List;

class House {
    private List<Pet> pets;

    /**
     * Retrieve a list of all pet names (dogs and cats) living in a specified house.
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
     * 
     * @param pet The pet to add
     * @return True if the pet is added successfully, false if the pet already
     *         belongs to any house
     */
    public boolean addPet(Pet pet) {
        if (pet.getHouse() != null) {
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
     * Remove a specified pet from its current house.
     * 
     * @param pet The pet to remove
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
     * 
     * @param type The type of pet
     * @return List of pets of the specified type
     */
    public List<Pet> getPetsByType(String type) {
        List<Pet> filteredPets = new ArrayList<>();
        for (Pet pet : pets) {
            if ((pet instanceof Dog && type.equals("dog")) || (pet instanceof Cat && type.equals("cat"))) {
                filteredPets.add(pet);
            }
        }
        return filteredPets;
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
        if (newName != null && !newName.isEmpty()) {
            name = newName;
            return true;
        }
        return false;
    }

    /**
     * Make the pet noise.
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
    @Override
    public void makeNoise() {
        // Implement dog noise logic
    }
}

class Cat extends Pet {
    @Override
    public void makeNoise() {
        // Implement cat noise logic
    }
}
/*
 * === COMPILE LOG ===
 * 2025-06-29 05:09:52
 * Compilation SUCCEEDED
 * === END COMPILE LOG ===
 */
