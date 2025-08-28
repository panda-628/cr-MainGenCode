import java.util.ArrayList;
import java.util.List;

/**
 * Represents a pet.
 */
abstract class Pet {
    private String name;
    private House house;

    /**
     * Constructor for Pet.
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
     * @return true if the name was updated, false otherwise.
     */
    public boolean setName(String newName) {
        if (this.name.equals(newName)) {
            return false;
        }
        this.name = newName;
        return true;
    }

    /**
     * Makes the pet make a noise.
     */
    public abstract void makeNoise();

    /**
     * Gets the house where the pet lives.
     * 
     * @return The house where the pet lives.
     */
    public House getHouse() {
        return house;
    }

    /**
     * Sets the house where the pet lives.
     * 
     * @param house The house where the pet lives.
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
     * Constructor for Dog.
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
        System.out.println(name + " barks");
    }
}

/**
 * Represents a cat, a type of pet.
 */
class Cat extends Pet {
    /**
     * Constructor for Cat.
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
        System.out.println(name + " meows");
    }
}

/**
 * Represents a house that may contain pets.
 */
class House {
    private List<Pet> pets;

    /**
     * Constructor for House.
     */
    public House() {
        this.pets = new ArrayList<>();
    }

    /**
     * Retrieves a list of all pet names living in the house.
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
     * Adds a pet to the house.
     * 
     * @param pet The pet to add.
     * @return true if the pet was added successfully, false if the pet already
     *         belongs to any house.
     */
    public boolean addPet(Pet pet) {
        if (pet.getHouse() != null) {
            return false;
        }
        if (pet.getName() == null) {
            return false;
        }
        pet.setHouse(this);
        pets.add(pet);
        return true;
    }

    /**
     * Removes a specified pet from its current house.
     * 
     * @param pet The pet to remove.
     * @return true if the pet was removed successfully, false if the pet does not
     *         belong to the given current house.
     */
    public boolean removePet(Pet pet) {
        if (pet.getHouse() != this) {
            return false;
        }
        pet.setHouse(null);
        pets.remove(pet);
        return true;
    }

    /**
     * Retrieves a list of pets of a specific type that live in a particular house.
     * 
     * @param type The type of pet ("dog" or "cat").
     * @return A list of pets of the specified type, or an empty list if there are
     *         no pets of that type.
     */
    public List<Pet> getPetsByType(String type) {
        List<Pet> petsByType = new ArrayList<>();
        for (Pet pet : pets) {
            if (pet.getClass().getSimpleName().equalsIgnoreCase(type)) {
                petsByType.add(pet);
            }
        }
        return petsByType;
    }

    /**
     * Counts the number of pets in a particular house.
     * 
     * @return The number of pets in the house.
     */
    public int getPetCount() {
        return pets.size();
    }
}
/*
 * === COMPILE LOG ===
 * 2025-06-28 21:48:36
 * D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-
 * Coder-7B-Instruct\R156_Pets_sample10\src\FJC.java:79: 错误: name 在 Pet 中是
 * private 访问控制
 * System.out.println(name + " barks");
 * ^
 * D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-
 * Coder-7B-Instruct\R156_Pets_sample10\src\FJC.java:100: 错误: name 在 Pet 中是
 * private 访问控制
 * System.out.println(name + " meows");
 * ^
 * 2 个错误
 * === END COMPILE LOG ===
 */
