import java.util.ArrayList;
import java.util.List;

/**
 * Represents a house that can have pets living in it.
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
     * Retrieves a list of all pet names living in this house.
     * 
     * @return A list of pet names, or null if there are no pets.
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
     * Adds a pet to this house.
     * 
     * @param pet The pet to be added.
     * @return True if the pet is added successfully, false if the pet already
     *         belongs to a house.
     */
    public boolean addPet(Pet pet) {
        if (pet.getHouse() != null) {
            return false; // Pet already belongs to a house
        }
        if (pet.getName() == null) {
            return false;
        }
        pets.add(pet);
        pet.setHouse(this); // Update back-reference
        return true;
    }

    /**
     * Removes a specified pet from this house.
     * 
     * @param pet The pet to be removed.
     * @return True if the pet is removed successfully, false if the pet does not
     *         belong to this house.
     */
    public boolean removePet(Pet pet) {
        if (!pets.contains(pet)) {
            return false; // Pet does not belong to this house
        }
        pets.remove(pet);
        pet.setHouse(null); // Clear back-reference
        return true;
    }

    /**
     * Retrieves a list of pets of a specific type living in this house.
     * 
     * @param type The type of pet to filter by ("Dog" or "Cat").
     * @return A list of pets of the specified type, or an empty list if none exist.
     */
    public List<Pet> getPetsByType(String type) {
        List<Pet> filteredPets = new ArrayList<>();
        for (Pet pet : pets) {
            if ((type.equals("Dog") && pet instanceof Dog) ||
                    (type.equals("Cat") && pet instanceof Cat)) {
                filteredPets.add(pet);
            }
        }
        return filteredPets;
    }

    /**
     * Counts the number of pets living in this house.
     * 
     * @return The number of pets in the house, or 0 if there are no pets.
     */
    public int getPetCount() {
        return pets.size();
    }

    /**
     * Getter for the list of pets.
     * 
     * @return The list of pets in the house.
     */
    public List<Pet> getPets() {
        return pets;
    }

    /**
     * Setter for the list of pets (used for testing purposes).
     * 
     * @param pets The new list of pets.
     */
    public void setPets(List<Pet> pets) {
        this.pets = pets;
    }
}

/**
 * Abstract base class for pets.
 */
public abstract class Pet {
    private String name;
    private House house;

    /**
     * Constructs a new Pet with the given name.
     * 
     * @param name The name of the pet.
     */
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
     * @param newName The new name of the pet.
     * @return True if the name was updated successfully.
     */
    public boolean setName(String newName) {
        if (newName == null || newName.isEmpty()) {
            return false; // Invalid name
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
     * @return The house where the pet lives, or null if the pet has no house.
     */
    public House getHouse() {
        return house;
    }

    /**
     * Sets the house where the pet lives.
     * 
     * @param house The new house for the pet.
     */
    public void setHouse(House house) {
        this.house = house;
    }
}

/**
 * Represents a dog, a type of pet.
 */
class Dog extends Pet {

    /**
     * Constructs a new Dog with the given name.
     * 
     * @param name The name of the dog.
     */
    public Dog(String name) {
        super(name);
    }

    /**
     * Makes the dog bark.
     */
    @Override
    public void makeNoise() {
        System.out.println(getName() + " says: Woof!");
    }
}

/**
 * Represents a cat, a type of pet.
 */
class Cat extends Pet {

    /**
     * Constructs a new Cat with the given name.
     * 
     * @param name The name of the cat.
     */
    public Cat(String name) {
        super(name);
    }

    /**
     * Makes the cat meow.
     */
    @Override
    public void makeNoise() {
        System.out.println(getName() + " says: Meow!");
    }
}
/*
 * === COMPILE LOG ===
 * 2025-07-02 15:38:38
 * RESULT\RQ1\openai\Qwen2.5-72b-instruct(uml)\R156_Pets_sample14\src\FJC.java:
 * 104: 错误: 类 Pet 是公共的, 应在名为 Pet.java 的文件中声明
 * public abstract class Pet {
 * ^
 * 1 个错误
 * === END COMPILE LOG ===
 */
