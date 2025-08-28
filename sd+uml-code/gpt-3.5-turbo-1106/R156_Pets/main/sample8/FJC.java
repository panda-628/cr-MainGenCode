import java.util.ArrayList;
import java.util.List;

class House {
    private List<Pet> pets;

    /**
     * Retrieve a list of all pet names (dogs and cats) living in the house.
     * 
     * @return A list of pet names living in the house, or null if there are no
     *         pets.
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
     * Add a pet to the house.
     * 
     * @param pet The pet to be added to the house.
     * @return True if the pet is added successfully, false if the pet already
     *         belongs to any house.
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
     * @param pet The pet to be removed from the house.
     * @return True if the pet is removed successfully, false if the pet does not
     *         belong to the given current house.
     */
    public boolean removePet(Pet pet) {
        if (pets.contains(pet)) {
            pets.remove(pet);
            pet.setHouse(null);
            return true;
        }
        return false;
    }

    /**
     * Retrieve a list of pets of a specific type (dog or cat) that live in the
     * house.
     * 
     * @param type The type of pets to retrieve (dog or cat).
     * @return A list of pets of the specified type living in the house, or an empty
     *         list if there are no pets of that type.
     */
    public List<Pet> getPetsByType(String type) {
        List<Pet> petsByType = new ArrayList<>();
        for (Pet pet : pets) {
            if ((pet instanceof Dog && type.equals("dog")) || (pet instanceof Cat && type.equals("cat"))) {
                petsByType.add(pet);
            }
        }
        return petsByType;
    }

    /**
     * Count the number of pets in the house.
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

    public boolean setName(String newName) {
        if (newName != null && !newName.trim().isEmpty()) {
            name = newName;
            return true;
        }
        return false;
    }

    public void makeNoise() {
        // To be implemented in subclasses
    }

    public House getHouse() {
        return house;
    }

    public void setHouse(House house) {
        this.house = house;
    }
}

class Dog extends Pet {
    public void makeNoise() {
        // Dog-specific noise implementation
    }
}

class Cat extends Pet {
    public void makeNoise() {
        // Cat-specific noise implementation
    }
}
/*
 * === COMPILE LOG ===
 * 2025-06-29 05:09:51
 * Compilation SUCCEEDED
 * === END COMPILE LOG ===
 */
