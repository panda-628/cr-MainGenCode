import java.util.ArrayList;
import java.util.List;

/**
 * Represents a house that can contain multiple pets.
 */
class House {
    private List<Pet> pets;

    public House() {
        this.pets = new ArrayList<>();
    }

    /**
     * Retrieve a list of all pet names (dogs and cats) living in this house.
     * 
     * @return A list of all pet names, or null if there are no pets.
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
     * @param pet The pet to be added.
     * @return false if the pet already belongs to any house; true if added
     *         successfully.
     */
    public boolean addPet(Pet pet) {
        if (pet.getHouse() != null) {
            return false; // Pet already belongs to a house
        }
        if (pet.getName() == null) {
            return false;
        }
        pets.add(pet);
        pet.setHouse(this); // Set this house as the pet's house
        return true;
    }

    /**
     * Remove a specified pet from its current house.
     * 
     * @param pet The pet to be removed.
     * @return false if the pet does not belong to this house; true if removed
     *         successfully.
     */
    public boolean removePet(Pet pet) {
        if (!pets.contains(pet)) {
            return false; // Pet not found in this house
        }
        pets.remove(pet);
        pet.setHouse(null); // Nullify the pet's house reference
        return true;
    }

    /**
     * Retrieve a list of pets of a specific type (dog or cat) that live in this
     * house.
     * 
     * @param type The type of pet to retrieve ("dog" or "cat").
     * @return A list of pets of the specified type, or an empty list if none found.
     */
    public List<Pet> getPetsByType(String type) {
        List<Pet> filteredPets = new ArrayList<>();
        for (Pet pet : pets) {
            if (type.equalsIgnoreCase("dog") && pet instanceof Dog) {
                filteredPets.add(pet);
            } else if (type.equalsIgnoreCase("cat") && pet instanceof Cat) {
                filteredPets.add(pet);
            }
        }
        return filteredPets;
    }

    /**
     * Count the number of pets in this house.
     * 
     * @return The number of pets, or 0 if none.
     */
    public int getPetCount() {
        return pets.size();
    }
}

/**
 * Abstract class representing a pet.
 */
abstract class Pet {
    private String name;
    private House house;

    public Pet(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public boolean setName(String newName) {
        this.name = newName;
        return true;
    }

    public abstract void makeNoise();

    public House getHouse() {
        return house;
    }

    protected void setHouse(House house) {
        this.house = house;
    }
}

/**
 * Class representing a dog.
 */
class Dog extends Pet {
    public Dog(String name) {
        super(name);
    }

    @Override
    public void makeNoise() {
        // Implementation for dog's noise
        System.out.println(getName() + " says Woof!");
    }
}

/**
 * Class representing a cat.
 */
class Cat extends Pet {
    public Cat(String name) {
        super(name);
    }

    @Override
    public void makeNoise() {
        // Implementation for cat's noise
        System.out.println(getName() + " says Meow!");
    }
}
/*
 * === COMPILE LOG ===
 * 2025-06-30 15:20:20
 * Compilation SUCCEEDED
 * === END COMPILE LOG ===
 */
