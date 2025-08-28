import java.util.*;

abstract class Pet {
    private String name;
    private House house;

    public Pet(String name) {
        this.name = name;
        this.house = null;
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
     * @return true if the name is set successfully, false otherwise.
     */
    public boolean setName(String newName) {
        this.name = newName;
        return true;
    }

    /**
     * Makes the pet produce a noise.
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
     * @param house The house where the pet lives.
     */
    protected void setHouse(House house) {
        this.house = house;
    }
}

class Dog extends Pet {
    public Dog(String name) {
        super(name);
    }

    @Override
    public void makeNoise() {
        System.out.println("Woof!");
    }
}

class Cat extends Pet {
    public Cat(String name) {
        super(name);
    }

    @Override
    public void makeNoise() {
        System.out.println("Meow!");
    }
}

class House {
    private List<Pet> pets = new ArrayList<>();

    /**
     * Retrieves a list of all pet names living in the specified house.
     * 
     * @return A list of pet names, or null if there are no pets.
     */
    public List<String> retrievePetNames() {
        return pets.stream().map(Pet::getName).collect(Collectors.toList());
    }

    /**
     * Adds a pet to the house.
     * 
     * @param pet The pet to be added.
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
     * @param pet The pet to be removed.
     * @return true if the pet is removed successfully, false if the pet does not
     *         belong to the given current house.
     */
    public boolean removePet(Pet pet) {
        if (pet.getHouse() == this) {
            pets.remove(pet);
            pet.setHouse(null);
            return true;
        }
        return false;
    }

    /**
     * Retrieves a list of pets of a specific type that live in a particular house.
     * 
     * @param type The type of pet ("dog" or "cat").
     * @return A list of pets of the specified type, or an empty list if there are
     *         no pets of that type.
     */
    public List<Pet> getPetsByType(String type) {
        return pets.stream()
                .filter(pet -> pet.getClass().getSimpleName().equalsIgnoreCase(type))
                .collect(Collectors.toList());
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
 * 2025-06-28 21:48:35
 * D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-
 * Coder-7B-Instruct\R156_Pets_sample2\src\FJC.java:82: 错误: 找不到符号
 * return pets.stream().map(Pet::getName).collect(Collectors.toList());
 * ^
 * 符号: 变量 Collectors
 * 位置: 类 House
 * D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-
 * Coder-7B-Instruct\R156_Pets_sample2\src\FJC.java:121: 错误: 找不到符号
 * .collect(Collectors.toList());
 * ^
 * 符号: 变量 Collectors
 * 位置: 类 House
 * 2 个错误
 * === END COMPILE LOG ===
 */
