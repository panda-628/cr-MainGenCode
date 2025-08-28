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
     * Retrieve a list of all pet names living in this house.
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
     * Add a pet to this house.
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
        pet.setHouse(this); // Update the pet's house reference
        return true;
    }

    /**
     * Remove a specified pet from this house.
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
        pet.setHouse(null); // Clear the pet's house reference
        return true;
    }

    /**
     * Retrieve a list of pets of a specific type (dog or cat) living in this house.
     * 
     * @param type The type of pet ("Dog" or "Cat").
     * @return A list of pets of the specified type, or an empty list if none exist.
     */
    public List<Pet> getPetsByType(String type) {
        List<Pet> filteredPets = new ArrayList<>();
        for (Pet pet : pets) {
            if (type.equalsIgnoreCase("Dog") && pet instanceof Dog) {
                filteredPets.add(pet);
            } else if (type.equalsIgnoreCase("Cat") && pet instanceof Cat) {
                filteredPets.add(pet);
            }
        }
        return filteredPets;
    }

    /**
     * Count the number of pets living in this house.
     * 
     * @return The number of pets, or 0 if there are no pets.
     */
    public int getPetCount() {
        return pets.size();
    }

    /**
     * Get the list of pets in this house.
     * 
     * @return The list of pets.
     */
    public List<Pet> getPets() {
        return pets;
    }

    /**
     * Set the list of pets in this house.
     * 
     * @param pets The new list of pets.
     */
    public void setPets(List<Pet> pets) {
        this.pets = pets;
    }
}

/**
 * Abstract class representing a pet.
 */
public abstract class Pet {
    private String name;
    private House house;

    /**
     * Constructs a new Pet with a given name.
     * 
     * @param name The name of the pet.
     */
    public Pet(String name) {
        this.name = name;
    }

    /**
     * Get the name of the pet.
     * 
     * @return The name of the pet.
     */
    public String getName() {
        return name;
    }

    /**
     * Set the name of the pet.
     * 
     * @param newName The new name of the pet.
     * @return True if the name is updated successfully.
     */
    public boolean setName(String newName) {
        if (newName == null || newName.isEmpty()) {
            return false; // Invalid name
        }
        this.name = newName;
        return true;
    }

    /**
     * Make the pet produce a noise.
     */
    public abstract void makeNoise();

    /**
     * Get the house where the pet lives.
     * 
     * @return The house where the pet lives, or null if the pet has no house.
     */
    public House getHouse() {
        return house;
    }

    /**
     * Set the house where the pet lives.
     * 
     * @param house The new house for the pet.
     */
    protected void setHouse(House house) {
        this.house = house;
    }
}

/**
 * Represents a dog, a type of pet.
 */
class Dog extends Pet {

    /**
     * Constructs a new Dog with a given name.
     * 
     * @param name The name of the dog.
     */
    public Dog(String name) {
        super(name);
    }

    /**
     * Make the dog bark.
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
     * Constructs a new Cat with a given name.
     * 
     * @param name The name of the cat.
     */
    public Cat(String name) {
        super(name);
    }

    /**
     * Make the cat meow.
     */
    @Override
    public void makeNoise() {
        System.out.println(getName() + " says: Meow!");
    }
}
/*
 * === COMPILE LOG ===
 * 2025-07-02 15:38:43
 * RESULT\RQ1\openai\Qwen2.5-72b-instruct(uml)\R156_Pets_sample7\src\FJC.java:
 * 105: 错误: 类 Pet 是公共的, 应在名为 Pet.java 的文件中声明
 * public abstract class Pet {
 * ^
 * 1 个错误
 * === END COMPILE LOG ===
 */
