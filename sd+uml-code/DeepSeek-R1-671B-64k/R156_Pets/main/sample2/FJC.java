import java.util.ArrayList;
import java.util.List;

class House {
    private List<Pet> pets = new ArrayList<>();

    /**
     * Retrieve a list of all pet names (dogs and cats) living in this house.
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
     * Add a pet to this house.
     * 
     * @param pet The pet to add.
     * @return false if the pet already belongs to any house; true if added
     *         successfully.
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
     * Remove a specified pet from this house.
     * 
     * @param pet The pet to remove.
     * @return false if the pet does not belong to this house; true if removed
     *         successfully.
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
     * Retrieve pets of a specific type (dog or cat) living in this house.
     * 
     * @param type The type of pet to retrieve ("Dog" or "Cat").
     * @return A list of pets of the specified type. Returns an empty list if none
     *         are found.
     */
    public List<Pet> getPetsByType(String type) {
        List<Pet> result = new ArrayList<>();
        for (Pet pet : pets) {
            if (type.equalsIgnoreCase("Dog") && pet instanceof Dog) {
                result.add(pet);
            } else if (type.equalsIgnoreCase("Cat") && pet instanceof Cat) {
                result.add(pet);
            }
        }
        return result;
    }

    /**
     * Count the number of pets in this house.
     * 
     * @return The number of pets. Returns 0 if there are no pets.
     */
    public int getPetCount() {
        return pets.size();
    }

    // Getters and setters for private properties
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

    protected Pet(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Pet name cannot be null or empty");
        }
        this.name = name;
    }

    /**
     * Get the name of the pet.
     * 
     * @return The pet's name.
     */
    public String getName() {
        return name;
    }

    /**
     * Sets the name of the pet.
     * 
     * @param newName The new name for the pet. Must not be null or empty.
     * @return true if the name was set successfully; false otherwise.
     */
    public boolean setName(String newName) {
        if (newName == null || newName.trim().isEmpty()) {
            return false;
        }
        this.name = newName;
        return true;
    }

    /**
     * Retrieves the house this pet belongs to.
     * 
     * @return The house instance, or null if the pet does not belong to any house.
     */
    public House getHouse() {
        return house;
    }

    /**
     * Sets the house reference for this pet. Package-private to manage
     * bidirectional relationship.
     */
    void setHouse(House house) {
        this.house = house;
    }

    /**
     * Abstract method for the pet to make noise.
     * 
     * @return A string representing the noise the pet makes.
     */
    public abstract String makeNoise();
}

class Dog extends Pet {
    public Dog(String name) {
        super(name);
    }

    @Override
    public String makeNoise() {
        return "Woof";
    }
}

class Cat extends Pet {
    public Cat(String name) {
        super(name);
    }

    @Override
    public String makeNoise() {
        return "Meow";
    }
}
/*
 * === COMPILE LOG ===
 * 2025-06-27 13:30:44
 * Compilation SUCCEEDED
 * === END COMPILE LOG ===
 */
