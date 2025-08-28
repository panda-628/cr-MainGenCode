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
        pet.setHouse(this); // Establish bidirectional relationship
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
        pet.setHouse(null); // Break bidirectional relationship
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
     *         none.
     */
    public <T extends Pet> List<T> getPetsByType(Class<T> type) {
        List<T> filteredPets = new ArrayList<>();
        for (Pet pet : pets) {
            if (type.isInstance(pet)) {
                filteredPets.add(type.cast(pet));
            }
        }
        return filteredPets;
    }

    /**
     * Counts the number of pets in the house.
     * 
     * @return The number of pets, or 0 if there are none.
     */
    public int countPets() {
        return pets.size();
    }

    // Getter and Setter for pets
    public List<Pet> getPets() {
        return new ArrayList<>(pets); // Return a copy to prevent external modification
    }
}

/**
 * Abstract base class for all pets.
 */
public abstract class Pet {
    private String name;
    private House house;

    /**
     * Constructs a new Pet with the given name.
     * 
     * @param name The name of the pet.
     */
public Pet() {
    }
    public Pet(String name) {
        this.name = name;
    }

    /**
     * Makes the pet produce its characteristic noise.
     * 
     * @return A string representing the noise made by the pet.
     */
    public abstract String makeNoise();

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
     * @param name The new name of the pet.
     */
    public void setName(String name) {
        this.name = name;
    }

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
     * @param house The house where the pet will live.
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
public Dog() {
    }
    public Dog(String name) {
        super(name);
    }

    /**
     * Makes the dog produce its characteristic noise.
     * 
     * @return "Woof!"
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
     * Constructs a new Cat with the given name.
     * 
     * @param name The name of the cat.
     */
public Cat() {
    }
    public Cat(String name) {
        super(name);
    }

    /**
     * Makes the cat produce its characteristic noise.
     * 
     * @return "Meow!"
     */
    @Override
    public String makeNoise() {
        return "Meow!";
    }
}
/*
 * === COMPILE LOG ===
 * 2025-06-29 10:04:27
 * D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_081641_qwen2.5-72b-
 * instruct\R156_Pets_sample8\src\FJC.java:92: 错误: 类 Pet 是公共的, 应在名为 Pet.java
 * 的文件中声明
 * public abstract class Pet {
 * ^
 * 1 个错误
 * === END COMPILE LOG ===
 */
