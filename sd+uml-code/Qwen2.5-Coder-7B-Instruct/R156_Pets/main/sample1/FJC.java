/**
 * Represents a house where pets can live.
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
     * Retrieves a list of all pet names (dogs and cats) living in this house.
     * 
     * @return A list of pet names or null if there are no pets.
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
        if (!pets.contains(pet)) {
            return false;
        }
        pet.setHouse(null);
        pets.remove(pet);
        return true;
    }

    /**
     * Retrieves a list of pets of a specific type (dog or cat) that live in this
     * house.
     * 
     * @param type The type of pet (either "dog" or "cat").
     * @return A list of pets of the specified type or an empty list if there are no
     *         pets of that type.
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
     * Counts the number of pets in this house.
     * 
     * @return The number of pets in the house.
     */
    public int getPetCount() {
        return pets.size();
    }
}

/**
 * Represents an abstract pet with a name.
 */
abstract class Pet {
    private String name;
    private House house;

    /**
     * Constructs a new Pet with a specified name.
     * 
     * @param name The name of the pet.
     */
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
     * Sets a new name for the pet.
     * 
     * @param newName The new name for the pet.
     * @return true if the name is updated successfully, false otherwise.
     */
    public boolean setName(String newName) {
        this.name = newName;
        return true;
    }

    /**
     * Makes the pet make a noise.
     */
    public abstract void makeNoise();

    /**
     * Retrieves the house where the pet lives.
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
 * Represents a dog that is a type of pet.
 */
class Dog extends Pet {
    /**
     * Constructs a new Dog with a specified name.
     * 
     * @param name The name of the dog.
     */
    public Dog(String name) {
        super(name);
    }

    /**
     * Makes the dog make a noise (bark).
     */
    @Override
    public void makeNoise() {
        System.out.println(getName() + " says Woof!");
    }
}

/**
 * Represents a cat that is a type of pet.
 */
class Cat extends Pet {
    /**
     * Constructs a new Cat with a specified name.
     * 
     * @param name The name of the cat.
     */
    public Cat(String name) {
        super(name);
    }

    /**
     * Makes the cat make a noise (meow).
     */
    @Override
    public void makeNoise() {
        System.out.println(getName() + " says Meow!");
    }
}
/*
 * === COMPILE LOG ===
 * 2025-06-28 21:48:32
 * D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-
 * Coder-7B-Instruct\R156_Pets_sample1\src\FJC.java:5: 错误: 找不到符号
 * private List<Pet> pets;
 * ^
 * 符号: 类 List
 * 位置: 类 House
 * D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-
 * Coder-7B-Instruct\R156_Pets_sample1\src\FJC.java:18: 错误: 找不到符号
 * public List<String> retrievePetNames() {
 * ^
 * 符号: 类 List
 * 位置: 类 House
 * D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-
 * Coder-7B-Instruct\R156_Pets_sample1\src\FJC.java:62: 错误: 找不到符号
 * public List<Pet> getPetsByType(String type) {
 * ^
 * 符号: 类 List
 * 位置: 类 House
 * D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-
 * Coder-7B-Instruct\R156_Pets_sample1\src\FJC.java:11: 错误: 找不到符号
 * this.pets = new ArrayList<>();
 * ^
 * 符号: 类 ArrayList
 * 位置: 类 House
 * D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-
 * Coder-7B-Instruct\R156_Pets_sample1\src\FJC.java:22: 错误: 找不到符号
 * List<String> petNames = new ArrayList<>();
 * ^
 * 符号: 类 List
 * 位置: 类 House
 * D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-
 * Coder-7B-Instruct\R156_Pets_sample1\src\FJC.java:22: 错误: 找不到符号
 * List<String> petNames = new ArrayList<>();
 * ^
 * 符号: 类 ArrayList
 * 位置: 类 House
 * D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-
 * Coder-7B-Instruct\R156_Pets_sample1\src\FJC.java:63: 错误: 找不到符号
 * List<Pet> petsByType = new ArrayList<>();
 * ^
 * 符号: 类 List
 * 位置: 类 House
 * D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-
 * Coder-7B-Instruct\R156_Pets_sample1\src\FJC.java:63: 错误: 找不到符号
 * List<Pet> petsByType = new ArrayList<>();
 * ^
 * 符号: 类 ArrayList
 * 位置: 类 House
 * 8 个错误
 * === END COMPILE LOG ===
 */
