import java.util.ArrayList;
import java.util.List;

/**
 * Represents a house that can have multiple pets.
 */
class House {
    private List<Pet> pets;

    /**
     * Constructs a new House with an empty list of pets.
     */
    public House() {
        this.pets = new ArrayList<>();
    }

    /**
     * Retrieves a list of names of all pets living in this house.
     * 
     * @return A list of pet names, or null if there are no pets.
     */
    public List<String> retrievePetNames() {
        List<String> petNames = new ArrayList<>();
        for (Pet pet : pets) {
            petNames.add(pet.getName());
        }
        return petNames.isEmpty() ? null : petNames;
    }

    /**
     * Adds a pet to this house.
     * 
     * @param pet The pet to be added.
     * @return true if the pet was added successfully; false if the pet already
     *         belongs to another house.
     */
    public boolean addPet(Pet pet) {
        if (pet.getHouse() != null) {
            return false;
        }
        if (pet.getName() == null) {
            return false;
        }
        if (pets.contains(pet)) {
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
     * @return true if the pet was successfully removed; false if the pet does not
     *         belong to this house.
     */
    public boolean removePet(Pet pet) {
        if (pet.getHouse() != this) {
            return false;
        }
        pets.remove(pet);
        pet.setHouse(null);
        return true;
    }

    /**
     * Retrieves a list of pets of a specific type (Dog or Cat) living in this
     * house.
     * 
     * @param type The type of pet to retrieve (either "Dog" or "Cat").
     * @return A list of pets of the specified type; empty list if none found.
     */
    public List<Pet> getPetsByType(String type) {
        List<Pet> result = new ArrayList<>();
        for (Pet pet : pets) {
            if (type.equals("Dog") && pet instanceof Dog) {
                result.add(pet);
            } else if (type.equals("Cat") && pet instanceof Cat) {
                result.add(pet);
            }
        }
        return result;
    }

    /**
     * Counts the number of pets in this house.
     * 
     * @return The number of pets; 0 if there are no pets.
     */
    public int getPetCount() {
        return pets.size();
    }
}

/**
 * Abstract class representing a pet with a name and a house.
 */
abstract class Pet {
    private String name;
    private House house;

    /**
     * Constructs a new Pet with the specified name.
     * 
     * @param name The name of the pet.
     */
    public Pet(String name) {
        this.name = name;
        this.house = null;
    }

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
     * @param newName The new name for the pet.
     * @return true if the name was changed; false otherwise.
     */
    public boolean setName(String newName) {
        if (newName == null || newName.equals(name)) {
            return false;
        }
        this.name = newName;
        return true;
    }

    /**
     * Makes the pet produce its characteristic noise.
     */
    public abstract void makeNoise();

    /**
     * Gets the house where the pet lives.
     * 
     * @return The pet's house; null if it doesn't belong to any house.
     */
    public House getHouse() {
        return house;
    }

    /**
     * Sets the house where the pet lives.
     * 
     * @param house The new house for the pet.
     * @return true if the house was updated; false otherwise.
     */
    public boolean setHouse(House house) {
        if (this.house == house) {
            return false;
        }
        this.house = house;
        return true;
    }
}

/**
 * Represents a dog, a type of pet.
 */
class Dog extends Pet {
    /**
     * Constructs a new Dog with the specified name.
     * 
     * @param name The name of the dog.
     */
    public Dog(String name) {
        super(name);
    }

    @Override
    public void makeNoise() {
        // Dogs bark
    }
}

/**
 * Represents a cat, a type of pet.
 */
class Cat extends Pet {
    /**
     * Constructs a new Cat with the specified name.
     * 
     * @param name The name of the cat.
     */
    public Cat(String name) {
        super(name);
    }

    @Override
    public void makeNoise() {
        // Cats meow
    }
}
/*
 * === COMPILE LOG ===
 * 2025-06-28 17:21:21
 * Compilation SUCCEEDED
 * === END COMPILE LOG ===
 */
