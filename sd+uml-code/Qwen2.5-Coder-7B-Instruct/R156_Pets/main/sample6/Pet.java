import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Represents a house that may have any number of pets living in it.
 */
class House {
    private List<Pet> pets;

    /**
     * Constructs a new house with no pets.
     */
    public House() {
        this.pets = new ArrayList<>();
    }

    /**
     * Retrieves a list of all pet names (dogs and cats) living in this house.
     * 
     * @return A list of pet names, or null if there are no pets.
     */
    public List<String> retrievePetNames() {
        if (pets.isEmpty()) {
            return null;
        }
        return pets.stream().map(Pet::getName).collect(Collectors.toList());
    }

    /**
     * Adds a pet to this house. Returns false if the pet already belongs to any
     * house (including this one);
     * returns true if the pet is added successfully.
     * 
     * @param pet The pet to add.
     * @return true if the pet is added successfully, false otherwise.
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
     * Removes a specified pet from its current house. Returns false if the pet does
     * not belong to the given current house;
     * returns true if it is removed successfully.
     * 
     * @param pet The pet to remove.
     * @return true if the pet is removed successfully, false otherwise.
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
     * Retrieves a list of pets of a specific type (dog or cat) that live in this
     * particular house.
     * 
     * @param type The type of pet to retrieve ("dog" or "cat").
     * @return A list of pets of the specified type, or an empty list if there are
     *         no pets of that type.
     */
    public List<Pet> getPetsByType(String type) {
        return pets.stream()
                .filter(pet -> pet.getClass().getSimpleName().equalsIgnoreCase(type))
                .collect(Collectors.toList());
    }

    /**
     * Counts the number of pets in this particular house.
     * 
     * @return The number of pets in the house.
     */
    public int getPetCount() {
        return pets.size();
    }
}

/**
 * Represents an abstract pet with a name and the ability to make noise.
 */
public abstract class Pet {
    private String name;
    private House house;

    /**
     * Constructs a new pet with the specified name.
     * 
     * @param name The name of the pet.
     */
    public Pet(String name) {
        this.name = name;
    }

    /**
     * Retrieves the name of this pet.
     * 
     * @return The name of the pet.
     */
    public String getName() {
        return name;
    }

    /**
     * Sets the name of this pet.
     * 
     * @param newName The new name for the pet.
     * @return true if the name is set successfully, false otherwise.
     */
    public boolean setName(String newName) {
        if (newName == null || newName.isEmpty()) {
            return false;
        }
        this.name = newName;
        return true;
    }

    /**
     * Makes a noise for this pet.
     */
    public abstract void makeNoise();

    /**
     * Retrieves the house where this pet lives.
     * 
     * @return The house where this pet lives.
     */
    public House getHouse() {
        return house;
    }

    /**
     * Sets the house where this pet lives.
     * 
     * @param house The house where this pet will live.
     */
    public void setHouse(House house) {
        this.house = house;
    }
}

/**
 * Represents a dog that can make noise and belongs to a house.
 */
class Dog extends Pet {
    /**
     * Constructs a new dog with the specified name.
     * 
     * @param name The name of the dog.
     */
    public Dog(String name) {
        super(name);
    }

    /**
     * Makes a noise for this dog.
     */
    @Override
    public void makeNoise() {
        System.out.println(name + " barks");
    }
}

/**
 * Represents a cat that can make noise and belongs to a house.
 */
class Cat extends Pet {
    /**
     * Constructs a new cat with the specified name.
     * 
     * @param name The name of the cat.
     */
    public Cat(String name) {
        super(name);
    }

    /**
     * Makes a noise for this cat.
     */
    @Override
    public void makeNoise() {
        System.out.println(name + " meows");
    }
}
/*
 * === COMPILE LOG ===
 * 2025-06-28 21:48:35
 * D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-
 * Coder-7B-Instruct\R156_Pets_sample6\src\FJC.java:82: 错误: 类 Pet 是公共的, 应在名为
 * Pet.java 的文件中声明
 * public abstract class Pet {
 * ^
 * D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-
 * Coder-7B-Instruct\R156_Pets_sample6\src\FJC.java:154: 错误: name 在 Pet 中是
 * private 访问控制
 * System.out.println(name + " barks");
 * ^
 * D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-
 * Coder-7B-Instruct\R156_Pets_sample6\src\FJC.java:175: 错误: name 在 Pet 中是
 * private 访问控制
 * System.out.println(name + " meows");
 * ^
 * 3 个错误
 * === END COMPILE LOG ===
 */
