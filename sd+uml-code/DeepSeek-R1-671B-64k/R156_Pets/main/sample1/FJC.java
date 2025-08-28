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
     * Adds a pet to this house. The pet must not belong to any other house.
     * 
     * @param pet The pet to add.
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
     * Removes a pet from this house.
     * 
     * @param pet The pet to remove.
     * @return true if the pet was successfully removed, false if the pet does not
     *         belong to this house.
     */
    public boolean removePet(Pet pet) {
        if (pet.getHouse() != this) {
            return false;
        }
        if (pets.remove(pet)) {
            pet.setHouse(null);
            return true;
        }
        return false;
    }

    /**
     * Retrieves a list of pets of the specified type (Dog or Cat) in this house.
     * 
     * @param type The type of pet to retrieve, either "Dog" or "Cat".
     * @return A list of pets of the specified type, or an empty list if none are
     *         found.
     */
    public List<Pet> getPetsByType(String type) {
        List<Pet> result = new ArrayList<>();
        for (Pet pet : pets) {
            if (("Dog".equals(type) && pet instanceof Dog) || ("Cat".equals(type) && pet instanceof Cat)) {
                result.add(pet);
            }
        }
        return result;
    }

    /**
     * Counts the number of pets in this house.
     * 
     * @return The number of pets in the house.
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
     * Sets the name of the pet.
     * 
     * @param newName The new name for the pet.
     * @return true if the name is valid and was set, false otherwise.
     */
    public boolean setName(String newName) {
        if (newName == null || newName.trim().isEmpty()) {
            return false;
        }
        this.name = newName;
        return true;
    }

    /**
     * Makes the pet produce its characteristic noise.
     * 
     * @return A string representing the noise made by the pet.
     */
    public abstract String makeNoise();

    public House getHouse() {
        return house;
    }

    /**
     * Sets the house of the pet. This method is used to maintain the bidirectional
     * relationship.
     * 
     * @param house The house to which the pet belongs.
     */
    protected void setHouse(House house) {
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
 * 2025-06-27 13:32:50
 * Compilation SUCCEEDED
 * === END COMPILE LOG ===
 */
