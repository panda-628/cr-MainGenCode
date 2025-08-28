/**
 * Represents a Pet with a name and ability to make noise.
 */
abstract class Pet {
    private String name;
    private House house;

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
     * @return true if the name was set, false otherwise.
     */
    public boolean setName(String newName) {
        this.name = newName;
        return true;
    }

    /**
     * Makes the pet make noise.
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
    void setHouse(House house) {
        this.house = house;
    }
}

/**
 * Represents a Dog with a name and ability to make noise.
 */
class Dog extends Pet {
    @Override
    public void makeNoise() {
        System.out.println(name + " barks!");
    }
}

/**
 * Represents a Cat with a name and ability to make noise.
 */
class Cat extends Pet {
    @Override
    public void makeNoise() {
        System.out.println(name + " meows!");
    }
}

/**
 * Represents a House that can have multiple pets.
 */
class House {
    private List<Pet> pets;

    /**
     * Initializes a new House with an empty list of pets.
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
     * @param type The type of pet to retrieve (either "dog" or "cat").
     * @return A list of pets of the specified type, or an empty list if there are
     *         no pets of that type.
     */
    public List<Pet> getPetsByType(String type) {
        List<Pet> petsByType = new ArrayList<>();
        for (Pet pet : pets) {
            if (type.equalsIgnoreCase(pet.getClass().getSimpleName().toLowerCase())) {
                petsByType.add(pet);
            }
        }
        return petsByType;
    }

    /**
     * Counts the number of pets in the particular house.
     * 
     * @return The number of pets in the house.
     */
    public int getPetCount() {
        return pets.size();
    }
}
/*
 * === COMPILE LOG ===
 * 2025-06-28 21:48:28
 * D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-
 * Coder-7B-Instruct\R156_Pets_sample3\src\FJC.java:72: 错误: 找不到符号
 * private List<Pet> pets;
 * ^
 * 符号: 类 List
 * 位置: 类 House
 * D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-
 * Coder-7B-Instruct\R156_Pets_sample3\src\FJC.java:85: 错误: 找不到符号
 * public List<String> retrievePetNames() {
 * ^
 * 符号: 类 List
 * 位置: 类 House
 * D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-
 * Coder-7B-Instruct\R156_Pets_sample3\src\FJC.java:129: 错误: 找不到符号
 * public List<Pet> getPetsByType(String type) {
 * ^
 * 符号: 类 List
 * 位置: 类 House
 * D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-
 * Coder-7B-Instruct\R156_Pets_sample3\src\FJC.java:78: 错误: 找不到符号
 * this.pets = new ArrayList<>();
 * ^
 * 符号: 类 ArrayList
 * 位置: 类 House
 * D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-
 * Coder-7B-Instruct\R156_Pets_sample3\src\FJC.java:89: 错误: 找不到符号
 * List<String> petNames = new ArrayList<>();
 * ^
 * 符号: 类 List
 * 位置: 类 House
 * D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-
 * Coder-7B-Instruct\R156_Pets_sample3\src\FJC.java:89: 错误: 找不到符号
 * List<String> petNames = new ArrayList<>();
 * ^
 * 符号: 类 ArrayList
 * 位置: 类 House
 * D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-
 * Coder-7B-Instruct\R156_Pets_sample3\src\FJC.java:130: 错误: 找不到符号
 * List<Pet> petsByType = new ArrayList<>();
 * ^
 * 符号: 类 List
 * 位置: 类 House
 * D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-
 * Coder-7B-Instruct\R156_Pets_sample3\src\FJC.java:130: 错误: 找不到符号
 * List<Pet> petsByType = new ArrayList<>();
 * ^
 * 符号: 类 ArrayList
 * 位置: 类 House
 * D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-
 * Coder-7B-Instruct\R156_Pets_sample3\src\FJC.java:54: 错误: name 在 Pet 中是
 * private 访问控制
 * System.out.println(name + " barks!");
 * ^
 * D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-
 * Coder-7B-Instruct\R156_Pets_sample3\src\FJC.java:64: 错误: name 在 Pet 中是
 * private 访问控制
 * System.out.println(name + " meows!");
 * ^
 * 10 个错误
 * === END COMPILE LOG ===
 */
