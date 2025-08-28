import java.util.ArrayList;
import java.util.List;

/**
 * Represents a house that can have pets living in it.
 */
class House {
    private List<Pet> pets;

    public House() {
        this.pets = new ArrayList<>();
    }

    /**
     * Retrieves a list of all pet names (dogs and cats) living in the specified
     * house.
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
     * Adds a pet to the house.
     * 
     * @param pet The pet to add.
     * @return true if the pet is added successfully, false if the pet already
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
     * @return true if the pet is removed successfully, false if the pet does not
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
     * Retrieves a list of pets of a specific type (dog or cat) that live in a
     * particular house.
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
     * @return The number of pets, or 0 if there are no pets.
     */
    public int getPetCount() {
        return pets.size();
    }
}

/**
 * Represents an abstract pet with a name and the ability to make noise.
 */
abstract class Pet {
    private String name;
    private House house;

    public Pet(String name) {
        this.name = name;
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
     * Sets the name of the pet.
     * 
     * @param newName The new name for the pet.
     * @return true if the name is updated successfully, false otherwise.
     */
    public boolean setName(String newName) {
        if (newName != null && !newName.isEmpty()) {
            this.name = newName;
            return true;
        }
        return false;
    }

    /**
     * Makes a noise.
     */
    public abstract void makeNoise();

    /**
     * Retrieves the house where the pet lives.
     * 
     * @return The house where the pet lives, or null if the pet does not belong to
     *         any house.
     */
    public House getHouse() {
        return house;
    }

    /**
     * Sets the house where the pet lives.
     * 
     * @param house The house where the pet should live.
     */
    public void setHouse(House house) {
        this.house = house;
    }
}

/**
 * Represents a dog that can make noise.
 */
class Dog extends Pet {
    public Dog(String name) {
        super(name);
    }

    /**
     * Makes a dog noise.
     */
    @Override
    public void makeNoise() {
        System.out.println(name + " the dog barks.");
    }
}

/**
 * Represents a cat that can make noise.
 */
class Cat extends Pet {
    public Cat(String name) {
        super(name);
    }

    /**
     * Makes a cat noise.
     */
    @Override
    public void makeNoise() {
        System.out.println(name + " the cat meows.");
    }
}
/*
 * === COMPILE LOG ===
 * 2025-06-28 21:48:36
 * D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-
 * Coder-7B-Instruct\R156_Pets_sample4\src\FJC.java:145: 错误: name 在 Pet 中是
 * private 访问控制
 * System.out.println(name + " the dog barks.");
 * ^
 * D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-
 * Coder-7B-Instruct\R156_Pets_sample4\src\FJC.java:162: 错误: name 在 Pet 中是
 * private 访问控制
 * System.out.println(name + " the cat meows.");
 * ^
 * 2 个错误
 * === END COMPILE LOG ===
 */
