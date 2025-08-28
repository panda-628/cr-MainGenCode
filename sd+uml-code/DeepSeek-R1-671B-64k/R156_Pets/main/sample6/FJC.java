import java.util.ArrayList;
import java.util.List;

class House {
    private List<Pet> pets = new ArrayList<>();

    /**
     * Retrieves a list of all pet names (dogs and cats) living in this house.
     * 
     * @return A list of pet names, or null if there are no pets.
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
     * Adds a pet to this house.
     * 
     * @param pet The pet to be added.
     * @return true if the pet was successfully added, false if the pet already
     *         belongs to a house.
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
     * Removes a specified pet from this house.
     * 
     * @param pet The pet to be removed.
     * @return true if the pet was removed successfully, false if the pet is not in
     *         this house.
     */
    public boolean removePet(Pet pet) {
        if (!pets.contains(pet)) {
            return false;
        }
        pets.remove(pet);
        pet.setHouse(null);
        return true;
    }

    /**
     * Retrieves a list of pets of the specified type in this house.
     * 
     * @param type The type of pet to filter by ("Dog" or "Cat").
     * @return A list of pets of the specified type. Returns an empty list if there
     *         are none.
     */
    public List<Pet> getPetsByType(String type) {
        List<Pet> filteredPets = new ArrayList<>();
        for (Pet pet : pets) {
            if (("Dog".equals(type) && pet instanceof Dog) || ("Cat".equals(type) && pet instanceof Cat)) {
                filteredPets.add(pet);
            }
        }
        return filteredPets;
    }

    /**
     * Counts the number of pets in this house.
     * 
     * @return The number of pets, or 0 if there are none.
     */
    public int getPetCount() {
        return pets.size();
    }

    // Getters and setters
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
     * Gets the name of the pet.
     * 
     * @return The pet's name.
     */
    public String getName() {
        return name;
    }

    /**
     * Sets the name of the pet.
     * 
     * @param newName The new name to set.
     * @return true if the name was successfully set, false if the new name is null
     *         or empty.
     */
    public boolean setName(String newName) {
        if (newName == null || newName.trim().isEmpty()) {
            return false;
        }
        this.name = newName;
        return true;
    }

    /**
     * Makes the pet's characteristic noise.
     * 
     * @return A string representing the noise made by the pet.
     */
    public abstract String makeNoise();

    /**
     * Gets the house where the pet lives.
     * 
     * @return The house instance, or null if the pet has no house.
     */
    public House getHouse() {
        return house;
    }

    /**
     * Sets the house where the pet lives.
     * 
     * @param house The house to associate with the pet.
     */
    public void setHouse(House house) {
        this.house = house;
    }
}

class Dog extends Pet {
    @Override
    public String makeNoise() {
        return "Woof";
    }
}

class Cat extends Pet {
    @Override
    public String makeNoise() {
        return "Meow";
    }
}
/*
 * === COMPILE LOG ===
 * 2025-06-27 13:30:06
 * Compilation SUCCEEDED
 * === END COMPILE LOG ===
 */
