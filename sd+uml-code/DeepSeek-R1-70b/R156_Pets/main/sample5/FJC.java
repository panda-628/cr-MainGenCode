/**
 * Represents a pet that can live in a house. This is an abstract class that must be extended by specific pet types like Dog and Cat.
 */
abstract class Pet {
    private String name;
    private House house;

    /**
     * Constructor for Pet.
     * @param name The name of the pet.
     */
    public Pet(String name) {
        this.name = name;
        this.house = null;
    }

    /**
     * Gets the name of the pet.
     * @return The name of the pet.
     */
    public String getName() {
        return name;
    }

    /**
     * Sets the name of the pet.
     * @param newName The new name for the pet.
     * @return true if the name was successfully changed, false if the new name is invalid.
     */
    public boolean setName(String newName) {
        if (newName != null && !newName.isEmpty()) {
            this.name = newName;
            return true;
        }
        return false;
    }

    /**
     * Gets the house where the pet lives.
     * @return The house of the pet, or null if the pet doesn't belong to any house.
     */
    public House getHouse() {
        return house;
    }

    /**
     * Sets the house for the pet.
     * @param house The new house for the pet.
     */
    public void setHouse(House house) {
        this.house = house;
    }

    /**
     * Makes the pet's noise. Subclasses implement this method to return the specific sound.
     * @return The noise made by the pet.
     */
    public abstract String makeNoise();
}

/**
 * Represents a dog, a specific type of pet.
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

    @Override
    public String makeNoise() {
        return "Woof!";
    }
}

/**
 * Represents a cat, a specific type of pet.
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

    @Override
    public String makeNoise() {
        return "Meow!";
    }
}

import java.util.ArrayList;
import java.util.List;

/**
 * Represents a house that can have multiple pets.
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
     * @return true if the pet was successfully added, false if the pet already
     *         belongs to another house.
     */
    public boolean addPet(Pet pet) {
        if (pet.getHouse() != null) {
            return false;
        }
        if (pet.getName() == null) {
            return false;
        }
        pet.setHouse(this);
        return pets.add(pet);
    }

    /**
     * Removes a specified pet from this house.
     * 
     * @param pet The pet to be removed.
     * @return true if the pet was successfully removed, false if the pet does not
     *         belong to this house.
     */
    public boolean removePet(Pet pet) {
        if (!pets.remove(pet)) {
            return false;
        }
        pet.setHouse(null);
        return true;
    }

    /**
     * Retrieves a list of pets of a specific type (dog or cat) living in this
     * house.
     * 
     * @param type The type of pet to retrieve ("dog" or "cat").
     * @return A list of pets of the specified type, or an empty list if there are
     *         none.
     */
    public List<Pet> getPetsByType(String type) {
        List<Pet> result = new ArrayList<>();
        type = type.toLowerCase();
        for (Pet pet : pets) {
            if ((type.equals("dog") && pet instanceof Dog) ||
                    (type.equals("cat") && pet instanceof Cat)) {
                result.add(pet);
            }
        }
        return result;
    }

    /**
     * Counts the number of pets in this house.
     * 
     * @return The number of pets, or 0 if there are none.
     */
    public int getPetCount() {
        return pets.size();
    }
}
/*
 * === COMPILE LOG ===
 * 2025-06-28 17:07:29
 * D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-
 * DeepSeek-R1-70b\R156_Pets_sample5\src\FJC.java:97: 错误: 需要
 * class、interface、enum 或 record
 * import java.util.ArrayList;
 * ^
 * D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-
 * DeepSeek-R1-70b\R156_Pets_sample5\src\FJC.java:98: 错误: 需要
 * class、interface、enum 或 record
 * import java.util.List;
 * ^
 * 2 个错误
 * === END COMPILE LOG ===
 */
