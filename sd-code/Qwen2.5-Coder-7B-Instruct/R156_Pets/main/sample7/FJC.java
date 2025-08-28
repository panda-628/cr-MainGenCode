import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Represents a house where pets can live.
 */
class House {
    private List<Pet> pets;

    /**
     * Constructs a new house without any pets.
     */
    public House() {
        this.pets = new ArrayList<>();
    }

    /**
     * Adds a pet to the house if it does not already belong to a house.
     * 
     * @param pet The pet to add.
     * @return true if the pet is added successfully, false otherwise.
     */
    public boolean addPet(Pet pet) {
        if (pet.getHouse() != null || pet.getName() == null) {
            return false;
        }
        pet.setCurrentHouse(this);
        pets.add(pet);
        return true;
    }

    /**
     * Removes a pet from the house if it belongs to this house.
     * 
     * @param pet The pet to remove.
     * @return true if the pet is removed successfully, false otherwise.
     */
    public boolean removePet(Pet pet) {
        if (pet.getCurrentHouse() != this) {
            return false;
        }
        pet.setCurrentHouse(null);
        pets.remove(pet);
        return true;
    }

    /**
     * Retrieves a list of all pet names in the house.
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
     * Retrieves a list of pets of a specific type in the house.
     * 
     * @param type The type of pet (either "dog" or "cat").
     * @return A list of pets of the specified type.
     */
    public List<Pet> getPetsByType(String type) {
        List<Pet> petsByType = new ArrayList<>();
        for (Pet pet : pets) {
            if (pet.getType().equals(type)) {
                petsByType.add(pet);
            }
        }
        return petsByType;
    }

    /**
     * Counts the number of pets in the house.
     * 
     * @return The number of pets in the house.
     */
    public int getPetCount() {
        return pets.size();
    }

    /**
     * Helper method to set the current house of a pet.
     * 
     * @param pet   The pet to set the current house for.
     * @param house The house to set.
     */
    public void setCurrentHouseForPet(Pet pet, House house) {
        pet.setCurrentHouse(house);
    }
}

/**
 * Represents a pet with a name and type.
 */
abstract class Pet {
    private String name;
    private String type;
    private House currentHouse;

    /**
     * Constructs a new pet with the specified name and type.
     * 
     * @param name The name of the pet.
     * @param type The type of the pet (either "dog" or "cat").
     */
public Pet() {
    }
    public Pet(String name, String type) {
        this.name = name;
        this.type = type;
    }

    /**
     * Retrieves the name of the pet.
     * 
     * @return The name of the pet.
     */
    public String getName() {
        return name;
    }

    /**
     * Retrieves the type of the pet.
     * 
     * @return The type of the pet.
     */
    public String getType() {
        return type;
    }

    /**
     * Retrieves the current house of the pet.
     * 
     * @return The current house of the pet.
     */
    public House getCurrentHouse() {
        return currentHouse;
    }

    /**
     * Sets the current house of the pet.
     * 
     * @param currentHouse The current house of the pet.
     */
    public void setCurrentHouse(House currentHouse) {
        this.currentHouse = currentHouse;
    }

    /**
     * Makes the pet make a noise.
     */
    public abstract void makeNoise();
}

/**
 * Represents a dog, a type of pet.
 */
class Dog extends Pet {
    /**
     * Constructs a new dog with the specified name.
     * 
     * @param name The name of the dog.
     */
public Dog() {
    }
    public Dog(String name) {
        super(name, "dog");
    }

    /**
     * Makes the dog bark.
     */
    @Override
    public void makeNoise() {
        System.out.println(name + " says woof!");
    }
}

/**
 * Represents a cat, a type of pet.
 */
class Cat extends Pet {
    /**
     * Constructs a new cat with the specified name.
     * 
     * @param name The name of the cat.
     */
public Cat() {
    }
    public Cat(String name) {
        super(name, "cat");
    }

    /**
     * Makes the cat meow.
     */
    @Override
    public void makeNoise() {
        System.out.println(name + " says meow!");
    }
}
/*
 * === COMPILE LOG ===
 * 2025-06-30 00:28:59
 * D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-
 * Coder-7B-Instruct\R156_Pets_sample7\src\FJC.java:167: 错误: name 在 Pet 中是
 * private 访问控制
 * System.out.println(name + " says woof!");
 * ^
 * D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-
 * Coder-7B-Instruct\R156_Pets_sample7\src\FJC.java:188: 错误: name 在 Pet 中是
 * private 访问控制
 * System.out.println(name + " says meow!");
 * ^
 * 2 个错误
 * === END COMPILE LOG ===
 */
