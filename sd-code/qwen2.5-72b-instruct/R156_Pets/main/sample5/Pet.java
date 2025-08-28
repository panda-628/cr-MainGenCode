import java.util.ArrayList;
import java.util.List;

/**
 * Represents a house that can have multiple pets.
 */
class House {
    private List<Pet> pets;

    /**
     * Constructs a new house with an empty list of pets.
     */
    public House() {
        this.pets = new ArrayList<>();
    }

    /**
     * Adds a pet to the house.
     * 
     * @param pet The pet to be added.
     * @return true if the pet is added successfully, false if the pet already
     *         belongs to a house.
     */
    public boolean addPet(Pet pet) {
        if (pet.getHouse() != null || pet.getName() == null) {
            return false; // Pet already belongs to a house
        }
        pets.add(pet);
        pet.setHouse(this); // Update the pet's house reference
        return true;
    }

    /**
     * Removes a pet from the house.
     * 
     * @param pet The pet to be removed.
     * @return true if the pet is removed successfully, false if the pet does not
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
     * Retrieves the names of all pets living in the house.
     * 
     * @return A list of pet names, or null if there are no pets.
     */
    public List<String> getPetNames() {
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
     * Retrieves pets of a specific type living in the house.
     * 
     * @param type The type of pet to retrieve (e.g., Dog.class or Cat.class).
     * @return A list of pets of the specified type, or an empty list if there are
     *         no such pets.
     */
    public <T extends Pet> List<T> getPetsByType(Class<T> type) {
        List<T> result = new ArrayList<>();
        for (Pet pet : pets) {
            if (type.isInstance(pet)) {
                result.add(type.cast(pet));
            }
        }
        return result;
    }

    /**
     * Counts the number of pets in the house.
     * 
     * @return The number of pets, or 0 if there are no pets.
     */
    public int countPets() {
        return pets.size();
    }

    /**
     * Getter for the list of pets in the house.
     * 
     * @return The list of pets.
     */
    public List<Pet> getPets() {
        return pets;
    }

    /**
     * Setter for the list of pets in the house.
     * 
     * @param pets The new list of pets.
     */
    public void setPets(List<Pet> pets) {
        this.pets = pets;
    }
}

/**
 * Abstract base class for all pets.
 */
public abstract class Pet {
    private String name;
    private House house;

    /**
     * Constructs a new pet with the given name.
     * 
     * @param name The name of the pet.
     */
public Pet() {
    }
    public Pet(String name) {
        this.name = name;
    }

    /**
     * Makes the pet produce noise.
     * 
     * @return A string representing the noise made by the pet.
     */
    public abstract String makeNoise();

    /**
     * Getter for the pet's name.
     * 
     * @return The name of the pet.
     */
    public String getName() {
        return name;
    }

    /**
     * Setter for the pet's name.
     * 
     * @param name The new name of the pet.
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Getter for the pet's house.
     * 
     * @return The house where the pet lives.
     */
    public House getHouse() {
        return house;
    }

    /**
     * Setter for the pet's house.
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
     * Constructs a new dog with the given name.
     * 
     * @param name The name of the dog.
     */
public Dog() {
    }
    public Dog(String name) {
        super(name);
    }

    /**
     * Makes the dog bark.
     * 
     * @return A string representing the dog's bark.
     */
    @Override
    public String makeNoise() {
        return "Woof!";
    }
}

/**
 * Represents a cat, a type of pet.
 */
class Cat extends Pet {

    /**
     * Constructs a new cat with the given name.
     * 
     * @param name The name of the cat.
     */
public Cat() {
    }
    public Cat(String name) {
        super(name);
    }

    /**
     * Makes the cat meow.
     * 
     * @return A string representing the cat's meow.
     */
    @Override
    public String makeNoise() {
        return "Meow!";
    }
}
/*
 * === COMPILE LOG ===
 * 2025-06-29 10:04:33
 * D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_081641_qwen2.5-72b-
 * instruct\R156_Pets_sample5\src\FJC.java:103: 错误: 类 Pet 是公共的, 应在名为 Pet.java
 * 的文件中声明
 * public abstract class Pet {
 * ^
 * 1 个错误
 * === END COMPILE LOG ===
 */
