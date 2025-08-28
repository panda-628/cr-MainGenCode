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
     * Adds a pet to this house. Returns false if the pet already belongs to any
     * house (including this one).
     * 
     * @param pet The pet to add
     * @return true if added successfully, false otherwise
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
     * Removes the specified pet from this house. Returns false if the pet does not
     * belong to this house.
     * 
     * @param pet The pet to remove
     * @return true if removed successfully, false otherwise
     */
    public boolean removePet(Pet pet) {
        if (pet.getHouse() != this || !pets.contains(pet)) {
            return false;
        }
        pets.remove(pet);
        pet.setHouse(null);
        return true;
    }

    /**
     * Retrieves a list of pets of a specific type (Dog or Cat) that live in this
     * house.
     * 
     * @param type The type of pet, "Dog" or "Cat"
     * @return A list of pets of the specified type, empty list if none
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
     * @return The number of pets, 0 if none
     */
    public int getPetCount() {
        return pets.size();
    }

    public List<Pet> getPets() {
        return new ArrayList<>(pets);
    }

    public void setPets(List<Pet> pets) {
        this.pets = new ArrayList<>(pets);
    }
}

abstract class Pet {
    private String name;
    private House house;

    public Pet(String name) {
        this.name = name;
    }

    /**
     * Gets the name of the pet.
     * 
     * @return The name of the pet.
     */
    public String getName() {
        return name;
    }

    /**
     * Sets the name of the pet.
     * 
     * @param newName The new name to set
     * @return true if the name is valid (non-null and non-empty), false otherwise
     */
    public boolean setName(String newName) {
        if (newName == null || newName.isEmpty()) {
            return false;
        }
        this.name = newName;
        return true;
    }

    /**
     * Makes the animal's noise.
     * 
     * @return A string representing the noise the animal makes.
     */
    public abstract String makeNoise();

    /**
     * Gets the house where the pet lives.
     * 
     * @return The house instance, or null if the pet is not in a house.
     */
    public House getHouse() {
        return house;
    }

    /**
     * Sets the house of the pet. This method is intended to be used by the House
     * class when adding or removing pets.
     * 
     * @param house The house to set.
     */
    void setHouse(House house) {
        this.house = house;
    }
}

class Dog extends Pet {
    public Dog(String name) {
        super(name);
    }

    @Override
    public String makeNoise() {
        return "Woof!";
    }
}

class Cat extends Pet {
    public Cat(String name) {
        super(name);
    }

    @Override
    public String makeNoise() {
        return "Meow!";
    }
}
/*
 * === COMPILE LOG ===
 * 2025-06-27 13:29:57
 * Compilation SUCCEEDED
 * === END COMPILE LOG ===
 */
